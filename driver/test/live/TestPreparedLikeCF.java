import java.sql.*;
import java.util.Properties;

/**
 * Mimics ColdFusion/Lucee's actual call pattern: PreparedStatement.execute()
 * (not executeUpdate -- cfquery doesn't know whether SQL is SELECT or UPDATE
 * until the call returns), followed by getUpdateCount()/getMoreResults().
 *
 *   A: prepare + execute() + getUpdateCount() + getMoreResults() + close
 *   B: three prepare/execute/close cycles on one connection (pool reuse)
 *   C: parameterized UPDATE with setString (cfqueryparam path)
 *
 * usage: java -cp ".;uni-jdbc-PATCHED.jar" TestPreparedLikeCF <host> <port> <account> <user> <password> <file> <id>
 */
public class TestPreparedLikeCF {
    public static void main(String[] args) throws Exception {
        String host=args[0], port=args[1], account=args[2], user=args[3], pwd=args[4];
        String file=args[5], id=args[6];
        String url = "jdbc:rs-u2://"+host+":"+port+"/"+account+";dbmstype=UNIVERSE"
                   + ";tracelevel=5;tracefile="+System.getProperty("user.dir").replace('\\','/')+"/trace-ps.log";
        Class.forName("com.rs.u2.jdbc.UniJDBCDriver");
        Properties p=new Properties(); p.setProperty("user",user); p.setProperty("password",pwd);

        System.out.println("[A] Plain ps.execute() on UPDATE (CF's actual call pattern) ...");
        try (Connection c = DriverManager.getConnection(url, p)) {
            long t0 = System.currentTimeMillis();
            PreparedStatement ps = c.prepareStatement(
                "UPDATE " + file + " SET TEXT = 'saturn-ps' WHERE ID = '" + id + "'");
            System.out.println("    prepareStatement: " + (System.currentTimeMillis()-t0) + " ms");

            long t1 = System.currentTimeMillis();
            boolean isRS = ps.execute();   // CF calls execute(), not executeUpdate()
            System.out.println("    ps.execute() returned " + isRS + " in " + (System.currentTimeMillis()-t1) + " ms");

            long t2 = System.currentTimeMillis();
            int cnt = ps.getUpdateCount();
            System.out.println("    ps.getUpdateCount() = " + cnt + " in " + (System.currentTimeMillis()-t2) + " ms");

            long t3 = System.currentTimeMillis();
            boolean more = ps.getMoreResults();  // CF usually calls this next
            System.out.println("    ps.getMoreResults() = " + more + " in " + (System.currentTimeMillis()-t3) + " ms");

            long t4 = System.currentTimeMillis();
            ps.close();
            System.out.println("    ps.close(): " + (System.currentTimeMillis()-t4) + " ms");
        }
        System.out.println("[A] OK");

        System.out.println("[B] ps.execute() repeatedly on same connection (CF pool reuses connections) ...");
        try (Connection c = DriverManager.getConnection(url, p)) {
            for (int i = 0; i < 3; i++) {
                long t = System.currentTimeMillis();
                PreparedStatement ps = c.prepareStatement(
                    "UPDATE " + file + " SET TEXT = 'saturn-B" + i + "' WHERE ID = '" + id + "'");
                ps.execute();
                ps.getUpdateCount();
                ps.close();
                System.out.println("    iter " + i + ": total " + (System.currentTimeMillis()-t) + " ms");
            }
        }
        System.out.println("[B] OK");

        System.out.println("[C] Using setString parameter (CF wraps literals as parameters) ...");
        try (Connection c = DriverManager.getConnection(url, p)) {
            PreparedStatement ps = c.prepareStatement(
                "UPDATE " + file + " SET TEXT = ? WHERE ID = ?");
            ps.setString(1, "saturn-param");
            ps.setString(2, id);
            long t = System.currentTimeMillis();
            boolean isRS = ps.execute();
            System.out.println("    ps.execute() = " + isRS + " in " + (System.currentTimeMillis()-t) + " ms");
            System.out.println("    updateCount = " + ps.getUpdateCount());
            ps.close();
        }
        System.out.println("[C] OK");
        System.out.println("DONE");
    }
}
