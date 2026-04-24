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
/*     */ public class UniJDBCINTEGER
/*     */   extends UniJDBCObject
/*     */ {
/*     */   private int mValue;
/*     */   
/*     */   public UniJDBCINTEGER(UniJDBCConnection paramUniJDBCConnection) {
/*  32 */     initialize(paramUniJDBCConnection, 4);
/*     */     
/*  34 */     this.mValue = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCINTEGER(UniJDBCConnection paramUniJDBCConnection, int paramInt) {
/*  42 */     initialize(paramUniJDBCConnection, 4);
/*     */     
/*  44 */     this.mValue = paramInt;
/*  45 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static String removeTrailZero(String paramString) {
/*  51 */     int i = paramString.lastIndexOf('.');
/*  52 */     if (i < 0) {
/*  53 */       return paramString;
/*     */     }
/*  55 */     int j = paramString.length() - 1;
/*  56 */     while (paramString.charAt(j) == '0') {
/*  57 */       j--;
/*     */     }
/*  59 */     if (paramString.charAt(j) == '.') {
/*  60 */       j--;
/*     */     }
/*     */     
/*  63 */     return paramString.substring(0, j + 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  68 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  69 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/*  70 */       if (str != null) {
/*     */         try {
/*  72 */           if (!this.mConnection.isUniverse()) {
/*  73 */             str = removeTrailZero(str);
/*     */           }
/*  75 */           this.mValue = Integer.parseInt(str);
/*  76 */           unnullify();
/*     */           return;
/*  78 */         } catch (NumberFormatException numberFormatException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  84 */     this.mValue = 0;
/*  85 */     nullify();
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  90 */     if (isNull()) {
/*  91 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*  93 */     return this.mConnection.encodeString((new Integer(this.mValue)).toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  98 */     if (isNull()) {
/*  99 */       return this.mConnection.getNullDisplay();
/*     */     }
/* 101 */     return (new Integer(this.mValue)).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int toInt() throws SQLException {
/* 107 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean toBoolean() throws SQLException {
/* 113 */     return (this.mValue != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloat() throws SQLException {
/* 119 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short toShort() throws SQLException {
/* 125 */     return (short)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() throws SQLException {
/* 131 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double toDouble() throws SQLException {
/* 137 */     return this.mValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal() {
/* 142 */     if (isNull()) {
/* 143 */       return null;
/*     */     }
/* 145 */     return new BigDecimal(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal(int paramInt) {
/* 151 */     if (isNull()) {
/* 152 */       return null;
/*     */     }
/* 154 */     BigDecimal bigDecimal = new BigDecimal(this.mValue);
/* 155 */     bigDecimal.setScale(paramInt, 4);
/* 156 */     return bigDecimal;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object toObject() {
/* 161 */     if (isNull()) {
/* 162 */       return null;
/*     */     }
/* 164 */     return new Integer(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(int paramInt) throws SQLException {
/* 170 */     this.mValue = paramInt;
/* 171 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(Integer paramInteger) throws SQLException {
/* 177 */     if (paramInteger == null) {
/* 178 */       this.mValue = 0;
/* 179 */       nullify();
/*     */     } else {
/* 181 */       this.mValue = paramInteger.intValue();
/* 182 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) throws SQLException {
/* 189 */     if (paramString == null) {
/* 190 */       this.mValue = 0;
/* 191 */       nullify();
/*     */     } else {
/*     */       try {
/* 194 */         this.mValue = Integer.parseInt(paramString);
/* 195 */       } catch (NumberFormatException numberFormatException) {
/*     */         
/* 197 */         throw this.mMsgFactory.createException(951024);
/*     */       } 
/* 199 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal) throws SQLException {
/* 206 */     if (paramBigDecimal == null) {
/* 207 */       this.mValue = 0;
/* 208 */       nullify();
/*     */     } else {
/* 210 */       this.mValue = paramBigDecimal.intValue();
/* 211 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal, int paramInt) throws SQLException {
/* 218 */     if (paramBigDecimal == null) {
/* 219 */       this.mValue = 0;
/* 220 */       nullify();
/*     */     } else {
/* 222 */       this.mValue = paramBigDecimal.intValue();
/* 223 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(byte paramByte) throws SQLException {
/* 230 */     this.mValue = paramByte;
/* 231 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(Byte paramByte) throws SQLException {
/* 237 */     if (paramByte == null) {
/* 238 */       this.mValue = 0;
/* 239 */       nullify();
/*     */     } else {
/* 241 */       this.mValue = paramByte.byteValue();
/* 242 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(boolean paramBoolean) throws SQLException {
/* 249 */     if (!paramBoolean) {
/* 250 */       this.mValue = 0;
/*     */     } else {
/* 252 */       this.mValue = 1;
/*     */     } 
/* 254 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(Boolean paramBoolean) throws SQLException {
/* 260 */     if (paramBoolean == null) {
/* 261 */       this.mValue = 0;
/* 262 */       nullify();
/*     */     } else {
/* 264 */       if (!paramBoolean.booleanValue()) {
/* 265 */         this.mValue = 0;
/*     */       } else {
/* 267 */         this.mValue = 1;
/*     */       } 
/* 269 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(float paramFloat) throws SQLException {
/* 277 */     this.mValue = (int)paramFloat;
/* 278 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(Float paramFloat) throws SQLException {
/* 284 */     if (paramFloat == null) {
/* 285 */       this.mValue = 0;
/* 286 */       nullify();
/*     */     } else {
/* 288 */       this.mValue = (int)paramFloat.floatValue();
/* 289 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 296 */     this.mValue = (int)paramLong;
/* 297 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 303 */     if (paramLong == null) {
/* 304 */       this.mValue = 0;
/* 305 */       nullify();
/*     */     } else {
/* 307 */       this.mValue = (int)paramLong.longValue();
/* 308 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(short paramShort) throws SQLException {
/* 315 */     this.mValue = paramShort;
/* 316 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Short paramShort) throws SQLException {
/* 322 */     if (paramShort == null) {
/* 323 */       this.mValue = 0;
/* 324 */       nullify();
/*     */     } else {
/* 326 */       this.mValue = paramShort.shortValue();
/* 327 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(double paramDouble) throws SQLException {
/* 334 */     this.mValue = (int)paramDouble;
/* 335 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Double paramDouble) throws SQLException {
/* 341 */     if (paramDouble == null) {
/* 342 */       this.mValue = 0;
/* 343 */       nullify();
/*     */     } else {
/* 345 */       this.mValue = (int)paramDouble.doubleValue();
/* 346 */       unnullify();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCINTEGER.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */