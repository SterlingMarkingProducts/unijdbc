import java.sql.*;
import java.util.Properties;

/**
 * Creates a throwaway UV SQL table for driver testing (drops it first if it
 * already exists) and seeds it with three rows. Default table name JDBCTEST
 * (deliberately no dot in the name); override with a 6th argument.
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
                      " (ID CHAR(10) NOT NULL, TEXT CHAR(100), PRIMARY KEY (ID))");
            System.out.println("Created " + tableName);

            s.executeUpdate("INSERT INTO " + tableName + " VALUES ('001', 'hello')");
            s.executeUpdate("INSERT INTO " + tableName + " VALUES ('002', 'world')");
            s.executeUpdate("INSERT INTO " + tableName + " VALUES ('003', 'foo')");
            System.out.println("Inserted 3 rows");

            try (ResultSet rs = s.executeQuery("SELECT ID, TEXT FROM " + tableName)) {
                while (rs.next()) System.out.println("  " + rs.getString(1) + ": " + rs.getString(2));
            }
        }
        System.out.println("DONE");
    }
}
