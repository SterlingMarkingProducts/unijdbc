/*    */ package com.rs.u2.jdbc;
/*    */ 
/*    */ import java.sql.ParameterMetaData;
/*    */ import java.sql.SQLException;
/*    */ 
/*    */ public class UniParameterMetaData
/*    */   implements ParameterMetaData {
/*  8 */   protected UniJDBCParaMarker[] paraMarks = null;
/*    */   
/*    */   protected UniJDBCMsgFactory msgFactory;
/*    */   
/*    */   public UniParameterMetaData(UniJDBCParaMarker[] paramArrayOfUniJDBCParaMarker, UniJDBCMsgFactory paramUniJDBCMsgFactory) {
/* 13 */     this.paraMarks = paramArrayOfUniJDBCParaMarker;
/* 14 */     this.msgFactory = paramUniJDBCMsgFactory;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> T unwrap(Class<T> paramClass) throws SQLException {
/* 19 */     return paramClass.cast(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isWrapperFor(Class<?> paramClass) throws SQLException {
/* 24 */     return paramClass.isInstance(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getParameterCount() throws SQLException {
/* 29 */     return (this.paraMarks == null) ? 0 : this.paraMarks.length;
/*    */   }
/*    */ 
/*    */   
/*    */   public int isNullable(int paramInt) throws SQLException {
/* 34 */     checkParamRange(paramInt);
/* 35 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isSigned(int paramInt) throws SQLException {
/* 40 */     checkParamRange(paramInt);
/* 41 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getPrecision(int paramInt) throws SQLException {
/* 46 */     checkParamRange(paramInt);
/* 47 */     return 254;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getScale(int paramInt) throws SQLException {
/* 52 */     checkParamRange(paramInt);
/* 53 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getParameterType(int paramInt) throws SQLException {
/* 58 */     checkParamRange(paramInt);
/* 59 */     return 12;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getParameterTypeName(int paramInt) throws SQLException {
/* 64 */     checkParamRange(paramInt);
/* 65 */     return "VARCHAR";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getParameterClassName(int paramInt) throws SQLException {
/* 70 */     checkParamRange(paramInt);
/* 71 */     return "java.lang.String";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getParameterMode(int paramInt) throws SQLException {
/* 76 */     checkParamRange(paramInt);
/* 77 */     return 2;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void checkParamRange(int paramInt) throws SQLException {
/* 82 */     if (this.paraMarks == null || paramInt < 1 || paramInt > this.paraMarks.length)
/*    */     {
/* 84 */       throw this.msgFactory.createException(930009);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniParameterMetaData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */