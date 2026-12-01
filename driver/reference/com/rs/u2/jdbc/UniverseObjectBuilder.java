/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Time;
/*     */ 
/*     */ 
/*     */ public class UniverseObjectBuilder
/*     */   extends UniJDBCObjectBuilder
/*     */ {
/*     */   public UniverseObjectBuilder(UniJDBCConnection paramUniJDBCConnection) {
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
/*     */     { case -5:
/*     */       case -4:
/*     */       case -3:
/*     */       case -2:
/*     */       case 0:
/*     */       case 93:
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
/*     */       case 4:
/*  43 */         b = 4;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  85 */         return b;case 5: b = 5; return b;case 2: case 3: b = 3; return b;case 7: case 8: b = 8; return b;case 6: b = 6; return b;case 1: b = 1; return b;case -1: case 12: b = 12; return b;case 91: b = 9; return b;case 92: b = 10; return b; }  byte b = 12; return b;
/*     */   } public UniJDBCObject createObject(int paramInt) {
/*     */     UniJDBCDECIMAL uniJDBCDECIMAL;
/*     */     UniJDBCDOUBLE uniJDBCDOUBLE;
/*     */     UniJDBCFLOAT uniJDBCFLOAT;
/*     */     UniJDBCINTEGER uniJDBCINTEGER;
/*     */     UniJDBCSMALLINT uniJDBCSMALLINT;
/*     */     UniJDBCDATE uniJDBCDATE;
/*     */     UniJDBCTIME uniJDBCTIME;
/*     */     UniJDBCDateTime uniJDBCDateTime;
/*  95 */     switch (paramInt) {
/*     */       case 2:
/*     */       case 3:
/*  98 */         return new UniJDBCDECIMAL(this.mConnection);
/*     */       
/*     */       case 8:
/* 101 */         return new UniJDBCDOUBLE(this.mConnection);
/*     */       
/*     */       case 6:
/*     */       case 7:
/* 105 */         return new UniJDBCFLOAT(this.mConnection);
/*     */       
/*     */       case 4:
/* 108 */         return new UniJDBCINTEGER(this.mConnection);
/*     */       
/*     */       case 5:
/* 111 */         return new UniJDBCSMALLINT(this.mConnection);
/*     */       
/*     */       case 9:
/* 114 */         return new UniJDBCDATE(this.mConnection);
/*     */       
/*     */       case 10:
/* 117 */         return new UniJDBCTIME(this.mConnection);
/*     */       
/*     */       case 11:
/* 120 */         return new UniJDBCDateTime(this.mConnection);
/*     */       
/*     */       case 1:
/* 123 */         return new UniJDBCCHAR(this.mConnection);
/*     */     } 
/*     */ 
/*     */     
/* 127 */     return new UniJDBCVARCHAR(this.mConnection);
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
/* 139 */     if (paramObject instanceof String) {
/* 140 */       UniJDBCVARCHAR uniJDBCVARCHAR1 = new UniJDBCVARCHAR(this.mConnection);
/* 141 */       uniJDBCVARCHAR1.fromString((String)paramObject);
/* 142 */       uniJDBCVARCHAR = uniJDBCVARCHAR1;
/* 143 */     } else if (paramObject instanceof Date) {
/* 144 */       UniJDBCDATE uniJDBCDATE2 = new UniJDBCDATE(this.mConnection);
/* 145 */       uniJDBCDATE2.fromDate((Date)paramObject);
/* 146 */       UniJDBCDATE uniJDBCDATE1 = uniJDBCDATE2;
/* 147 */     } else if (paramObject instanceof Time) {
/* 148 */       UniJDBCTIME uniJDBCTIME2 = new UniJDBCTIME(this.mConnection);
/* 149 */       uniJDBCTIME2.fromTime((Time)paramObject);
/* 150 */       UniJDBCTIME uniJDBCTIME1 = uniJDBCTIME2;
/* 151 */     } else if (paramObject instanceof BigDecimal) {
/* 152 */       UniJDBCDECIMAL uniJDBCDECIMAL2 = new UniJDBCDECIMAL(this.mConnection);
/* 153 */       uniJDBCDECIMAL2.fromDecimal((BigDecimal)paramObject);
/* 154 */       UniJDBCDECIMAL uniJDBCDECIMAL1 = uniJDBCDECIMAL2;
/* 155 */     } else if (paramObject instanceof Long) {
/* 156 */       UniJDBCDECIMAL uniJDBCDECIMAL2 = new UniJDBCDECIMAL(this.mConnection);
/* 157 */       uniJDBCDECIMAL2.fromLong((Long)paramObject);
/* 158 */       UniJDBCDECIMAL uniJDBCDECIMAL1 = uniJDBCDECIMAL2;
/* 159 */     } else if (paramObject instanceof Double) {
/* 160 */       UniJDBCDOUBLE uniJDBCDOUBLE2 = new UniJDBCDOUBLE(this.mConnection);
/* 161 */       uniJDBCDOUBLE2.fromDouble((Double)paramObject);
/* 162 */       UniJDBCDOUBLE uniJDBCDOUBLE1 = uniJDBCDOUBLE2;
/* 163 */     } else if (paramObject instanceof Float) {
/* 164 */       UniJDBCFLOAT uniJDBCFLOAT2 = new UniJDBCFLOAT(this.mConnection);
/* 165 */       uniJDBCFLOAT2.fromFloat((Float)paramObject);
/* 166 */       UniJDBCFLOAT uniJDBCFLOAT1 = uniJDBCFLOAT2;
/* 167 */     } else if (paramObject instanceof Integer) {
/* 168 */       UniJDBCINTEGER uniJDBCINTEGER2 = new UniJDBCINTEGER(this.mConnection);
/* 169 */       uniJDBCINTEGER2.fromInt((Integer)paramObject);
/* 170 */       UniJDBCINTEGER uniJDBCINTEGER1 = uniJDBCINTEGER2;
/* 171 */     } else if (paramObject instanceof Short) {
/* 172 */       UniJDBCSMALLINT uniJDBCSMALLINT2 = new UniJDBCSMALLINT(this.mConnection);
/* 173 */       uniJDBCSMALLINT2.fromShort((Short)paramObject);
/* 174 */       UniJDBCSMALLINT uniJDBCSMALLINT1 = uniJDBCSMALLINT2;
/* 175 */     } else if (paramObject instanceof Byte) {
/* 176 */       UniJDBCSMALLINT uniJDBCSMALLINT2 = new UniJDBCSMALLINT(this.mConnection);
/* 177 */       uniJDBCSMALLINT2.fromByte((Byte)paramObject);
/* 178 */       UniJDBCSMALLINT uniJDBCSMALLINT1 = uniJDBCSMALLINT2;
/*     */     } else {
/* 180 */       UniJDBCVARCHAR uniJDBCVARCHAR1 = new UniJDBCVARCHAR(this.mConnection);
/* 181 */       uniJDBCVARCHAR1.fromString(paramObject.toString());
/* 182 */       uniJDBCVARCHAR = uniJDBCVARCHAR1;
/*     */     } 
/* 184 */     return uniJDBCVARCHAR;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCObject toJDBCObject(Object paramObject, int paramInt) throws SQLException {
/* 192 */     return toJDBCObject(paramObject, paramInt, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCObject toJDBCObject(Object paramObject, int paramInt1, int paramInt2) throws SQLException {
/* 200 */     String str = paramObject.toString();
/*     */     
/* 202 */     UniJDBCObject uniJDBCObject = createObject(paramInt1);
/*     */     
/* 204 */     if (paramInt2 >= 0) {
/* 205 */       uniJDBCObject.setScale(paramInt2);
/*     */     }
/* 207 */     uniJDBCObject.fromString(str);
/*     */     
/* 209 */     return uniJDBCObject;
/*     */   }
/*     */   
/*     */   public Object toJAVAObject(UniJDBCObject paramUniJDBCObject, int paramInt1, int paramInt2) throws SQLException {
/*     */     Double double_;
/*     */     Float float_;
/*     */     Integer integer;
/*     */     Date date;
/* 217 */     BigDecimal bigDecimal = null;
/*     */     
/* 219 */     switch (paramInt1) {
/*     */       case 2:
/*     */       case 3:
/* 222 */         if (paramInt2 == -1) {
/* 223 */           bigDecimal = paramUniJDBCObject.toDecimal();
/*     */         } else {
/* 225 */           bigDecimal = paramUniJDBCObject.toDecimal(paramInt2);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 256 */         return bigDecimal;case 6: case 8: if (!paramUniJDBCObject.isNull()) double_ = new Double(paramUniJDBCObject.toDouble());  return double_;case 7: if (!paramUniJDBCObject.isNull()) float_ = new Float(paramUniJDBCObject.toDouble());  return float_;case 4: case 5: if (!paramUniJDBCObject.isNull()) integer = new Integer(paramUniJDBCObject.toInt());  return integer;
/*     */       case 9:
/*     */         return paramUniJDBCObject.toDate();
/*     */       case 10:
/*     */         return paramUniJDBCObject.toTime();
/*     */     } 
/*     */     return paramUniJDBCObject.toString();
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniverseObjectBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */