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
/*     */ public class UniJDBCSMALLINT
/*     */   extends UniJDBCObject
/*     */ {
/*     */   private short mValue;
/*     */   
/*     */   public UniJDBCSMALLINT(UniJDBCConnection paramUniJDBCConnection) {
/*  19 */     initialize(paramUniJDBCConnection, 5);
/*     */     
/*  21 */     this.mValue = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCSMALLINT(UniJDBCConnection paramUniJDBCConnection, short paramShort) {
/*  29 */     initialize(paramUniJDBCConnection, 5);
/*     */     
/*  31 */     this.mValue = paramShort;
/*  32 */     unnullify();
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  37 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  38 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/*  39 */       if (str != null) {
/*     */         try {
/*  41 */           this.mValue = Short.parseShort(str);
/*  42 */           unnullify();
/*     */           return;
/*  44 */         } catch (NumberFormatException numberFormatException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  49 */     this.mValue = 0;
/*  50 */     nullify();
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  55 */     if (isNull()) {
/*  56 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*  58 */     return this.mConnection.encodeString((new Short(this.mValue)).toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  63 */     if (isNull()) {
/*  64 */       return this.mConnection.getNullDisplay();
/*     */     }
/*  66 */     return (new Short(this.mValue)).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int toInt() throws SQLException {
/*  72 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean toBoolean() throws SQLException {
/*  78 */     return (this.mValue != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloat() throws SQLException {
/*  84 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short toShort() throws SQLException {
/*  90 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() throws SQLException {
/*  96 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double toDouble() throws SQLException {
/* 102 */     return this.mValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal() {
/* 107 */     if (isNull()) {
/* 108 */       return null;
/*     */     }
/* 110 */     return new BigDecimal(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal(int paramInt) {
/* 116 */     if (isNull()) {
/* 117 */       return null;
/*     */     }
/* 119 */     BigDecimal bigDecimal = new BigDecimal(this.mValue);
/* 120 */     bigDecimal.setScale(paramInt, 4);
/* 121 */     return bigDecimal;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object toObject() {
/* 126 */     if (isNull()) {
/* 127 */       return null;
/*     */     }
/* 129 */     return new Integer(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(int paramInt) throws SQLException {
/* 135 */     this.mValue = (short)paramInt;
/* 136 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(Integer paramInteger) throws SQLException {
/* 142 */     if (paramInteger == null) {
/* 143 */       this.mValue = 0;
/* 144 */       nullify();
/*     */     } else {
/* 146 */       this.mValue = (short)paramInteger.intValue();
/* 147 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) throws SQLException {
/* 154 */     if (paramString == null) {
/* 155 */       this.mValue = 0;
/* 156 */       nullify();
/*     */     } else {
/*     */       try {
/* 159 */         this.mValue = Short.parseShort(paramString);
/* 160 */       } catch (NumberFormatException numberFormatException) {
/*     */         
/* 162 */         throw this.mMsgFactory.createException(951025);
/*     */       } 
/* 164 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal) throws SQLException {
/* 171 */     if (paramBigDecimal == null) {
/* 172 */       this.mValue = 0;
/* 173 */       nullify();
/*     */     } else {
/* 175 */       this.mValue = paramBigDecimal.shortValue();
/* 176 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal, int paramInt) throws SQLException {
/* 183 */     if (paramBigDecimal == null) {
/* 184 */       this.mValue = 0;
/* 185 */       nullify();
/*     */     } else {
/* 187 */       this.mValue = paramBigDecimal.shortValue();
/* 188 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(byte paramByte) throws SQLException {
/* 195 */     this.mValue = (short)paramByte;
/* 196 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(Byte paramByte) throws SQLException {
/* 202 */     if (paramByte == null) {
/* 203 */       this.mValue = 0;
/* 204 */       nullify();
/*     */     } else {
/* 206 */       this.mValue = (short)paramByte.byteValue();
/* 207 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(boolean paramBoolean) throws SQLException {
/* 214 */     if (paramBoolean) {
/* 215 */       this.mValue = 0;
/*     */     } else {
/* 217 */       this.mValue = 1;
/*     */     } 
/* 219 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(Boolean paramBoolean) throws SQLException {
/* 225 */     if (paramBoolean == null) {
/* 226 */       this.mValue = 0;
/* 227 */       nullify();
/*     */     } else {
/* 229 */       if (paramBoolean.booleanValue()) {
/* 230 */         this.mValue = 0;
/*     */       } else {
/* 232 */         this.mValue = 1;
/*     */       } 
/* 234 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(float paramFloat) throws SQLException {
/* 242 */     this.mValue = (short)(int)paramFloat;
/* 243 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(Float paramFloat) throws SQLException {
/* 249 */     if (paramFloat == null) {
/* 250 */       this.mValue = 0;
/* 251 */       nullify();
/*     */     } else {
/* 253 */       this.mValue = (short)(int)paramFloat.floatValue();
/* 254 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 261 */     this.mValue = (short)(int)paramLong;
/* 262 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 268 */     if (paramLong == null) {
/* 269 */       this.mValue = 0;
/* 270 */       nullify();
/*     */     } else {
/* 272 */       this.mValue = (short)(int)paramLong.longValue();
/* 273 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(short paramShort) throws SQLException {
/* 280 */     this.mValue = paramShort;
/* 281 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Short paramShort) throws SQLException {
/* 287 */     if (paramShort == null) {
/* 288 */       this.mValue = 0;
/* 289 */       nullify();
/*     */     } else {
/* 291 */       this.mValue = paramShort.shortValue();
/* 292 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(double paramDouble) throws SQLException {
/* 299 */     this.mValue = (short)(int)paramDouble;
/* 300 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Double paramDouble) throws SQLException {
/* 306 */     if (paramDouble == null) {
/* 307 */       this.mValue = 0;
/* 308 */       nullify();
/*     */     } else {
/* 310 */       this.mValue = (short)(int)paramDouble.doubleValue();
/* 311 */       unnullify();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCSMALLINT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */