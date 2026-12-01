import java.sql.*;
import java.util.Properties;

/**
 * THE critical regression test for the CF/Lucee infinite-hang bug.
 *
 * ColdFusion and Lucee drain statement results after every execute() with the
 * standard JDBC loop, whose only exit condition is
 * (getMoreResults() == false && getUpdateCount() == -1). The stock driver never
 * reset mUpdateCount to -1 after a write, so that loop spun forever on every
 * UPDATE/INSERT/DELETE ("UPDATE succeeds but the request hangs forever").
 *
 * Against a stock jar this test hits the 25-iteration guard and FAILs.
 * Against the patched jar it terminates in 2 iterations and PASSes.
 *
 * usage: java -cp ".;uni-jdbc-PATCHED.jar" TestDrainLoop <host> <port> <account> <user> <password> <file> <id>
 */
public class TestDrainLoop {
    public static void main(String[] args) throws Exception {
        String host=args[0], port=args[1], account=args[2], user=args[3], pwd=args[4];
        String file=args[5], id=args[6];
        String url = "jdbc:rs-u2://"+host+":"+port+"/"+account+";dbmstype=UNIVERSE";
        Class.forName("com.rs.u2.jdbc.UniJDBCDriver");
        Properties p=new Properties(); p.setProperty("user",user); p.setProperty("password",pwd);

        try (Connection c = DriverManager.getConnection(url, p);
             Statement stmt = c.createStatement()) {
            System.out.println("Executing UPDATE, then draining results exactly like CF/Lucee do...");
            boolean isRs = stmt.execute("UPDATE " + file + " SET TEXT = 'drain-test' WHERE ID = '" + id + "'");
            int guard = 0;
            while (true) {
                if (++guard > 25) {
                    System.err.println("FAIL: drain loop did not terminate after 25 iterations.");
                    System.err.println("      This is the CF/Lucee infinite hang. Old jar is loaded.");
                    System.exit(1);
                }
                if (isRs) {
                    try (ResultSet rs = stmt.getResultSet()) { while (rs != null && rs.next()); }
                    System.out.println("  iter " + guard + ": consumed a ResultSet");
                } else {
                    int count = stmt.getUpdateCount();
                    System.out.println("  iter " + guard + ": updateCount = " + count);
                    if (count == -1) break;
                }
                isRs = stmt.getMoreResults();
            }
            System.out.println("PASS: drain loop terminated in " + guard + " iterations.");
        }
    }
}
