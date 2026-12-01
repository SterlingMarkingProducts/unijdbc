/*    */ package com.rs.u2.jdbc;
/*    */ 
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UniJDBCExceptionSupport
/*    */ {
/*    */   private UniJDBCConnection mConnection;
/*    */   protected UniJDBCMsgFactory mMsgFactory;
/*    */   private SQLException mCurrent;
/*    */   private SQLException mFirst;
/*    */   
/*    */   public UniJDBCExceptionSupport(UniJDBCConnection paramUniJDBCConnection) {
/* 16 */     this.mConnection = paramUniJDBCConnection;
/* 17 */     this.mMsgFactory = this.mConnection.getMsgFactory();
/* 18 */     this.mFirst = null;
/* 19 */     this.mCurrent = null;
/*    */   }
/*    */ 
/*    */   
/*    */   void clearExceptions() {
/* 24 */     this.mFirst = null;
/* 25 */     this.mCurrent = null;
/*    */   }
/*    */ 
/*    */   
/*    */   void throwException() throws SQLException {
/* 30 */     SQLException sQLException = this.mFirst;
/*    */     
/* 32 */     this.mFirst = this.mCurrent = null;
/*    */     
/* 34 */     if (sQLException != null)
/*    */     {
/* 36 */       throw sQLException;
/*    */     }
/* 38 */     throw this.mMsgFactory.createException(951101, new Exception("no exception to throw."));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void linkExceptions(SQLException paramSQLException) {
/* 44 */     if (this.mFirst == null) {
/* 45 */       this.mFirst = this.mCurrent = paramSQLException;
/*    */     } else {
/* 47 */       this.mCurrent.setNextException(paramSQLException);
/* 48 */       this.mCurrent = paramSQLException;
/*    */     } 
/* 50 */     this.mCurrent.setNextException(null);
/*    */   }
/*    */ 
/*    */   
/*    */   private void linkExceptionsThrow(SQLException paramSQLException) throws SQLException {
/* 55 */     linkExceptions(paramSQLException);
/* 56 */     throwException();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void addAndThrowException(int paramInt, Exception paramException) throws SQLException {
/* 62 */     linkExceptionsThrow(this.mMsgFactory.createException(paramInt, paramException));
/*    */   }
/*    */ 
/*    */   
/*    */   void addException(int paramInt, Exception paramException) {
/* 67 */     linkExceptions(this.mMsgFactory.createException(paramInt, paramException));
/*    */   }
/*    */ 
/*    */   
/*    */   void addAndThrowException(int paramInt) throws SQLException {
/* 72 */     linkExceptionsThrow(this.mMsgFactory.createException(paramInt));
/*    */   }
/*    */ 
/*    */   
/*    */   void addException(int paramInt) {
/* 77 */     linkExceptions(this.mMsgFactory.createException(paramInt));
/*    */   }
/*    */ 
/*    */   
/*    */   void addAndThrowException(String paramString1, String paramString2, int paramInt) throws SQLException {
/* 82 */     linkExceptionsThrow(this.mMsgFactory.createException(paramString1, paramString2, paramInt));
/*    */   }
/*    */ 
/*    */   
/*    */   void addException(String paramString1, String paramString2, int paramInt) {
/* 87 */     linkExceptions(this.mMsgFactory.createException(paramString1, paramString2, paramInt));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void addAndThrowException(int paramInt, String paramString) throws SQLException {
/* 93 */     linkExceptionsThrow(this.mMsgFactory.createException(paramInt, paramString));
/*    */   }
/*    */ 
/*    */   
/*    */   void addException(int paramInt, String paramString) {
/* 98 */     linkExceptions(this.mMsgFactory.createException(paramInt, paramString));
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCExceptionSupport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */