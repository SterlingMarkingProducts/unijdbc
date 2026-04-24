/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.io.InputStream;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Time;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.Calendar;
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
/*     */ public abstract class UniJDBCObject
/*     */ {
/*     */   protected UniJDBCConnection mConnection;
/*     */   protected boolean mIsNull = true;
/*  28 */   protected UniJDBCTrace mTrace = null;
/*     */ 
/*     */   
/*     */   protected int mUniJDBCType;
/*     */   
/*     */   protected int mPrecision;
/*     */   
/*     */   protected int mScale;
/*     */   
/*     */   protected UniJDBCMsgFactory mMsgFactory;
/*     */ 
/*     */   
/*     */   public void initialize(UniJDBCConnection paramUniJDBCConnection, int paramInt) {
/*  41 */     this.mConnection = paramUniJDBCConnection;
/*  42 */     this.mIsNull = true;
/*  43 */     this.mUniJDBCType = paramInt;
/*  44 */     this.mPrecision = 0;
/*  45 */     this.mScale = 0;
/*     */     
/*  47 */     this.mMsgFactory = paramUniJDBCConnection.getMsgFactory();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void fromDatabase(byte[] paramArrayOfbyte);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract byte[] toDatabase();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrecision(int paramInt) {
/*  69 */     this.mPrecision = paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPrecision() {
/*  77 */     return this.mPrecision;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScale(int paramInt) {
/*  85 */     this.mScale = paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getScale() {
/*  93 */     return this.mScale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isNull() {
/* 102 */     return this.mIsNull;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void nullify() {
/* 110 */     this.mIsNull = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void unnullify() {
/* 118 */     this.mIsNull = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getUniJDBCType() {
/* 126 */     return this.mUniJDBCType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDataType() {
/* 133 */     return this.mUniJDBCType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 141 */     nullify();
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
/*     */   public void clearWarning() {}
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
/*     */   public BigDecimal cloneBigDecimal(BigDecimal paramBigDecimal) {
/* 168 */     return paramBigDecimal.movePointLeft(0);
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
/*     */   public String toString() {
/* 180 */     if (isNull()) {
/* 181 */       return this.mConnection.getNullDisplay();
/*     */     }
/* 183 */     return super.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public int toInt() throws SQLException {
/* 188 */     throw this.mMsgFactory.createException(951020, new Object[] { "int" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal() throws SQLException {
/* 194 */     throw this.mMsgFactory.createException(951020, new Object[] { "BigDecimal" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal toDecimal(int paramInt) throws SQLException {
/* 200 */     throw this.mMsgFactory.createException(951020, new Object[] { "BigDecimal" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte toByte() throws SQLException {
/* 206 */     throw this.mMsgFactory.createException(951020, new Object[] { "byte" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] toBytes() throws SQLException {
/* 212 */     throw this.mMsgFactory.createException(951020, new Object[] { "byte array" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean toBoolean() throws SQLException {
/* 218 */     throw this.mMsgFactory.createException(951020, new Object[] { "boolean" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Date toDate() throws SQLException {
/* 224 */     throw this.mMsgFactory.createException(951020, new Object[] { "Date object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Date toDate(Calendar paramCalendar) throws SQLException {
/* 230 */     throw this.mMsgFactory.createException(951020, new Object[] { "Date object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloat() throws SQLException {
/* 236 */     throw this.mMsgFactory.createException(951020, new Object[] { "float" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() throws SQLException {
/* 242 */     throw this.mMsgFactory.createException(951020, new Object[] { "long" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short toShort() throws SQLException {
/* 248 */     throw this.mMsgFactory.createException(951020, new Object[] { "short" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Time toTime() throws SQLException {
/* 254 */     throw this.mMsgFactory.createException(951020, new Object[] { "Time object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Time toTime(Calendar paramCalendar) throws SQLException {
/* 260 */     throw this.mMsgFactory.createException(951020, new Object[] { "Time object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double toDouble() throws SQLException {
/* 266 */     throw this.mMsgFactory.createException(951020, new Object[] { "double" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Timestamp toTimestamp() throws SQLException {
/* 272 */     throw this.mMsgFactory.createException(951020, new Object[] { "Timestamp object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Timestamp toTimestamp(Calendar paramCalendar) throws SQLException {
/* 278 */     throw this.mMsgFactory.createException(951020, new Object[] { "Timestamp object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object toObject() throws SQLException {
/* 284 */     throw this.mMsgFactory.createException(951020, new Object[] { "Object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream toUnicodeStream() throws SQLException {
/* 290 */     throw this.mMsgFactory.createException(951020, new Object[] { "Unicode stream" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream toAsciiStream() throws SQLException {
/* 296 */     throw this.mMsgFactory.createException(951020, new Object[] { "Ascii stream" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream toBinaryStream() throws SQLException {
/* 302 */     throw this.mMsgFactory.createException(951020, new Object[] { "Binary stream" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(int paramInt) throws SQLException {
/* 308 */     throw this.mMsgFactory.createException(951021, new Object[] { "int" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromInt(Integer paramInteger) throws SQLException {
/* 314 */     throw this.mMsgFactory.createException(951021, new Object[] { "Integer object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) throws SQLException {
/* 320 */     throw this.mMsgFactory.createException(951021, new Object[] { "String object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal) throws SQLException {
/* 326 */     throw this.mMsgFactory.createException(951021, new Object[] { "BigDecimal" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDecimal(BigDecimal paramBigDecimal, int paramInt) throws SQLException {
/* 332 */     throw this.mMsgFactory.createException(951021, new Object[] { "BigDecimal" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(byte paramByte) throws SQLException {
/* 338 */     throw this.mMsgFactory.createException(951021, new Object[] { "byte" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromByte(Byte paramByte) throws SQLException {
/* 344 */     throw this.mMsgFactory.createException(951021, new Object[] { "Byte object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBytes(byte[] paramArrayOfbyte) throws SQLException {
/* 350 */     throw this.mMsgFactory.createException(951021, new Object[] { "byte array" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(boolean paramBoolean) throws SQLException {
/* 356 */     throw this.mMsgFactory.createException(951021, new Object[] { "boolean" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBoolean(Boolean paramBoolean) throws SQLException {
/* 362 */     throw this.mMsgFactory.createException(951021, new Object[] { "Boolean object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDate(Date paramDate) throws SQLException {
/* 368 */     throw this.mMsgFactory.createException(951021, new Object[] { "Date object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDate(Date paramDate, Calendar paramCalendar) throws SQLException {
/* 374 */     throw this.mMsgFactory.createException(951021, new Object[] { "Date object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(float paramFloat) throws SQLException {
/* 380 */     throw this.mMsgFactory.createException(951021, new Object[] { "float" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromFloat(Float paramFloat) throws SQLException {
/* 386 */     throw this.mMsgFactory.createException(951021, new Object[] { "Float object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 392 */     throw this.mMsgFactory.createException(951021, new Object[] { "long" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 398 */     throw this.mMsgFactory.createException(951021, new Object[] { "Long object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(short paramShort) throws SQLException {
/* 404 */     throw this.mMsgFactory.createException(951021, new Object[] { "short" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromShort(Short paramShort) throws SQLException {
/* 410 */     throw this.mMsgFactory.createException(951021, new Object[] { "Short object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTime(Time paramTime) throws SQLException {
/* 416 */     throw this.mMsgFactory.createException(951021, new Object[] { "Time object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTime(Time paramTime, Calendar paramCalendar) throws SQLException {
/* 422 */     throw this.mMsgFactory.createException(951021, new Object[] { "Time object" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(double paramDouble) throws SQLException {
/* 429 */     throw this.mMsgFactory.createException(951021, new Object[] { "double" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDouble(Double paramDouble) throws SQLException {
/* 435 */     throw this.mMsgFactory.createException(951021, new Object[] { "Double object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTimestamp(Timestamp paramTimestamp) throws SQLException {
/* 441 */     throw this.mMsgFactory.createException(951021, new Object[] { "Timestamp object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTimestamp(Timestamp paramTimestamp, Calendar paramCalendar) throws SQLException {
/* 447 */     throw this.mMsgFactory.createException(951021, new Object[] { "Timestamp object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromObject(Object paramObject) throws SQLException {
/* 453 */     throw this.mMsgFactory.createException(951021, new Object[] { "Object" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromUnicodeStream(InputStream paramInputStream, int paramInt) throws SQLException {
/* 459 */     throw this.mMsgFactory.createException(951021, new Object[] { "Unicode stream" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromAsciiStream(InputStream paramInputStream, int paramInt) throws SQLException {
/* 465 */     throw this.mMsgFactory.createException(951021, new Object[] { "Ascii stream" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromBinaryStream(InputStream paramInputStream, int paramInt) throws SQLException {
/* 471 */     throw this.mMsgFactory.createException(951021, new Object[] { "Binary stream" });
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */