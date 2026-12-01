/*     */ package com.rs.u2.jdbcx;
/*     */ 
/*     */ import com.rs.u2.jdbc.UniJDBCConnection;
/*     */ import com.rs.u2.jdbc.UniJDBCMsgFactory;
/*     */ import com.rs.u2.jdbc.UniJDBCTrace;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Properties;
/*     */ import java.util.Vector;
/*     */ import javax.sql.ConnectionEvent;
/*     */ import javax.sql.ConnectionEventListener;
/*     */ import javax.sql.PooledConnection;
/*     */ import javax.sql.StatementEventListener;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCPooledConnection
/*     */   implements PooledConnection
/*     */ {
/*  60 */   private Vector listeners = null;
/*  61 */   private Properties DSProp = null;
/*  62 */   private UniJDBCReUsableConnection conn = null;
/*  63 */   private UniJDBCConnectionPoolDataSource cpds = null;
/*  64 */   protected long timeInPool = 0L;
/*  65 */   private UniJDBCTrace trace = null;
/*  66 */   private UniJDBCMsgFactory mMsgFactory = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCPooledConnection() throws SQLException {
/*  76 */     this.listeners = new Vector();
/*  77 */     this.DSProp = null;
/*  78 */     this.conn = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCPooledConnection(UniJDBCConnectionPoolDataSource paramUniJDBCConnectionPoolDataSource) throws SQLException {
/*  96 */     this.cpds = paramUniJDBCConnectionPoolDataSource;
/*  97 */     this.conn = null;
/*  98 */     this.listeners = new Vector();
/*     */     
/* 100 */     synchronized (this.cpds) {
/*     */ 
/*     */       
/* 103 */       this.DSProp = this.cpds.getDsProperties();
/*     */       
/* 105 */       this.mMsgFactory = this.cpds.getMsgFactory();
/*     */       
/* 107 */       this.cpds.checkMaxConnections();
/* 108 */       establishConnection();
/* 109 */       this.cpds.incConnectionCount(1);
/*     */     } 
/*     */     
/* 112 */     if (this.trace != null && this.trace.mLevel >= 1)
/*     */     {
/* 114 */       this.trace.writeTrace("UniJDBCPooledConnection.java:UniJDBCPooledConnection() got pooled conn.");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Connection getConnection() throws SQLException {
/* 127 */     if (this.trace != null && this.trace.mLevel >= 1)
/* 128 */       this.trace.writeTrace("UniJDBCPooledConnection.java:getConnection() callled"); 
/* 129 */     return (Connection)this.conn;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() throws SQLException {
/* 142 */     if (this.conn == null) {
/*     */       return;
/*     */     }
/* 145 */     if (this.trace != null && this.trace.mLevel >= 1) {
/* 146 */       this.trace.writeTrace("UniJDBCPooledConnection.java:close() callled");
/*     */     }
/* 148 */     synchronized (this.cpds) {
/*     */       
/* 150 */       this.conn.hardClose();
/* 151 */       this.cpds.incConnectionCount(-1);
/*     */     } 
/* 153 */     this.conn = null;
/*     */     
/* 155 */     if (this.trace != null && this.trace.mLevel >= 1) {
/* 156 */       this.trace.writeTrace("UniJDBCPooledConnection.java:close() exited");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void addConnectionEventListener(ConnectionEventListener paramConnectionEventListener) {
/* 167 */     this.listeners.addElement(paramConnectionEventListener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void removeConnectionEventListener(ConnectionEventListener paramConnectionEventListener) {
/* 178 */     if (this.trace != null && this.trace.mLevel >= 1)
/* 179 */       this.trace.writeTrace("UniJDBCPooledConnection.java:removeConnectionEventListener() called"); 
/* 180 */     this.listeners.removeElement(paramConnectionEventListener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void notifyListeners() throws SQLException {
/* 189 */     if (this.trace != null && this.trace.mLevel >= 1) {
/* 190 */       this.trace.writeTrace("UniJDBCPooledConnection.java:notifyListeners() callled");
/*     */     }
/* 192 */     notifyListenersOfErrors(null);
/*     */     
/* 194 */     if (this.trace != null && this.trace.mLevel >= 1) {
/* 195 */       this.trace.writeTrace("UniJDBCPooledConnection.java:notifyListeners() exited.");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void notifyListenersOfErrors(SQLException paramSQLException) throws SQLException {
/* 204 */     if (this.trace != null && this.trace.mLevel >= 1) {
/* 205 */       this.trace.writeTrace("UniJDBCPooledConnection.java:notifyListenersOfErrors() callled");
/*     */     }
/* 207 */     int i = 0; byte b = 0;
/* 208 */     ConnectionEventListener connectionEventListener = null;
/* 209 */     Vector<ConnectionEventListener> vector = null;
/*     */     
/* 211 */     synchronized (this.listeners) {
/*     */       
/* 213 */       vector = (Vector)this.listeners.clone();
/*     */     } 
/*     */     
/* 216 */     i = vector.size();
/* 217 */     for (b = 0; b < i; b++) {
/*     */ 
/*     */       
/* 220 */       connectionEventListener = vector.elementAt(b);
/* 221 */       if (paramSQLException == null) {
/* 222 */         connectionEventListener.connectionClosed(new ConnectionEvent(this));
/*     */       } else {
/*     */         
/* 225 */         connectionEventListener
/* 226 */           .connectionErrorOccurred(new ConnectionEvent(this, paramSQLException));
/* 227 */         throw paramSQLException;
/*     */       } 
/*     */     } 
/* 230 */     if (this.trace != null && this.trace.mLevel >= 1) {
/* 231 */       this.trace.writeTrace("UniJDBCPooledConnection.java:notifyListenersOfErrors() exited.");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void establishConnection() throws SQLException {
/* 296 */     String str1 = null;
/*     */     
/* 298 */     String str2 = this.DSProp.getProperty("odbcdsn");
/* 299 */     String str3 = this.DSProp.getProperty("host");
/* 300 */     String str4 = this.DSProp.getProperty("account");
/*     */     
/* 302 */     if (str2 != null && str4 != null) {
/* 303 */       str1 = "jdbc:rs-u2:" + str2 + ":" + str4;
/* 304 */     } else if (str3 != null && str4 != null) {
/* 305 */       str1 = "jdbc:rs-u2://" + str3 + ":" + str4;
/*     */     } 
/*     */     
/*     */     try {
/* 309 */       this.conn = getClientServerReUsable(str1, null);
/* 310 */     } catch (SQLException sQLException) {
/* 311 */       throw sQLException;
/* 312 */     } catch (Exception exception) {
/*     */       
/* 314 */       throw this.mMsgFactory.createException(951101, new Object[] { exception.toString() });
/*     */     } 
/*     */     
/* 317 */     if (this.conn != null) {
/*     */       
/* 319 */       this.trace = ((UniJDBCConnection)this.conn).getTrace();
/*     */       
/* 321 */       if (this.trace.mLevel >= 1) {
/* 322 */         this.trace.writeTrace("UniJDBCPooledConnection:establishConnection() go a conn.");
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean IsSocketAlive() {
/* 329 */     return this.conn.IsSocketAlive();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimeInPool() {
/* 337 */     this.timeInPool = System.currentTimeMillis();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private UniJDBCReUsableConnection getClientServerReUsable(String paramString1, String paramString2) throws SQLException {
/* 415 */     return new UniJDBCSqliConnReUsableConnection(this, paramString1, this.DSProp, paramString2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniJDBCConnectionPoolDataSource getCPDS() {
/* 425 */     return this.cpds;
/*     */   }
/*     */   
/*     */   public void addStatementEventListener(StatementEventListener paramStatementEventListener) {}
/*     */   
/*     */   public void removeStatementEventListener(StatementEventListener paramStatementEventListener) {}
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCPooledConnection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */