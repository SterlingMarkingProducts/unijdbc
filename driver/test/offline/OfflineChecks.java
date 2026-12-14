import com.rs.u2.jdbc.UniJDBCConnection;
import com.rs.u2.jdbc.UniJDBCConnectionCfg;
import com.rs.u2.jdbc.UniJDBCDECIMAL;
import com.rs.u2.jdbc.UniJDBCMsgFactory;
import com.rs.u2.jdbc.UniJDBCProperties;
import com.rs.u2.jdbc.UniJDBCProtocol;
import com.rs.u2.jdbc.UniJDBCProtocolU2Impl;
import com.rs.u2.jdbc.UniJDBCStatementImpl;
import com.rs.u2.jdbc.UniJDBCTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Offline regression checks for driver behaviour that needs no UniVerse server.
 * The connection and the wire protocol are replaced with java.lang.reflect.Proxy
 * stand-ins, so only the patched classes' own logic runs.
 *
 *   1. Result-drain contract: after a write, getMoreResults()==false and then
 *      getUpdateCount()==-1 (the CF/Lucee hang).
 *   2. A cursor-close failure after a completed write is not reported as a failed
 *      write, and Statement.close() retries the cursor close.
 *   3. DeciConfig with an undecodable value yields SQL NULL, not NullPointerException.
 *   4. setTransactionIsolation()/getTransactionIsolation() agree outside a transaction.
 *   5. pinisolation holds the level against engine requests.
 *
 * usage: java -cp <classes>;<driver jar> OfflineChecks
 */
public class OfflineChecks {
    static int failures = 0;

    static void check(String name, boolean ok, String detail) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + (ok ? "" : "  -> " + detail));
        if (!ok) failures++;
    }

    /** Stand-in for the wire protocol. Counts executeClose() calls and can fail the first N. */
    static class FakeProtocol implements InvocationHandler {
        int statementType = 3;
        int updateCount = 7;
        int closeCalls = 0;
        int failCloses = 0;

        public Object invoke(Object proxy, Method m, Object[] a) throws Throwable {
            String n = m.getName();
            if (n.equals("getStatementType")) return Integer.valueOf(statementType);
            if (n.equals("getUpdateCount")) return Integer.valueOf(updateCount);
            if (n.equals("executeClose")) {
                closeCalls++;
                if (closeCalls <= failCloses) throw new SQLException("simulated cursor close failure");
                return null;
            }
            return defaultValue(m);
        }
    }

    /** Stand-in for the connection: hands out the fake protocol, a real trace and message factory. */
    static class FakeConnection implements InvocationHandler {
        final UniJDBCTrace trace = new UniJDBCTrace();
        final UniJDBCMsgFactory msg = new UniJDBCMsgFactory();
        UniJDBCProtocol protocol;
        String deciConfig = null;
        boolean decodeToNull = false;

        public Object invoke(Object proxy, Method m, Object[] a) throws Throwable {
            String n = m.getName();
            if (n.equals("getTrace")) return trace;
            if (n.equals("getMsgFactory")) return msg;
            if (n.equals("createProtocol")) return protocol;
            if (n.equals("nativeSQL")) return a[0];
            if (n.equals("lockSession")) return Boolean.TRUE;
            if (n.equals("isUniverse")) return Boolean.TRUE;
            if (n.equals("getDeciConfig")) return deciConfig;
            if (n.equals("isNullValue")) return Boolean.FALSE;
            if (n.equals("decodeBytes")) return decodeToNull ? null : new String((byte[]) a[0]);
            if (n.equals("hashCode")) return Integer.valueOf(System.identityHashCode(proxy));
            if (n.equals("equals")) return Boolean.valueOf(proxy == a[0]);
            if (n.equals("toString")) return "FakeConnection";
            return defaultValue(m);
        }
    }

    static Object defaultValue(Method m) {
        Class<?> r = m.getReturnType();
        if (r == boolean.class) return Boolean.FALSE;
        if (r == int.class) return Integer.valueOf(0);
        if (r == long.class) return Long.valueOf(0L);
        if (r == short.class) return Short.valueOf((short) 0);
        if (r == byte.class) return Byte.valueOf((byte) 0);
        if (r == float.class) return Float.valueOf(0f);
        if (r == double.class) return Double.valueOf(0d);
        if (r == char.class) return Character.valueOf('\0');
        return null;
    }

    static UniJDBCConnection connection(FakeConnection h) {
        return (UniJDBCConnection) Proxy.newProxyInstance(OfflineChecks.class.getClassLoader(),
                new Class<?>[] { UniJDBCConnection.class }, h);
    }

    static UniJDBCProtocol protocol(FakeProtocol h) {
        return (UniJDBCProtocol) Proxy.newProxyInstance(OfflineChecks.class.getClassLoader(),
                new Class<?>[] { UniJDBCProtocol.class }, h);
    }

    public static void main(String[] args) throws Exception {
        // ---- 1. drain contract after a write
        FakeProtocol fp = new FakeProtocol();
        FakeConnection fc = new FakeConnection();
        fc.protocol = protocol(fp);
        UniJDBCStatementImpl st = new UniJDBCStatementImpl(connection(fc));
        boolean isRs = st.execute("UPDATE T SET A = 1");
        int first = st.getUpdateCount();
        boolean more = st.getMoreResults();
        int after = st.getUpdateCount();
        check("drain: execute() on a write returns false", !isRs, "returned true");
        check("drain: first getUpdateCount() is the row count", first == 7, "got " + first);
        check("drain: getMoreResults() is false, then getUpdateCount() is -1", !more && after == -1,
                "more=" + more + " count=" + after);
        check("drain: getMoreResults(int) behaves like the no-arg form", !st.getMoreResults(1), "returned true");
        check("write: cursor closed straight after the write", fp.closeCalls == 1, "closeCalls=" + fp.closeCalls);
        st.close();
        st.close();
        check("close: second close() is a no-op", st.isClosed() && fp.closeCalls == 1, "closeCalls=" + fp.closeCalls);

        // ---- 2. cursor-close failure after a completed write
        fp = new FakeProtocol();
        fp.failCloses = 1;
        fc = new FakeConnection();
        fc.protocol = protocol(fp);
        st = new UniJDBCStatementImpl(connection(fc));
        int n = -99;
        String thrown = null;
        try { n = st.executeUpdate("UPDATE T SET A = 1"); } catch (SQLException e) { thrown = e.toString(); }
        check("write: executeUpdate() returns the count when the cursor close fails", thrown == null && n == 7,
                "threw " + thrown + ", n=" + n);
        check("write: no result set is offered after the failed close", !st.getMoreResults(), "getMoreResults() true");
        st.close();
        check("write: close() retries the cursor close", fp.closeCalls == 2, "closeCalls=" + fp.closeCalls);

        fp = new FakeProtocol();
        fp.failCloses = 1;
        fc = new FakeConnection();
        fc.protocol = protocol(fp);
        st = new UniJDBCStatementImpl(connection(fc));
        thrown = null;
        try { st.execute("UPDATE T SET A = 1"); } catch (SQLException e) { thrown = e.toString(); }
        check("write: execute() does not throw when the cursor close fails",
                thrown == null && st.getUpdateCount() == 7, "threw " + thrown);

        // ---- 3. DeciConfig with an undecodable value
        fc = new FakeConnection();
        fc.deciConfig = ",";
        fc.decodeToNull = true;
        UniJDBCDECIMAL dec = new UniJDBCDECIMAL(connection(fc));
        thrown = null;
        try { dec.fromDatabase(new byte[] { '1', ',', '5' }); } catch (RuntimeException e) { thrown = e.toString(); }
        check("DeciConfig: undecodable value becomes NULL", thrown == null && dec.isNull(), "threw " + thrown);
        fc.decodeToNull = false;
        dec = new UniJDBCDECIMAL(connection(fc));
        dec.fromDatabase(new byte[] { '1', ',', '5' });
        check("DeciConfig: \"1,5\" parses as 1.5", !dec.isNull() && "1.5".equals(dec.toString()), "got " + dec);

        // ---- 4 and 5. isolation: get/set agreement, and the pin
        check("isolation: get reports the level that was set", isolationAfterSet(null, 2) == 2, "see above");
        check("isolation: pinisolation=0 ignores a request for 2", isolationAfterSet("0", 2) == 0, "see above");
        check("isolation: pinisolation=2 reports 2 from the start", isolationAfterSet("2", 8) == 2, "see above");

        System.out.println(failures == 0 ? "ALL OFFLINE CHECKS PASSED" : failures + " CHECK(S) FAILED");
        System.exit(failures == 0 ? 0 : 1);
    }

    /** Builds a protocol with a real Cfg (no connection is opened) and returns getIsoLevel() after setIsoLevel(). */
    static int isolationAfterSet(String pin, int request) throws Exception {
        FakeConnection fc = new FakeConnection();
        UniJDBCConnection c = connection(fc);
        Properties p = new Properties();
        p.setProperty("host", "offline.invalid");
        p.setProperty("account", "NONE");
        p.setProperty("dbmstype", "UNIVERSE");
        if (pin != null) p.setProperty("pinisolation", pin);
        UniJDBCProtocolU2Impl proto = new UniJDBCProtocolU2Impl(c);
        UniJDBCConnectionCfg cfg = new UniJDBCConnectionCfg(c, new UniJDBCProperties(p));
        Field f = UniJDBCProtocolU2Impl.class.getDeclaredField("mConfig");
        f.setAccessible(true);
        f.set(proto, cfg);
        proto.setIsoLevel(request);
        return proto.getIsoLevel();
    }
}
