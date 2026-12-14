/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.math.BigDecimal;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCBaseDecimal
/*     */   extends UniJDBCObject
/*     */ {
/*     */   protected BigDecimal mValue;
/*     */   
/*     */   public UniJDBCBaseDecimal(UniJDBCConnection paramUniJDBCConnection, int paramInt) {
/*  33 */     initialize(paramUniJDBCConnection, paramInt);
/*     */     
/*  35 */     this.mValue = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCBaseDecimal(UniJDBCConnection paramUniJDBCConnection, int paramInt, BigDecimal paramBigDecimal) {
/*  43 */     initialize(paramUniJDBCConnection, paramInt);
/*     */     
/*  45 */     if (paramBigDecimal != null) {
/*  46 */       this.mValue = cloneBigDecimal(paramBigDecimal);
/*  47 */       unnullify();
/*     */     } else {
/*  49 */       this.mValue = null;
/*  50 */       nullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  60 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  61 */       String str1 = this.mConnection.decodeBytes(paramArrayOfbyte);
/*     */       // Ported from 5.4.3.1000: U2 "DeciConfig" locale decimal separator — if the
/*     */       // server is configured with a non-"." decimal (e.g. European "," locale), the
/*     */       // raw value would fail BigDecimal parsing. Normalize to "." first.
/*     */       String str2 = this.mConnection.getDeciConfig();
/*     */       if (str1 != null && str2 != null && !str2.isEmpty()) {
/*     */         str1 = str1.replace(str2, ".");
/*     */       }
/*  62 */       if (str1 != null) {
/*     */         try {
/*  64 */           this.mValue = new BigDecimal(str1);
/*  65 */           unnullify();
/*     */           return;
/*  67 */         } catch (NumberFormatException numberFormatException) {}
/*     */       }
/*     */     }
/*     */
/*  72 */     this.mValue = null;
/*  73 */     nullify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  81 */     if (isNull()) {
/*  82 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*  84 */     return this.mConnection.encodeString(this.mValue.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  90 */     if (isNull()) {
/*  91 */       return this.mConnection.getNullDisplay();
/*     */     }
/*  93 */     return this.mValue.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int toInt() throws SQLException {
/* 100 */     if (isNull()) {
/* 101 */       return 0;
/*     */     }
/* 103 */     return this.mValue.intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean toBoolean() throws SQLException {
/* 109 */     if (isNull()) {
/* 110 */       return false;
/*     */     }
/* 112 */     return (this.mValue.intValue() != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloat() throws SQLException {
/* 118 */     if (isNull()) {
/* 119 */       return 0.0F;
/*     */     }
/* 121 */     return this.mValue.floatValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short toShort() throws SQLException {
/* 127 */     if (isNull()) {
/* 128 */       return 0;
/*     */     }
/* 130 */     return (short)this.mValue.intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() throws SQLException {
/* 136 */     if (isNull()) {
/* 137 */       return 0L;
/*     */     }
/* 139 */     return this.mValue.longValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double toDouble() throws SQLException {
/* 145 */     if (isNull()) {
/* 146 */       return 0.0D;
/*     */     }
/* 148 */     return this.mValue.doubleValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal() {
/* 153 */     if (isNull()) {
/* 154 */       return null;
/*     */     }
/*     */     
/* 157 */     return cloneBigDecimal(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal(int paramInt) {
/* 163 */     if (isNull()) {
/* 164 */       return null;
/*     */     }
/*     */     
/* 167 */     BigDecimal bigDecimal = cloneBigDecimal(this.mValue);
/* 168 */     bigDecimal.setScale(paramInt, 4);
/* 169 */     return bigDecimal;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object toObject() {
/* 174 */     if (isNull()) {
/* 175 */       return null;
/*     */     }
/*     */     
/* 178 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(int paramInt) throws SQLException {
/* 184 */     this.mValue = new BigDecimal(paramInt);
/* 185 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(Integer paramInteger) throws SQLException {
/* 191 */     if (paramInteger == null) {
/* 192 */       this.mValue = null;
/* 193 */       nullify();
/*     */     } else {
/* 195 */       this.mValue = new BigDecimal(paramInteger.intValue());
/* 196 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) throws SQLException {
/* 203 */     if (paramString == null) {
/* 204 */       this.mValue = null;
/* 205 */       nullify();
/*     */     } else {
/*     */       try {
/* 208 */         this.mValue = new BigDecimal(paramString);
/* 209 */       } catch (NumberFormatException numberFormatException) {
/*     */         
/* 211 */         throw this.mMsgFactory.createException(951022);
/*     */       } 
/* 213 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal) throws SQLException {
/* 220 */     if (paramBigDecimal == null) {
/* 221 */       this.mValue = null;
/* 222 */       nullify();
/*     */     } else {
/* 224 */       this.mValue = cloneBigDecimal(paramBigDecimal);
/* 225 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal, int paramInt) throws SQLException {
/* 232 */     if (paramBigDecimal == null) {
/* 233 */       this.mValue = null;
/* 234 */       nullify();
/*     */     } else {
/* 236 */       this.mValue = cloneBigDecimal(paramBigDecimal);
/* 237 */       this.mValue.setScale(paramInt, 4);
/* 238 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(byte paramByte) throws SQLException {
/* 245 */     this.mValue = new BigDecimal(paramByte);
/* 246 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(Byte paramByte) throws SQLException {
/* 252 */     if (paramByte == null) {
/* 253 */       this.mValue = null;
/* 254 */       nullify();
/*     */     } else {
/* 256 */       this.mValue = new BigDecimal(paramByte.byteValue());
/* 257 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(boolean paramBoolean) throws SQLException {
/* 264 */     if (!paramBoolean) {
/* 265 */       this.mValue = new BigDecimal(0.0D);
/*     */     } else {
/* 267 */       this.mValue = new BigDecimal(1.0D);
/*     */     } 
/* 269 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(Boolean paramBoolean) throws SQLException {
/* 275 */     if (paramBoolean == null) {
/* 276 */       this.mValue = null;
/* 277 */       nullify();
/*     */     } else {
/* 279 */       if (!paramBoolean.booleanValue()) {
/* 280 */         this.mValue = new BigDecimal(0.0D);
/*     */       } else {
/* 282 */         this.mValue = new BigDecimal(1.0D);
/*     */       } 
/* 284 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(float paramFloat) throws SQLException {
/* 292 */     this.mValue = new BigDecimal(paramFloat);
/* 293 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(Float paramFloat) throws SQLException {
/* 299 */     if (paramFloat == null) {
/* 300 */       this.mValue = null;
/* 301 */       nullify();
/*     */     } else {
/* 303 */       this.mValue = new BigDecimal(paramFloat.floatValue());
/* 304 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 311 */     this.mValue = new BigDecimal(paramLong);
/* 312 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 318 */     if (paramLong == null) {
/* 319 */       this.mValue = null;
/* 320 */       nullify();
/*     */     } else {
/* 322 */       this.mValue = new BigDecimal(paramLong.longValue());
/* 323 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(short paramShort) throws SQLException {
/* 330 */     this.mValue = new BigDecimal(paramShort);
/* 331 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Short paramShort) throws SQLException {
/* 337 */     if (paramShort == null) {
/* 338 */       this.mValue = null;
/* 339 */       nullify();
/*     */     } else {
/* 341 */       this.mValue = new BigDecimal(paramShort.shortValue());
/* 342 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(double paramDouble) throws SQLException {
/* 349 */     this.mValue = new BigDecimal(paramDouble);
/* 350 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(Double paramDouble) throws SQLException {
/* 356 */     if (paramDouble == null) {
/* 357 */       this.mValue = null;
/* 358 */       nullify();
/*     */     } else {
/* 360 */       this.mValue = new BigDecimal(paramDouble.doubleValue());
/* 361 */       unnullify();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCBaseDecimal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */