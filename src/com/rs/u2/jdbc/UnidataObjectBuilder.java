/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Time;
/*     */ import java.sql.Timestamp;
/*     */ 
/*     */ public class UnidataObjectBuilder
/*     */   extends UniJDBCObjectBuilder
/*     */ {
/*     */   public UnidataObjectBuilder(UniJDBCConnection paramUniJDBCConnection) {
/*  13 */     super(paramUniJDBCConnection);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int toLocalType(int paramInt) throws SQLException {
/*  23 */     switch (paramInt)
/*     */     
/*     */     { 
/*     */       case -5:
/*     */       case -4:
/*     */       case -3:
/*     */       case -2:
/*     */       case 0:
/*     */       case 2000:
/*     */       case 2001:
/*     */       case 2002:
/*     */       case 2003:
/*     */       case 2004:
/*     */       case 2005:
/*     */       case 2006:
/*  38 */         throw this.mMsgFactory.createException(950006);
/*     */       
/*     */       case -7:
/*     */       case -6:
/*     */       case 2:
/*     */       case 3:
/*     */       case 4:
/*     */       case 5:
/*     */       case 6:
/*     */       case 7:
/*     */       case 8:
/*  49 */         b = 6;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  76 */         return b;case -1: case 1: case 12: b = 12; return b;case 91: b = 9; return b;case 92: b = 10; return b;case 93: b = 11; return b; }  byte b = 12; return b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCObject createObject(int paramInt) {
/*     */     UniJDBCFLOAT uniJDBCFLOAT;
/*     */     UniJDBCDATE uniJDBCDATE;
/*     */     UniJDBCTIME uniJDBCTIME;
/*  86 */     switch (paramInt) {
/*     */       case 2:
/*     */       case 3:
/*     */       case 4:
/*     */       case 5:
/*     */       case 6:
/*     */       case 7:
/*     */       case 8:
/*  94 */         return new UniJDBCFLOAT(this.mConnection);
/*     */       
/*     */       case 9:
/*  97 */         return new UniJDBCDATE(this.mConnection);
/*     */       
/*     */       case 10:
/* 100 */         return new UniJDBCTIME(this.mConnection);
/*     */ 
/*     */       
/*     */       case 11:
/* 104 */         return new UniJDBCDateTime(this.mConnection);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 109 */     return new UniJDBCVARCHAR(this.mConnection);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCObject toJDBCObject(Object paramObject) throws SQLException {
/*     */     UniJDBCVARCHAR uniJDBCVARCHAR;
/* 121 */     if (paramObject instanceof String) {
/* 122 */       UniJDBCVARCHAR uniJDBCVARCHAR1 = new UniJDBCVARCHAR(this.mConnection);
/* 123 */       uniJDBCVARCHAR1.fromString((String)paramObject);
/* 124 */       uniJDBCVARCHAR = uniJDBCVARCHAR1;
/* 125 */     } else if (paramObject instanceof Date) {
/* 126 */       UniJDBCDATE uniJDBCDATE2 = new UniJDBCDATE(this.mConnection);
/* 127 */       uniJDBCDATE2.fromDate((Date)paramObject);
/* 128 */       UniJDBCDATE uniJDBCDATE1 = uniJDBCDATE2;
/* 129 */     } else if (paramObject instanceof Time) {
/* 130 */       UniJDBCTIME uniJDBCTIME2 = new UniJDBCTIME(this.mConnection);
/* 131 */       uniJDBCTIME2.fromTime((Time)paramObject);
/* 132 */       UniJDBCTIME uniJDBCTIME1 = uniJDBCTIME2;
/* 133 */     } else if (paramObject instanceof BigDecimal) {
/* 134 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 135 */       uniJDBCFLOAT2.fromDecimal((BigDecimal)paramObject);
/* 136 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 137 */     } else if (paramObject instanceof Long) {
/* 138 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 139 */       uniJDBCFLOAT2.fromLong((Long)paramObject);
/* 140 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 141 */     } else if (paramObject instanceof Double) {
/* 142 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 143 */       uniJDBCFLOAT2.fromDouble((Double)paramObject);
/* 144 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 145 */     } else if (paramObject instanceof Float) {
/* 146 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 147 */       uniJDBCFLOAT2.fromFloat((Float)paramObject);
/* 148 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 149 */     } else if (paramObject instanceof Integer) {
/* 150 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 151 */       uniJDBCFLOAT2.fromInt((Integer)paramObject);
/* 152 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 153 */     } else if (paramObject instanceof Short) {
/* 154 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 155 */       uniJDBCFLOAT2.fromShort((Short)paramObject);
/* 156 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 157 */     } else if (paramObject instanceof Byte) {
/* 158 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 159 */       uniJDBCFLOAT2.fromByte((Byte)paramObject);
/* 160 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 161 */     } else if (paramObject instanceof Timestamp) {
/* 162 */       UniJDBCDateTime uniJDBCDateTime2 = new UniJDBCDateTime(this.mConnection);
/* 163 */       uniJDBCDateTime2.fromTimestamp((Timestamp)paramObject);
/* 164 */       UniJDBCDateTime uniJDBCDateTime1 = uniJDBCDateTime2;
/*     */     } else {
/* 166 */       UniJDBCVARCHAR uniJDBCVARCHAR1 = new UniJDBCVARCHAR(this.mConnection);
/* 167 */       uniJDBCVARCHAR1.fromString(paramObject.toString());
/* 168 */       uniJDBCVARCHAR = uniJDBCVARCHAR1;
/*     */     } 
/* 170 */     return uniJDBCVARCHAR;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCObject toJDBCObject(Object paramObject, int paramInt) throws SQLException {
/* 178 */     return toJDBCObject(paramObject, paramInt, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCObject toJDBCObject(Object paramObject, int paramInt1, int paramInt2) throws SQLException {
/* 186 */     String str = paramObject.toString();
/*     */     
/* 188 */     UniJDBCObject uniJDBCObject = createObject(paramInt1);
/*     */     
/* 190 */     if (paramInt2 >= 0) {
/* 191 */       uniJDBCObject.setScale(paramInt2);
/*     */     }
/* 193 */     uniJDBCObject.fromString(str);
/*     */     
/* 195 */     return uniJDBCObject;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object toJAVAObject(UniJDBCObject paramUniJDBCObject, int paramInt1, int paramInt2) throws SQLException {
/*     */     Date date;
/*     */     Time time;
/* 203 */     Double double_ = null;
/*     */     
/* 205 */     switch (paramInt1) {
/*     */       case 2:
/*     */       case 3:
/*     */       case 4:
/*     */       case 5:
/*     */       case 6:
/*     */       case 7:
/*     */       case 8:
/* 213 */         if (!paramUniJDBCObject.isNull()) {
/* 214 */           double_ = new Double(paramUniJDBCObject.toDouble());
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 231 */         return double_;
/*     */       case 9:
/*     */         return paramUniJDBCObject.toDate();
/*     */       case 10:
/*     */         return paramUniJDBCObject.toTime();
/*     */       case 11:
/*     */         return paramUniJDBCObject.toTimestamp();
/*     */     } 
/*     */     return paramUniJDBCObject.toString();
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UnidataObjectBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */