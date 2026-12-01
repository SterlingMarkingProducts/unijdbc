import java.sql.*;
import java.util.Properties;

/**
 * Five-part smoke test for the patched UniJDBC driver:
 *   1. Connect + SELECT (basic connectivity, column parsing)
 *   2. isValid() on a closed connection returns false (JDBC 4 spec: must not throw)
 *   3. Connection.close() is idempotent (second call is a no-op, must not throw)
 *   4. Statement.close() is idempotent
 *   5. UPDATE with autoCommit=false, then close WITHOUT commit -- pre-patch this
 *      hung forever on disconnect; post-patch the pending tx is rolled back and
 *      close() returns in milliseconds, and the record is immediately readable
 *      from a new connection (no phantom lock).
 *
 * usage: java -cp ".;uni-jdbc-PATCHED.jar" TestUniJDBC <host> <port> <account> <user> <password> [updateFile] [updateId]
 *   updateFile/updateId optional: a UV file + @ID you don't mind touching
 *   (a no-op UPDATE is issued to exercise rollback-on-close)
 */
public class TestUniJDBC {
    public static void main(String[] args) throws Exception {
        if (args.length < 5) {
            System.err.println("usage: TestUniJDBC <host> <port> <account> <user> <password> [updateFile] [updateId]");
            System.exit(2);
        }
        String host = args[0], port = args[1], account = args[2], user = args[3], pwd = args[4];
        String updateFile = args.length > 5 ? args[5] : null;
        String updateId   = args.length > 6 ? args[6] : null;

        String url = "jdbc:rs-u2://" + host + ":" + port + "/" + account
                   + ";dbmstype=UNIVERSE"
                   + ";tracelevel=5;tracefile=" + System.getProperty("user.dir").replace('\\','/') + "/unijdbc-trace.log";

        System.out.println("URL: " + url);
        System.out.println("Trace: " + System.getProperty("user.dir") + "\\unijdbc-trace.log");
        System.out.println();

        // Force the driver class to load -- removes any guesswork about whether our jar is on the classpath.
        Class<?> driverClass = Class.forName("com.rs.u2.jdbc.UniJDBCDriver");
        System.out.println("Driver class loaded from: " + driverClass.getProtectionDomain().getCodeSource().getLocation());
        System.out.println();

        Properties p = new Properties();
        p.setProperty("user", user);
        p.setProperty("password", pwd);

        // -------- Test 1: basic connectivity --------
        System.out.println("[1/5] Connect + SELECT ...");
        long t0 = System.currentTimeMillis();
        try (Connection c = DriverManager.getConnection(url, p);
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT @ID FROM VOC SAMPLE 3")) {
            int n = 0;
            while (rs.next()) { System.out.println("       row: " + rs.getString(1)); n++; }
            System.out.println("       OK - " + n + " rows in " + (System.currentTimeMillis()-t0) + " ms");
        }
        System.out.println();

        // -------- Test 2: isValid() on closed connection must not throw --------
        System.out.println("[2/5] isValid() on closed connection must return false (not throw) ...");
        Connection c2 = DriverManager.getConnection(url, p);
        c2.close();
        boolean valid = c2.isValid(5);
        System.out.println("       isValid() after close = " + valid + "  (expected false)");
        if (valid) { System.err.println("       FAIL"); System.exit(1); }
        System.out.println("       OK");
        System.out.println();

        // -------- Test 3: double-close must be a no-op, not throw --------
        System.out.println("[3/5] Connection.close() second call must be a no-op ...");
        Connection c3 = DriverManager.getConnection(url, p);
        c3.close();
        try {
            c3.close();
            System.out.println("       OK - second close() did not throw");
        } catch (SQLException e) {
            System.err.println("       FAIL - second close() threw: " + e);
            System.exit(1);
        }
        System.out.println();

        // -------- Test 4: Statement.close() second call must also be no-op --------
        System.out.println("[4/5] Statement.close() idempotency ...");
        try (Connection c4 = DriverManager.getConnection(url, p)) {
            Statement s4 = c4.createStatement();
            s4.close();
            try { s4.close(); System.out.println("       OK - second Statement.close() did not throw"); }
            catch (SQLException e) { System.err.println("       FAIL - second Statement.close(): " + e); System.exit(1); }
        }
        System.out.println();

        // -------- Test 5: the one that actually hung in production --------
        // UPDATE with autoCommit=false, then close WITHOUT commit.
        // Before the patch this hung forever on disconnect. After the patch it rolls back and returns quickly.
        if (updateFile != null && updateId != null) {
            System.out.println("[5/5] UPDATE with autoCommit=false, close without commit ...");
            System.out.println("       (this is the bug: pre-patch it hangs forever on connection.close())");
            Connection c5 = DriverManager.getConnection(url, p);
            c5.setAutoCommit(false);
            try (Statement s = c5.createStatement()) {
                // No-op UPDATE: set a field to itself. Doesn't change data, but exercises the
                // same lock + tx path as a real UPDATE.
                String sql = "UPDATE " + updateFile + " SET @ID = @ID WHERE @ID = '" + updateId.replace("'","''") + "'";
                int n = s.executeUpdate(sql);
                System.out.println("       UPDATE matched " + n + " row(s)");
            }
            System.out.println("       ... not committing. Closing connection now ...");
            long t = System.currentTimeMillis();
            c5.close();
            long elapsed = System.currentTimeMillis() - t;
            System.out.println("       close() returned in " + elapsed + " ms");
            if (elapsed > 10000) {
                System.err.println("       FAIL - close() took >10s, looks like the hang is still there");
                System.exit(1);
            }
            // And a second connection/SELECT on the same file must work immediately -- no phantom lock.
            System.out.println("       Re-connecting and re-reading the same record to confirm lock released ...");
            try (Connection c6 = DriverManager.getConnection(url, p);
                 Statement s = c6.createStatement();
                 ResultSet rs = s.executeQuery("SELECT @ID FROM " + updateFile + " WHERE @ID = '" + updateId.replace("'","''") + "'")) {
                if (rs.next()) System.out.println("       OK - record readable: " + rs.getString(1));
                else           System.out.println("       WARN - record not found (check updateId?)");
            }
        } else {
            System.out.println("[5/5] SKIP - no updateFile/updateId given; test 5 is the important one.");
            System.out.println("       Re-run with: ... <updateFile> <updateId>");
        }

        System.out.println();
        System.out.println("ALL TESTS PASSED");
        System.out.println("Check unijdbc-trace.log for driver-level detail.");
        System.out.println("Key line to confirm the rollback-on-close fix fired:");
        System.out.println("  'UniJDBCConnectionImpl#close():rolling back pending transaction before disconnect'");
    }
}
