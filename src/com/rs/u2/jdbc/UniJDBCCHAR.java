/*    */ package com.rs.u2.jdbc;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UniJDBCCHAR
/*    */   extends UniJDBCBaseString
/*    */ {
/*    */   public UniJDBCCHAR(UniJDBCConnection paramUniJDBCConnection) {
/* 16 */     super(paramUniJDBCConnection, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public UniJDBCCHAR(UniJDBCConnection paramUniJDBCConnection, String paramString) {
/* 24 */     super(paramUniJDBCConnection, 1, paramString);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 32 */     if (isNull()) {
/* 33 */       return this.mConnection.getNullDisplay();
/*    */     }
/* 35 */     if (this.mPrecision > 0) {
/* 36 */       String str; int i = this.mValue.length();
/*    */ 
/*    */       
/* 39 */       if (i > this.mPrecision) {
/* 40 */         str = this.mValue.substring(0, this.mPrecision);
/*    */ 
/*    */ 
/*    */       
/*    */       }
/*    */       else {
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 50 */         str = this.mValue;
/*    */       } 
/*    */       
/* 53 */       return str;
/*    */     } 
/* 55 */     return this.mValue;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCCHAR.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */