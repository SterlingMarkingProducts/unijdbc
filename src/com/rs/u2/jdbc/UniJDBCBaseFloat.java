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
/*     */ public class UniJDBCBaseFloat
/*     */   extends UniJDBCObject
/*     */ {
/*     */   protected float mValue;
/*     */   
/*     */   public UniJDBCBaseFloat(UniJDBCConnection paramUniJDBCConnection, int paramInt) {
/*  31 */     initialize(paramUniJDBCConnection, paramInt);
/*     */     
/*  33 */     this.mValue = 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCBaseFloat(UniJDBCConnection paramUniJDBCConnection, int paramInt, float paramFloat) {
/*  41 */     initialize(paramUniJDBCConnection, paramInt);
/*     */     
/*  43 */     this.mValue = paramFloat;
/*  44 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  50 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  51 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/*  52 */       if (str != null) {
/*     */         try {
/*  54 */           this.mValue = Float.parseFloat(str);
/*  55 */           unnullify();
/*     */           return;
/*  57 */         } catch (NumberFormatException numberFormatException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  62 */     this.mValue = 0.0F;
/*  63 */     nullify();
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  68 */     if (isNull()) {
/*  69 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*  71 */     return this.mConnection.encodeString((new Float(this.mValue)).toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  76 */     if (isNull()) {
/*  77 */       return this.mConnection.getNullDisplay();
/*     */     }
/*  79 */     return (new Float(this.mValue)).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int toInt() throws SQLException {
/*  85 */     return (int)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean toBoolean() throws SQLException {
/*  91 */     return (this.mValue != 0.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloat() throws SQLException {
/*  97 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short toShort() throws SQLException {
/* 103 */     return (short)(int)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() throws SQLException {
/* 109 */     return (long)this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double toDouble() throws SQLException {
/* 115 */     return this.mValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal() {
/* 120 */     if (isNull()) {
/* 121 */       return null;
/*     */     }
/*     */     
/* 124 */     return new BigDecimal(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal(int paramInt) {
/* 130 */     if (isNull()) {
/* 131 */       return null;
/*     */     }
/* 133 */     BigDecimal bigDecimal = new BigDecimal(this.mValue);
/* 134 */     bigDecimal.setScale(paramInt, 4);
/* 135 */     return bigDecimal;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object toObject() {
/* 140 */     if (isNull()) {
/* 141 */       return null;
/*     */     }
/* 143 */     return new Double(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(int paramInt) throws SQLException {
/* 149 */     this.mValue = paramInt;
/* 150 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(Integer paramInteger) throws SQLException {
/* 156 */     if (paramInteger == null) {
/* 157 */       this.mValue = 0.0F;
/* 158 */       nullify();
/*     */     } else {
/* 160 */       this.mValue = paramInteger.intValue();
/* 161 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) throws SQLException {
/* 168 */     if (paramString == null) {
/* 169 */       this.mValue = 0.0F;
/* 170 */       nullify();
/*     */     } else {
/*     */       try {
/* 173 */         this.mValue = Float.parseFloat(paramString);
/* 174 */       } catch (NumberFormatException numberFormatException) {
/*     */         
/* 176 */         throw this.mMsgFactory.createException(951022);
/*     */       } 
/* 178 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal) throws SQLException {
/* 185 */     if (paramBigDecimal == null) {
/* 186 */       this.mValue = 0.0F;
/* 187 */       nullify();
/*     */     } else {
/* 189 */       this.mValue = paramBigDecimal.floatValue();
/* 190 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal, int paramInt) throws SQLException {
/* 197 */     if (paramBigDecimal == null) {
/* 198 */       this.mValue = 0.0F;
/* 199 */       nullify();
/*     */     } else {
/* 201 */       this.mValue = paramBigDecimal.floatValue();
/* 202 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(byte paramByte) throws SQLException {
/* 209 */     this.mValue = paramByte;
/* 210 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(Byte paramByte) throws SQLException {
/* 216 */     if (paramByte == null) {
/* 217 */       this.mValue = 0.0F;
/* 218 */       nullify();
/*     */     } else {
/* 220 */       this.mValue = paramByte.byteValue();
/* 221 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(boolean paramBoolean) throws SQLException {
/* 228 */     if (!paramBoolean) {
/* 229 */       this.mValue = 0.0F;
/*     */     } else {
/* 231 */       this.mValue = 1.0F;
/*     */     } 
/* 233 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(Boolean paramBoolean) throws SQLException {
/* 239 */     if (paramBoolean == null) {
/* 240 */       this.mValue = 0.0F;
/* 241 */       nullify();
/*     */     } else {
/* 243 */       if (!paramBoolean.booleanValue()) {
/* 244 */         this.mValue = 0.0F;
/*     */       } else {
/* 246 */         this.mValue = 1.0F;
/*     */       } 
/* 248 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(float paramFloat) throws SQLException {
/* 256 */     this.mValue = paramFloat;
/* 257 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(Float paramFloat) throws SQLException {
/* 263 */     if (paramFloat == null) {
/* 264 */       this.mValue = 0.0F;
/* 265 */       nullify();
/*     */     } else {
/* 267 */       this.mValue = paramFloat.floatValue();
/* 268 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 275 */     this.mValue = (float)paramLong;
/* 276 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 282 */     if (paramLong == null) {
/* 283 */       this.mValue = 0.0F;
/* 284 */       nullify();
/*     */     } else {
/* 286 */       this.mValue = (float)paramLong.longValue();
/* 287 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(short paramShort) throws SQLException {
/* 294 */     this.mValue = paramShort;
/* 295 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Short paramShort) throws SQLException {
/* 301 */     if (paramShort == null) {
/* 302 */       this.mValue = 0.0F;
/* 303 */       nullify();
/*     */     } else {
/* 305 */       this.mValue = paramShort.shortValue();
/* 306 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(double paramDouble) throws SQLException {
/* 313 */     this.mValue = (float)paramDouble;
/* 314 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(Double paramDouble) throws SQLException {
/* 320 */     if (paramDouble == null) {
/* 321 */       this.mValue = 0.0F;
/* 322 */       nullify();
/*     */     } else {
/* 324 */       this.mValue = (float)paramDouble.doubleValue();
/* 325 */       unnullify();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCBaseFloat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */