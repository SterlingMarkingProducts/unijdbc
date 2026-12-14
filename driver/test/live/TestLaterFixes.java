import java.sql.*;
import java.util.Calendar;
import java.util.Properties;

/**
 * Live regression test for the fixes made after the drain-loop fix:
 *   1. isValid() answers quickly on an open connection (keyed VOC read, not a full count).
 *   2. Rows wider than 127 bytes fetch correctly (the byte-counter overflow in serverFetch).
 *   3. get/setTransactionIsolation agree, and ;pinisolation=0 holds the level at 0.
 *   4. Optional: a DATE column reads through getDate(int), getDate(int, Calendar) and
 *      getTimestamp(int) (the missing Calendar conversions that broke Lucee's DateCast).
 *
 * WRITES TO UNIVERSE: step 2 updates one record's TEXT and puts the old value back.
 * Use the throwaway table from CreateTestTable, never a production account.
 *
 * usage: TestLaterFixes host port account user password [file] [id] [dateFile dateColumn]
 */
public class TestLaterFixes {
    static int failures = 0;

    static void result(String name, boolean ok, String detail) {
        System.out.println((ok ? "  PASS  " : "  FAIL  ") + name + "  (" + detail + ")");
        if (!ok) failures++;
    }

    public static void main(String[] a) throws Exception {
        if (a.length < 5) {
            System.err.println("usage: TestLaterFixes host port account user password [file] [id] [dateFile dateColumn]");
            System.exit(2);
        }
        String file = a.length > 5 ? a[5] : "JDBCTEST";
        String id = a.length > 6 ? a[6] : "002";
        String url = "jdbc:rs-u2://" + a[0] + ":" + a[1] + "/" + a[2] + ";dbmstype=UNIVERSE";
        Properties p = new Properties();
        p.setProperty("user", a[3]);
        p.setProperty("password", a[4]);
        Class.forName("com.rs.u2.jdbc.UniJDBCDriver");

        System.out.println("[1] isValid()");
        try (Connection c = DriverManager.getConnection(url, p)) {
            long t = System.currentTimeMillis();
            boolean v = c.isValid(5);
            result("isValid(5) on an open connection", v, (System.currentTimeMillis() - t) + " ms");
            try (Statement s = c.createStatement(); ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM " + file)) {
                result("connection still usable after isValid()", rs.next(), "COUNT(*) read");
            }
        }

        System.out.println("[2] rows wider than 127 bytes");
        try (Connection c = DriverManager.getConnection(url, p); Statement s = c.createStatement()) {
            String old = null;
            try (ResultSet rs = s.executeQuery("SELECT TEXT FROM " + file + " WHERE ID = '" + id + "'")) {
                if (rs.next()) old = rs.getString(1);
            }
            StringBuilder wide = new StringBuilder();
            while (wide.length() < 90) wide.append("0123456789");
            s.executeUpdate("UPDATE " + file + " SET TEXT = '" + wide + "' WHERE ID = '" + id + "'");
            try {
                int expected = -1, seen = 0;
                boolean match = false;
                try (ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM " + file)) {
                    if (rs.next()) expected = rs.getInt(1);
                }
                try (ResultSet rs = s.executeQuery("SELECT ID, TEXT, TEXT FROM " + file)) {
                    while (rs.next()) {
                        seen++;
                        if (id.equals(rs.getString(1).trim()))
                            match = wide.toString().equals(rs.getString(2)) && wide.toString().equals(rs.getString(3));
                    }
                }
                result("full scan returns every row", seen == expected, seen + " of " + expected);
                result("wide values come back intact", match, "2 x 90 characters in one row");
            } finally {
                if (old != null) {
                    try (PreparedStatement ps = c.prepareStatement("UPDATE " + file + " SET TEXT = ? WHERE ID = ?")) {
                        ps.setString(1, old);
                        ps.setString(2, id);
                        ps.executeUpdate();
                    }
                }
            }
        }

        System.out.println("[3] isolation");
        try (Connection c = DriverManager.getConnection(url, p)) {
            int def = c.getMetaData().getDefaultTransactionIsolation();
            result("metadata default isolation is 0", def == 0, "got " + def);
            c.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            int got = c.getTransactionIsolation();
            result("getTransactionIsolation() reports the level just set", got == 2, "got " + got);
            c.setTransactionIsolation(Connection.TRANSACTION_NONE);
        }
        try (Connection c = DriverManager.getConnection(url + ";pinisolation=0", p)) {
            c.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            int got = c.getTransactionIsolation();
            result("pinisolation=0 ignores a request for level 2", got == 0, "got " + got);
            try (Statement s = c.createStatement(); ResultSet rs = s.executeQuery("SELECT ID FROM " + file)) {
                int n = 0;
                while (rs.next()) n++;
                result("full scan on the pinned connection", n > 0, n + " rows");
            }
        }

        if (a.length > 8) {
            System.out.println("[4] DATE column " + a[8] + " in " + a[7]);
            try (Connection c = DriverManager.getConnection(url, p); Statement s = c.createStatement();
                 ResultSet rs = s.executeQuery("SELECT " + a[8] + " FROM " + a[7])) {
                boolean found = false;
                while (rs.next() && !found) {
                    Date d = rs.getDate(1);
                    if (d == null) continue;
                    found = true;
                    Date dc = rs.getDate(1, Calendar.getInstance());
                    Timestamp ts = rs.getTimestamp(1);
                    result("getDate(int, Calendar) equals getDate(int)", d.equals(dc), d + " / " + dc);
                    result("getTimestamp(int) falls on the same day",
                            ts != null && d.toString().equals(new Date(ts.getTime()).toString()), String.valueOf(ts));
                }
                if (!found) System.out.println("  SKIP  no non-null value in that column");
            }
        } else {
            System.out.println("[4] DATE column: SKIPPED (pass dateFile and dateColumn to run it)");
        }

        System.out.println(failures == 0 ? "ALL TESTS PASSED" : failures + " TEST(S) FAILED");
        System.exit(failures == 0 ? 0 : 1);
    }
}
