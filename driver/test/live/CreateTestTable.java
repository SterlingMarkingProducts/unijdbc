import java.sql.*;
import java.util.Properties;

/**
 * Creates a throwaway UV SQL table for driver testing (drops it first if it
 * already exists) and seeds it with three rows. Default table name JDBCTEST
 * (deliberately no dot in the name); override with a 6th argument.
 *
 * Columns: ID CHAR(10) (primary key), TEXT CHAR(100), TEST_DATE DATE, TEST_TIME TIME.
 * The date and time values are edge cases for the driver's conversions. UniVerse
 * stores a DATE as days since 31 Dec 1967 and a TIME as seconds since midnight:
 *   001  31 DEC 1967 (day 0)          00:00:00 (0)
 *   002  15 DEC 2026 (day 21534)      14:30:15 (52215)
 *   003  01 JUL 1965 (day -913)       23:59:59 (86399)
 * The literals use month names because UniVerse SQL reads a numeric date such as
 * '07/05/94' in the session's date format (UniVerse SQL Reference 11.3.5 p. 150).
 * TestLaterFixes reads TEST_DATE when given "JDBCTEST TEST_DATE" as its date arguments.
 *
 * usage: java -cp ".;uni-jdbc-PATCHED.jar" CreateTestTable <host> <port> <account> <user> <password> [tableName]
 */
public class CreateTestTable {
    public static void main(String[] args) throws Exception {
        String host = args[0], port = args[1], account = args[2], user = args[3], pwd = args[4];
        String tableName = args.length > 5 ? args[5] : "JDBCTEST";

        String url = "jdbc:rs-u2://" + host + ":" + port + "/" + account + ";dbmstype=UNIVERSE";
        Class.forName("com.rs.u2.jdbc.UniJDBCDriver");
        Properties p = new Properties();
        p.setProperty("user", user);
        p.setProperty("password", pwd);

        try (Connection c = DriverManager.getConnection(url, p);
             Statement s = c.createStatement()) {

            try { s.execute("DROP TABLE " + tableName); System.out.println("Dropped existing " + tableName); }
            catch (SQLException e) { System.out.println("(no existing " + tableName + " to drop - fine)"); }

            s.execute("CREATE TABLE " + tableName +
                      " (ID CHAR(10) NOT NULL, TEXT CHAR(100), TEST_DATE DATE, TEST_TIME TIME, PRIMARY KEY (ID))");
            System.out.println("Created " + tableName);

            String into = "INSERT INTO " + tableName + " (ID, TEXT, TEST_DATE, TEST_TIME) VALUES ";
            s.executeUpdate(into + "('001', 'hello', '31 DEC 1967', '00:00:00')");
            s.executeUpdate(into + "('002', 'world', '15 DEC 2026', '14:30:15')");
            s.executeUpdate(into + "('003', 'foo', '01 JUL 1965', '23:59:59')");
            System.out.println("Inserted 3 rows");

            // getString only: setup must not depend on the date conversions it exists to test.
            try (ResultSet rs = s.executeQuery("SELECT ID, TEXT, TEST_DATE, TEST_TIME FROM " + tableName)) {
                while (rs.next()) System.out.println("  " + rs.getString(1) + ": " + rs.getString(2)
                        + "  " + rs.getString(3) + "  " + rs.getString(4));
            }
        }
        System.out.println("DONE");
    }
}
