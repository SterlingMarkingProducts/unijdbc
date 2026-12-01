/*     */ package com.rs.u2.jdbcx;
/*     */ 
/*     */ import com.rs.u2.jdbc.UniJDBCConnection;
/*     */ import com.rs.u2.jdbc.UniJDBCTrace;
/*     */ import java.sql.Connection;
/*     */ import javax.sql.ConnectionEvent;
/*     */ import javax.sql.ConnectionEventListener;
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
/*     */ public class UniJDBCConnectionEventListener
/*     */   implements ConnectionEventListener
/*     */ {
/*  51 */   private UniJDBCConnectionPoolManager UniJDBCCPM = null;
/*     */   
/*  53 */   private UniJDBCTrace trace = null;
/*     */ 
/*     */   
/*     */   public void UniJDBCConnectionEventListener() {
/*  57 */     this.UniJDBCCPM = null;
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
/*     */   public void connectionClosed(ConnectionEvent paramConnectionEvent) {
/*  70 */     UniJDBCPooledConnection uniJDBCPooledConnection = (UniJDBCPooledConnection)paramConnectionEvent.getSource();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  76 */       Connection connection = uniJDBCPooledConnection.getConnection();
/*  77 */       this.trace = ((UniJDBCConnection)connection).getTrace();
/*  78 */       if (this.trace.mLevel >= 1) {
/*  79 */         this.trace.writeTrace("UniJDBCConnectionEventListener:connectionClosed(): called.");
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*  86 */     catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  90 */     if (this.UniJDBCCPM != null) {
/*  91 */       this.UniJDBCCPM.recycleConnection(uniJDBCPooledConnection, 0);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     if (this.trace.mLevel >= 1) {
/* 100 */       this.trace.writeTrace("ConnectionEventListener:connectionClosed() exited.");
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
/*     */   public void connectionErrorOccurred(ConnectionEvent paramConnectionEvent) {
/* 113 */     UniJDBCPooledConnection uniJDBCPooledConnection = (UniJDBCPooledConnection)paramConnectionEvent.getSource();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 118 */       Connection connection = uniJDBCPooledConnection.getConnection();
/* 119 */       this.trace = ((UniJDBCConnection)connection).getTrace();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 125 */       if (this.trace.mLevel >= 1) {
/* 126 */         this.trace.writeTrace("UniJDBCConnectionEventListener:connectionErrorOccurred(): called.");
/*     */       
/*     */       }
/*     */     }
/* 130 */     catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 135 */     if (this.UniJDBCCPM != null) {
/* 136 */       this.UniJDBCCPM.recycleConnection(uniJDBCPooledConnection, 1);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 145 */     if (this.trace.mLevel >= 1) {
/* 146 */       this.trace.writeTrace("ConnectionEventListener:connectionErrorOccurred() exited.");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void setParent(UniJDBCConnectionPoolManager paramUniJDBCConnectionPoolManager) {
/* 153 */     this.UniJDBCCPM = paramUniJDBCConnectionPoolManager;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCConnectionEventListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */