/*     */ package com.rs.u2.jdbcx;
/*     */ 
/*     */ import com.rs.u2.jdbc.UniJDBCConnectionImpl;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Properties;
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
/*     */ public class UniJDBCSqliConnReUsableConnection
/*     */   extends UniJDBCConnectionImpl
/*     */   implements UniJDBCReUsableConnection
/*     */ {
/*     */   UniJDBCPooledConnection parentPoolConn;
/*     */   Properties connProperties;
/*     */   String ldbName;
/*     */   private UniJDBCConnectionPoolDataSource cpds;
/*     */   
/*     */   public UniJDBCSqliConnReUsableConnection(UniJDBCPooledConnection paramUniJDBCPooledConnection, String paramString1, Properties paramProperties, String paramString2) throws SQLException {
/*  83 */     super(paramString1, paramProperties, true);
/*  84 */     this.parentPoolConn = paramUniJDBCPooledConnection;
/*  85 */     this.connProperties = paramProperties;
/*  86 */     this.cpds = this.parentPoolConn.getCPDS();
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
/*     */   public void close() throws SQLException {
/* 105 */     int i = this.cpds.getUniJDBCCPMPCRefreshMode();
/* 106 */     int j = i;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 111 */       restoreDefaultProperties();
/* 112 */     } catch (SQLException sQLException) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 119 */       this.parentPoolConn.notifyListenersOfErrors(sQLException);
/*     */       
/* 121 */       throw sQLException;
/*     */     } 
/*     */     
/* 124 */     if (i == 11) {
/*     */       
/* 126 */       j = 3;
/*     */       
/* 128 */       RefreshingThread refreshingThread = new RefreshingThread(this, j);
/*     */       
/* 130 */       refreshingThread.start();
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 135 */     refreshConnection(j);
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
/*     */   void refreshConnection(int paramInt) throws SQLException {
/*     */     try {
/* 153 */       this.cpds.incRefreshConnectionCount(1);
/* 154 */       refresh(paramInt);
/*     */     
/*     */     }
/* 157 */     catch (SQLException sQLException) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 165 */       this.parentPoolConn.notifyListenersOfErrors(sQLException);
/*     */       
/* 167 */       this.cpds.incRefreshConnectionCount(-1);
/* 168 */       throw sQLException;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 177 */     this.parentPoolConn.notifyListeners();
/* 178 */     this.cpds.incRefreshConnectionCount(-1);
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
/*     */   public void hardClose() throws SQLException {
/* 192 */     super.close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean IsSocketAlive() {
/* 201 */     return super.IsSocketAlive();
/*     */   }
/*     */   
/*     */   private class RefreshingThread
/*     */     extends Thread {
/*     */     private UniJDBCSqliConnReUsableConnection mConnection;
/*     */     private int mRefreshMethod;
/*     */     
/*     */     public RefreshingThread(UniJDBCSqliConnReUsableConnection param1UniJDBCSqliConnReUsableConnection1, int param1Int) {
/* 210 */       this.mConnection = param1UniJDBCSqliConnReUsableConnection1;
/* 211 */       this.mRefreshMethod = param1Int;
/*     */     }
/*     */ 
/*     */     
/*     */     public void run() {
/*     */       try {
/* 217 */         this.mConnection.refreshConnection(this.mRefreshMethod);
/* 218 */       } catch (SQLException sQLException) {
/*     */         // Refresh-on-return-to-pool failures used to be invisible; surface them
/*     */         // to the pool listener so stale / lock-holding connections are evicted.
/*     */         try {
/*     */           this.mConnection.parentPoolConn.notifyListenersOfErrors(sQLException);
/*     */         } catch (SQLException ignored) {}
/*     */       }
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCSqliConnReUsableConnection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */