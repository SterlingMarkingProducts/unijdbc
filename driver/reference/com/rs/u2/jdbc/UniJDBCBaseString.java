/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Time;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.Vector;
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
/*     */ public class UniJDBCBaseString
/*     */   extends UniJDBCObject
/*     */ {
/*     */   private static final String ENCODE_NAME = "UTF-16BE";
/*     */   private static final int BUFSIZE = 512;
/*  34 */   private static final String BooleanTrueText = (new Boolean(true)).toString();
/*  35 */   private static final String BooleanFalseText = (new Boolean(false)).toString();
/*     */ 
/*     */ 
/*     */   
/*     */   protected String mValue;
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCBaseString(UniJDBCConnection paramUniJDBCConnection, int paramInt) {
/*  44 */     initialize(paramUniJDBCConnection, paramInt);
/*  45 */     this.mValue = null;
/*  46 */     nullify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCBaseString(UniJDBCConnection paramUniJDBCConnection, int paramInt, String paramString) {
/*  54 */     initialize(paramUniJDBCConnection, paramInt);
/*     */     
/*  56 */     if (paramString == null) {
/*  57 */       this.mValue = null;
/*  58 */       nullify();
/*     */     } else {
/*  60 */       this.mValue = paramString;
/*  61 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  67 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  68 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/*  69 */       if (str != null) {
/*  70 */         unnullify();
/*  71 */         this.mValue = str;
/*     */         return;
/*     */       } 
/*     */     } 
/*  75 */     nullify();
/*  76 */     this.mValue = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  81 */     if (isNull()) {
/*  82 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*  84 */     return this.mConnection.encodeString(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  91 */     if (isNull()) {
/*  92 */       return this.mConnection.getNullDisplay();
/*     */     }
/*  94 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int toInt() throws SQLException {
/* 101 */     if (isNull()) {
/* 102 */       return 0;
/*     */     }
/*     */     try {
/* 105 */       return Integer.parseInt(this.mValue);
/*     */     }
/* 107 */     catch (NumberFormatException numberFormatException) {
/* 108 */       throw this.mMsgFactory.createException(951020, new Object[] { "int" });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] toBytes() throws SQLException {
/* 116 */     if (isNull()) {
/* 117 */       return null;
/*     */     }
/*     */     
/* 120 */     return this.mValue.getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean toBoolean() throws SQLException {
/* 127 */     if (isNull()) {
/* 128 */       return false;
/*     */     }
/*     */     
/* 131 */     if (this.mValue.equals(BooleanTrueText))
/* 132 */       return true; 
/* 133 */     if (this.mValue.equals(BooleanFalseText)) {
/* 134 */       return false;
/*     */     }
/* 136 */     throw this.mMsgFactory.createException(951020, new Object[] { "boolean" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date toDate() throws SQLException {
/* 143 */     if (isNull()) {
/* 144 */       return null;
/*     */     }
/* 146 */     return Date.valueOf(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloat() throws SQLException {
/* 154 */     if (isNull()) {
/* 155 */       return 0.0F;
/*     */     }
/*     */     try {
/* 158 */       return Float.parseFloat(this.mValue);
/*     */     }
/* 160 */     catch (NumberFormatException numberFormatException) {
/* 161 */       throw this.mMsgFactory.createException(951020, new Object[] { "float" });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short toShort() throws SQLException {
/* 169 */     if (isNull()) {
/* 170 */       return 0;
/*     */     }
/*     */     try {
/* 173 */       return Short.parseShort(this.mValue);
/*     */     }
/* 175 */     catch (NumberFormatException numberFormatException) {
/* 176 */       throw this.mMsgFactory.createException(951020, new Object[] { "short" });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() throws SQLException {
/* 184 */     if (isNull()) {
/* 185 */       return 0L;
/*     */     }
/*     */     try {
/* 188 */       return Long.parseLong(this.mValue);
/*     */     }
/* 190 */     catch (NumberFormatException numberFormatException) {
/* 191 */       throw this.mMsgFactory.createException(951020, new Object[] { "long" });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Time toTime() throws SQLException {
/* 199 */     if (isNull()) {
/* 200 */       return null;
/*     */     }
/* 202 */     return Time.valueOf(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object toObject() {
/* 209 */     if (isNull()) {
/* 210 */       return null;
/*     */     }
/*     */     
/* 213 */     return toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal() throws SQLException {
/* 219 */     if (isNull()) {
/* 220 */       return null;
/*     */     }
/*     */     try {
/* 223 */       return new BigDecimal(this.mValue);
/*     */     }
/* 225 */     catch (NumberFormatException numberFormatException) {
/*     */       
/* 227 */       throw this.mMsgFactory.createException(951023);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal(int paramInt) throws SQLException {
/* 234 */     if (isNull()) {
/* 235 */       return null;
/*     */     }
/*     */     try {
/* 238 */       BigDecimal bigDecimal = new BigDecimal(this.mValue);
/* 239 */       bigDecimal.setScale(paramInt, 4);
/* 240 */       return bigDecimal;
/* 241 */     } catch (NumberFormatException numberFormatException) {
/*     */       
/* 243 */       throw this.mMsgFactory.createException(951023);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double toDouble() throws SQLException {
/* 250 */     if (isNull()) {
/* 251 */       return 0.0D;
/*     */     }
/*     */     try {
/* 254 */       return Double.parseDouble(this.mValue);
/*     */     }
/* 256 */     catch (NumberFormatException numberFormatException) {
/* 257 */       throw this.mMsgFactory.createException(951020, new Object[] { "double" });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Timestamp toTimestamp() throws SQLException {
/* 265 */     if (isNull()) {
/* 266 */       return null;
/*     */     }
/* 268 */     return Timestamp.valueOf(this.mValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream toBinaryStream() throws SQLException {
/* 276 */     if (isNull()) {
/* 277 */       return null;
/*     */     }
/* 279 */     return stringToInputStream(this.mValue, (String)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream toAsciiStream() throws SQLException {
/* 285 */     if (isNull()) {
/* 286 */       return null;
/*     */     }
/* 288 */     return stringToInputStream(toString(), (String)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream toUnicodeStream() throws SQLException {
/* 294 */     if (isNull()) {
/* 295 */       return null;
/*     */     }
/* 297 */     return stringToInputStream(toString(), "UTF-16BE");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(int paramInt) throws SQLException {
/* 303 */     this.mValue = (new Integer(paramInt)).toString();
/* 304 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(Integer paramInteger) throws SQLException {
/* 310 */     if (paramInteger == null) {
/* 311 */       this.mValue = null;
/* 312 */       nullify();
/*     */     } else {
/* 314 */       this.mValue = paramInteger.toString();
/* 315 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) throws SQLException {
/* 322 */     if (paramString == null) {
/* 323 */       this.mValue = null;
/* 324 */       nullify();
/*     */     } else {
/* 326 */       this.mValue = paramString;
/* 327 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal) throws SQLException {
/* 334 */     if (paramBigDecimal == null) {
/* 335 */       this.mValue = null;
/* 336 */       nullify();
/*     */     } else {
/* 338 */       this.mValue = paramBigDecimal.toString();
/* 339 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal, int paramInt) throws SQLException {
/* 346 */     if (paramBigDecimal == null) {
/* 347 */       this.mValue = null;
/* 348 */       nullify();
/*     */     } else {
/* 350 */       this.mValue = paramBigDecimal.toString();
/* 351 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(byte paramByte) throws SQLException {
/* 358 */     this.mValue = (new Byte(paramByte)).toString();
/* 359 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(Byte paramByte) throws SQLException {
/* 365 */     if (paramByte == null) {
/* 366 */       this.mValue = null;
/* 367 */       nullify();
/*     */     } else {
/* 369 */       this.mValue = paramByte.toString();
/* 370 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(boolean paramBoolean) throws SQLException {
/* 377 */     this.mValue = (new Boolean(paramBoolean)).toString();
/* 378 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(Boolean paramBoolean) throws SQLException {
/* 384 */     if (paramBoolean == null) {
/* 385 */       this.mValue = null;
/* 386 */       nullify();
/*     */     } else {
/* 388 */       this.mValue = paramBoolean.toString();
/* 389 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDate(Date paramDate) throws SQLException {
/* 396 */     if (paramDate == null) {
/* 397 */       this.mValue = null;
/* 398 */       nullify();
/*     */     } else {
/* 400 */       this.mValue = paramDate.toString();
/* 401 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(float paramFloat) throws SQLException {
/* 408 */     this.mValue = (new Float(paramFloat)).toString();
/* 409 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(Float paramFloat) throws SQLException {
/* 415 */     if (paramFloat == null) {
/* 416 */       this.mValue = null;
/* 417 */       nullify();
/*     */     } else {
/* 419 */       this.mValue = paramFloat.toString();
/* 420 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 427 */     this.mValue = (new Long(paramLong)).toString();
/* 428 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 434 */     if (paramLong == null) {
/* 435 */       this.mValue = null;
/* 436 */       nullify();
/*     */     } else {
/* 438 */       this.mValue = paramLong.toString();
/* 439 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(short paramShort) throws SQLException {
/* 446 */     this.mValue = (new Short(paramShort)).toString();
/* 447 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Short paramShort) throws SQLException {
/* 453 */     if (paramShort == null) {
/* 454 */       this.mValue = null;
/* 455 */       nullify();
/*     */     } else {
/* 457 */       this.mValue = paramShort.toString();
/* 458 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTime(Time paramTime) throws SQLException {
/* 465 */     if (paramTime == null) {
/* 466 */       this.mValue = null;
/* 467 */       nullify();
/*     */     } else {
/* 469 */       this.mValue = paramTime.toString();
/* 470 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(double paramDouble) throws SQLException {
/* 477 */     this.mValue = (new Double(paramDouble)).toString();
/* 478 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(Double paramDouble) throws SQLException {
/* 484 */     if (paramDouble == null) {
/* 485 */       this.mValue = null;
/* 486 */       nullify();
/*     */     } else {
/* 488 */       this.mValue = paramDouble.toString();
/* 489 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTimestamp(Timestamp paramTimestamp) throws SQLException {
/* 496 */     if (paramTimestamp == null) {
/* 497 */       this.mValue = null;
/* 498 */       nullify();
/*     */     } else {
/* 500 */       this.mValue = paramTimestamp.toString();
/* 501 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromAsciiStream(InputStream paramInputStream, int paramInt) throws SQLException {
/* 508 */     if (paramInputStream == null) {
/* 509 */       this.mValue = null;
/* 510 */       nullify();
/*     */     } else {
/* 512 */       this.mValue = inputStreamToString(paramInputStream, paramInt, (String)null);
/* 513 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBinaryStream(InputStream paramInputStream, int paramInt) throws SQLException {
/* 520 */     if (paramInputStream == null) {
/* 521 */       this.mValue = null;
/* 522 */       nullify();
/*     */     } else {
/* 524 */       this.mValue = inputStreamToString(paramInputStream, paramInt, (String)null);
/* 525 */       unnullify();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromUnicodeStream(InputStream paramInputStream, int paramInt) throws SQLException {
/* 532 */     if (paramInputStream == null) {
/* 533 */       this.mValue = null;
/* 534 */       nullify();
/*     */     } else {
/* 536 */       this.mValue = inputStreamToString(paramInputStream, paramInt, "UTF-16BE");
/* 537 */       unnullify();
/*     */     } 
/*     */   }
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
/*     */   private InputStream stringToInputStream(String paramString1, String paramString2) throws SQLException {
/*     */     byte[] arrayOfByte;
/* 556 */     if (paramString2 == null) {
/* 557 */       arrayOfByte = paramString1.getBytes();
/*     */     } else {
/*     */       try {
/* 560 */         arrayOfByte = paramString1.getBytes(paramString2);
/* 561 */       } catch (UnsupportedEncodingException unsupportedEncodingException) {
/*     */         
/* 563 */         throw this.mMsgFactory.createException(951010, new Object[] { paramString2 });
/*     */       } 
/*     */     } 
/* 566 */     return new ByteArrayInputStream(arrayOfByte);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String inputStreamToString(InputStream paramInputStream, int paramInt, String paramString) throws SQLException {
/*     */     try {
/*     */       byte[] arrayOfByte2;
/* 580 */       Vector<byte[]> vector = null;
/*     */       
/* 582 */       byte[] arrayOfByte1 = new byte[512];
/* 583 */       int i = 0;
/*     */       
/* 585 */       int j = 0;
/*     */       
/* 587 */       while (j < paramInt) {
/*     */         
/* 589 */         int k = paramInt - j;
/*     */         
/* 591 */         int m = (k > 512 - i) ? (512 - i) : k;
/*     */         
/* 593 */         int n = paramInputStream.read(arrayOfByte1, i, m);
/*     */         
/* 595 */         if (n == -1) {
/*     */           break;
/*     */         }
/*     */         
/* 599 */         if (n > 0) {
/* 600 */           i += n;
/* 601 */           if (i >= 512) {
/* 602 */             if (vector == null) {
/* 603 */               vector = new Vector();
/*     */             }
/* 605 */             vector.addElement(arrayOfByte1);
/*     */             
/* 607 */             arrayOfByte1 = new byte[512];
/* 608 */             i = 0;
/*     */           } 
/* 610 */           j += n;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 615 */       if (vector == null) {
/* 616 */         arrayOfByte2 = arrayOfByte1;
/*     */       } else {
/* 618 */         arrayOfByte2 = new byte[j];
/* 619 */         byte b1 = 0; byte b2;
/* 620 */         for (b2 = 0; b2 < vector.size(); b2++) {
/* 621 */           byte[] arrayOfByte = vector.elementAt(b2);
/* 622 */           for (byte b = 0; b < 'Ȁ'; b++) {
/* 623 */             arrayOfByte2[b1++] = arrayOfByte[b];
/*     */           }
/*     */         } 
/*     */         
/* 627 */         for (b2 = 0; b2 < i; b2++) {
/* 628 */           arrayOfByte2[b1++] = arrayOfByte1[b2];
/*     */         }
/*     */       } 
/*     */       
/* 632 */       if (paramString == null) {
/* 633 */         return new String(arrayOfByte2, 0, j);
/*     */       }
/* 635 */       return new String(arrayOfByte2, 0, j, paramString);
/*     */     }
/* 637 */     catch (IOException iOException) {
/*     */       
/* 639 */       throw this.mMsgFactory.createException(951074);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCBaseString.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */