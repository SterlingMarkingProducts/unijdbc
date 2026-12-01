/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.SQLException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class UniJDBCObjectBuilder
/*     */ {
/*     */   protected UniJDBCConnection mConnection;
/*     */   protected UniJDBCMsgFactory mMsgFactory;
/*     */   
/*     */   protected UniJDBCObjectBuilder(UniJDBCConnection paramUniJDBCConnection) {
/*  19 */     this.mConnection = paramUniJDBCConnection;
/*  20 */     this.mMsgFactory = paramUniJDBCConnection.getMsgFactory();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int toSQLType(int paramInt) {
/*  30 */     switch (paramInt) {
/*     */       case 3:
/*  32 */         return 3;
/*     */       case 2:
/*  34 */         return 2;
/*     */       case 8:
/*  36 */         return 8;
/*     */       case 6:
/*  38 */         return 6;
/*     */       case 7:
/*  40 */         return 7;
/*     */       case 4:
/*  42 */         return 4;
/*     */       case 5:
/*  44 */         return 5;
/*     */       case 9:
/*  46 */         return 91;
/*     */       case 10:
/*  48 */         return 92;
/*     */       case 12:
/*  50 */         return 12;
/*     */       case 1:
/*  52 */         return 1;
/*     */     } 
/*  54 */     return 1111;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String getLocalTypeName(int paramInt) {
/*  64 */     switch (paramInt) {
/*     */       case 3:
/*  66 */         return "DECIMAL";
/*     */       case 2:
/*  68 */         return "NUMERIC";
/*     */       case 8:
/*  70 */         return "DOUBLE PRECISION";
/*     */       case 6:
/*  72 */         return "FLOAT";
/*     */       case 7:
/*  74 */         return "REAL";
/*     */       case 4:
/*  76 */         return "INTEGER";
/*     */       case 5:
/*  78 */         return "SMALLINT";
/*     */       case 9:
/*  80 */         return "DATE";
/*     */       case 10:
/*  82 */         return "TIME";
/*     */       case 12:
/*  84 */         return "VARCHAR";
/*     */       case 1:
/*  86 */         return "CHAR";
/*     */     } 
/*  88 */     return "unknown";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isLocalTypeCaseSensitive(int paramInt) {
/*  96 */     switch (paramInt) {
/*     */       case 2:
/*     */       case 3:
/*     */       case 4:
/*     */       case 5:
/*     */       case 6:
/*     */       case 7:
/*     */       case 8:
/*     */       case 9:
/*     */       case 10:
/* 106 */         return false;
/*     */     } 
/*     */ 
/*     */     
/* 110 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isLocalTypeSigned(int paramInt) {
/* 119 */     switch (paramInt) {
/*     */       case 2:
/*     */       case 3:
/*     */       case 4:
/*     */       case 5:
/*     */       case 6:
/*     */       case 7:
/*     */       case 8:
/* 127 */         return true;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 133 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getLocalTypeScale(int paramInt) {
/* 142 */     switch (paramInt) {
/*     */       case 2:
/*     */       case 3:
/*     */       case 6:
/*     */       case 7:
/*     */       case 8:
/* 148 */         return 16;
/*     */     } 
/* 150 */     return -1;
/*     */   }
/*     */   
/*     */   public abstract int toLocalType(int paramInt) throws SQLException;
/*     */   
/*     */   public abstract UniJDBCObject createObject(int paramInt);
/*     */   
/*     */   public abstract UniJDBCObject toJDBCObject(Object paramObject) throws SQLException;
/*     */   
/*     */   public abstract UniJDBCObject toJDBCObject(Object paramObject, int paramInt) throws SQLException;
/*     */   
/*     */   public abstract UniJDBCObject toJDBCObject(Object paramObject, int paramInt1, int paramInt2) throws SQLException;
/*     */   
/*     */   public abstract Object toJAVAObject(UniJDBCObject paramUniJDBCObject, int paramInt1, int paramInt2) throws SQLException;
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCObjectBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */