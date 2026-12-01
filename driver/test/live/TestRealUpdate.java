import java.sql.*;
import java.util.Properties;

/**
 * Real-mutation UPDATE test (TestUniJDBC's test 5 uses a no-op UPDATE that the
 * server may short-circuit; this one actually changes data so the full
 * lock + transaction path is exercised).
 *
 *   Part 1: three UPDATE+close cycles with autoCommit=true (default cfquery mode)
 *   Part 2: UPDATE with autoCommit=false and NO commit, then close --
 *           exercises rollback-on-close; then re-reads from a fresh connection
 *           to confirm no phantom lock. The read-back value should be the last
 *           committed value from part 1 ("saturn-2"), because part 2's
 *           uncommitted "saturn-tx" write must have been rolled back.
 *
 * usage: java -cp ".;uni-jdbc-PATCHED.jar" TestRealUpdate <host> <port> <account> <user> <password> <file> <id>
 */
public class TestRealUpdate {
    public static void main(String[] args) throws Exception {
        String host = args[0], port = args[1], account = args[2], user = args[3], pwd = args[4];
        String file = args[5], id = args[6];

        String url = "jdbc:rs-u2://" + host + ":" + port + "/" + account
                   + ";dbmstype=UNIVERSE"
                   + ";tracelevel=5;tracefile=" + System.getProperty("user.dir").replace('\\','/') + "/unijdbc-trace-real.log";
        System.out.println("URL: " + url);
        Class.forName("com.rs.u2.jdbc.UniJDBCDriver");
        Properties p = new Properties();
        p.setProperty("user", user);
        p.setProperty("password", pwd);

        // Mimic exactly what a default cfquery does: autoCommit true,
        // a real UPDATE that changes a value, then close.
        System.out.println("[autoCommit=true path - matches default cfquery]");
        for (int i = 0; i < 3; i++) {
            long t = System.currentTimeMillis();
            Connection c = DriverManager.getConnection(url, p);
            try (Statement s = c.createStatement()) {
                int n = s.executeUpdate("UPDATE " + file + " SET TEXT = 'saturn-" + i + "' WHERE ID = '" + id + "'");
                System.out.println("  iter " + i + ": UPDATE matched " + n + " row(s) in " + (System.currentTimeMillis()-t) + " ms");
            }
            long tc = System.currentTimeMillis();
            c.close();
            System.out.println("  iter " + i + ": close() in " + (System.currentTimeMillis()-tc) + " ms");
            if (System.currentTimeMillis()-tc > 10000) { System.err.println("HANG on close"); System.exit(1); }
        }

        System.out.println("\n[autoCommit=false path, no explicit commit - exercises rollback-on-close]");
        long t = System.currentTimeMillis();
        Connection c = DriverManager.getConnection(url, p);
        c.setAutoCommit(false);
        try (Statement s = c.createStatement()) {
            int n = s.executeUpdate("UPDATE " + file + " SET TEXT = 'saturn-tx' WHERE ID = '" + id + "'");
            System.out.println("  UPDATE matched " + n + " row(s) in " + (System.currentTimeMillis()-t) + " ms");
        }
        long tc = System.currentTimeMillis();
        c.close();
        System.out.println("  close() in " + (System.currentTimeMillis()-tc) + " ms");

        // And read back to confirm no phantom lock (expect 'saturn-2': the tx write was rolled back)
        try (Connection c2 = DriverManager.getConnection(url, p);
             Statement s = c2.createStatement();
             ResultSet rs = s.executeQuery("SELECT TEXT FROM " + file + " WHERE ID = '" + id + "'")) {
            if (rs.next()) System.out.println("  After reopen: TEXT = " + rs.getString(1));
        }
        System.out.println("DONE");
    }
}
