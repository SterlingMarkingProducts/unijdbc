/*    */ package com.rs.u2.jdbc;
/*    */ 
/*    */ import java.math.BigDecimal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UniJDBCDECIMAL
/*    */   extends UniJDBCBaseDecimal
/*    */ {
/*    */   public UniJDBCDECIMAL(UniJDBCConnection paramUniJDBCConnection) {
/* 16 */     super(paramUniJDBCConnection, 3);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public UniJDBCDECIMAL(UniJDBCConnection paramUniJDBCConnection, BigDecimal paramBigDecimal) {
/* 24 */     super(paramUniJDBCConnection, 3, paramBigDecimal);
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCDECIMAL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */