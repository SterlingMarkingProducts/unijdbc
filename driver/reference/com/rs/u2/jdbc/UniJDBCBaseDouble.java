/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.SQLException;
/*     */ import java.text.DecimalFormat;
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
/*     */ public class UniJDBCBaseDouble
/*     */   extends UniJDBCObject
/*     */ {
/*     */   private static final String DoubleFormat = "#.################";
/*  26 */   private static DecimalFormat _doubleFormat = new DecimalFormat("#.################");
/*     */ 
/*     */ 
/*     */   
/*     */   protected double mValue;
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCBaseDouble(UniJDBCConnection paramUniJDBCConnection, int paramInt) {
/*  35 */     initialize(paramUniJDBCConnection, paramInt);
/*     */     
/*  37 */     this.mValue = 0.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCBaseDouble(UniJDBCConnection paramUniJDBCConnection, int paramInt, double paramDouble) {
/*  45 */     initialize(paramUniJDBCConnection, paramInt);
/*     */     
/*  47 */     this.mValue = paramDouble;
/*  48 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  54 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  55 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/*  56 */       if (str != null) {
/*     */         try {
/*  58 */           this.mValue = Double.parseDouble(str);
/*  59 */           unnullify();
/*     */           return;
/*  61 */         } catch (NumberFormatException numberFormatException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  66 */     this.mValue = 0.0D;
/*  67 */     nullify();
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  72 */     if (isNull()) {
/*  73 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*  75 */     return this.mConnection.encodeString(_doubleFormat.format(this.mValue));
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  80 */     if (isNull()) {
/*  81 */       return this.mConnection.getNullDisplay();
/*     */     }
/*  83 */     return _doubleFormat.format(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int toInt() throws SQLException {
/*  89 */     return (int)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean toBoolean() throws SQLException {
/*  95 */     return (this.mValue != 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloat() throws SQLException {
/* 101 */     return (float)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short toShort() throws SQLException {
/* 107 */     return (short)(int)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() throws SQLException {
/* 113 */     return (long)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double toDouble() throws SQLException {
/* 119 */     return this.mValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal() {
/* 124 */     if (isNull()) {
/* 125 */       return null;
/*     */     }
/* 127 */     return new BigDecimal(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal(int paramInt) {
/* 133 */     if (isNull()) {
/* 134 */       return null;
/*     */     }
/* 136 */     BigDecimal bigDecimal = new BigDecimal(this.mValue);
/* 137 */     bigDecimal.setScale(paramInt, 4);
/* 138 */     return bigDecimal;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object toObject() {
/* 143 */     if (isNull()) {
/* 144 */       return null;
/*     */     }
/* 146 */     return new Double(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(int paramInt) throws SQLException {
/* 152 */     this.mValue = paramInt;
/* 153 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(Integer paramInteger) throws SQLException {
/* 159 */     if (paramInteger == null) {
/* 160 */       this.mValue = 0.0D;
/* 161 */       nullify();
/*     */     } else {
/* 163 */       this.mValue = paramInteger.intValue();
/* 164 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) throws SQLException {
/* 171 */     if (paramString == null) {
/* 172 */       this.mValue = 0.0D;
/* 173 */       nullify();
/*     */     } else {
/*     */       try {
/* 176 */         this.mValue = Double.parseDouble(paramString);
/* 177 */       } catch (NumberFormatException numberFormatException) {
/*     */         
/* 179 */         throw this.mMsgFactory.createException(951022);
/*     */       } 
/* 181 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal) throws SQLException {
/* 188 */     if (paramBigDecimal == null) {
/* 189 */       this.mValue = 0.0D;
/* 190 */       nullify();
/*     */     } else {
/* 192 */       this.mValue = paramBigDecimal.doubleValue();
/* 193 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal, int paramInt) throws SQLException {
/* 200 */     if (paramBigDecimal == null) {
/* 201 */       this.mValue = 0.0D;
/* 202 */       nullify();
/*     */     } else {
/* 204 */       this.mValue = paramBigDecimal.doubleValue();
/* 205 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(byte paramByte) throws SQLException {
/* 212 */     this.mValue = paramByte;
/* 213 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(Byte paramByte) throws SQLException {
/* 219 */     if (paramByte == null) {
/* 220 */       this.mValue = 0.0D;
/* 221 */       nullify();
/*     */     } else {
/* 223 */       this.mValue = paramByte.byteValue();
/* 224 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(boolean paramBoolean) throws SQLException {
/* 231 */     if (!paramBoolean) {
/* 232 */       this.mValue = 0.0D;
/*     */     } else {
/* 234 */       this.mValue = 1.0D;
/*     */     } 
/* 236 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(Boolean paramBoolean) throws SQLException {
/* 242 */     if (paramBoolean == null) {
/* 243 */       this.mValue = 0.0D;
/* 244 */       nullify();
/*     */     } else {
/* 246 */       if (!paramBoolean.booleanValue()) {
/* 247 */         this.mValue = 0.0D;
/*     */       } else {
/* 249 */         this.mValue = 1.0D;
/*     */       } 
/* 251 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(float paramFloat) throws SQLException {
/* 259 */     this.mValue = paramFloat;
/* 260 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(Float paramFloat) throws SQLException {
/* 266 */     if (paramFloat == null) {
/* 267 */       this.mValue = 0.0D;
/* 268 */       nullify();
/*     */     } else {
/* 270 */       this.mValue = paramFloat.floatValue();
/* 271 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 278 */     this.mValue = paramLong;
/* 279 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 285 */     if (paramLong == null) {
/* 286 */       this.mValue = 0.0D;
/* 287 */       nullify();
/*     */     } else {
/* 289 */       this.mValue = paramLong.longValue();
/* 290 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(short paramShort) throws SQLException {
/* 297 */     this.mValue = paramShort;
/* 298 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Short paramShort) throws SQLException {
/* 304 */     if (paramShort == null) {
/* 305 */       this.mValue = 0.0D;
/* 306 */       nullify();
/*     */     } else {
/* 308 */       this.mValue = paramShort.shortValue();
/* 309 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(double paramDouble) throws SQLException {
/* 316 */     this.mValue = paramDouble;
/* 317 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(Double paramDouble) throws SQLException {
/* 323 */     if (paramDouble == null) {
/* 324 */       this.mValue = 0.0D;
/* 325 */       nullify();
/*     */     } else {
/* 327 */       this.mValue = paramDouble.doubleValue();
/* 328 */       unnullify();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCBaseDouble.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */