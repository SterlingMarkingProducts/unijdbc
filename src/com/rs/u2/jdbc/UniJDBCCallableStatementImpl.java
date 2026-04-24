/*     */ package com.rs.u2.jdbc;
/*     */ import java.io.InputStream;
/*     */ import java.io.Reader;
/*     */ import java.math.BigDecimal;
/*     */ import java.net.URL;
/*     */ import java.sql.Blob;
/*     */ import java.sql.Clob;
/*     */ import java.sql.Date;
/*     */ import java.sql.RowId;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.SQLXML;
/*     */ import java.sql.Time;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.Calendar;
/*     */ 
/*     */ public class UniJDBCCallableStatementImpl extends UniJDBCPreparedStatementImpl implements UniJDBCCallableStatement {
/*  17 */   private UniJDBCObject mLastValue = null;
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCCallableStatementImpl(UniJDBCConnection paramUniJDBCConnection, String paramString) throws SQLException {
/*  22 */     super(paramUniJDBCConnection, paramString);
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
/*     */   
/*     */   public void UniRegisterOutParameter(int paramInt1, int paramInt2) throws SQLException {}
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
/*     */   public void UniRegisterOutParameter(int paramInt1, int paramInt2, String paramString) throws SQLException {}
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
/*     */   public void UniRegisterOutParameter(int paramInt1, int paramInt2, int paramInt3) throws SQLException {}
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
/*     */   public boolean hasOutParameter() {
/*  86 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getOutParameters() {
/*  94 */     return null;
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
/*     */   public void UniSetNull(int paramInt1, int paramInt2) throws SQLException {}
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
/*     */   public void UniSetNull(int paramInt1, int paramInt2, String paramString) throws SQLException {}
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
/*     */   private UniJDBCObject getParamValue(int paramInt) throws SQLException {
/* 130 */     this.mLastValue = null;
/* 131 */     UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt);
/*     */     
/* 133 */     if (!uniJDBCParaMarker.isOutput()) {
/* 134 */       throw this.mMsgFactory.createException(951003);
/*     */     }
/*     */     
/* 137 */     UniJDBCObject uniJDBCObject = uniJDBCParaMarker.getValue();
/*     */     
/* 139 */     if (uniJDBCObject == null) {
/* 140 */       throw this.mMsgFactory.createException(950004);
/*     */     }
/*     */     
/* 143 */     this.mLastValue = uniJDBCObject;
/* 144 */     return uniJDBCObject;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerOutParameter(int paramInt1, int paramInt2) throws SQLException {
/* 155 */     registerOutParameter(paramInt1, paramInt2, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerOutParameter(int paramInt1, int paramInt2, int paramInt3) throws SQLException {
/* 162 */     UniJDBCObjectBuilder uniJDBCObjectBuilder = this.mConnection.getObjectBuilder();
/* 163 */     int i = uniJDBCObjectBuilder.toLocalType(paramInt2);
/*     */     
/* 165 */     UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1);
/* 166 */     uniJDBCParaMarker.setParaType(2);
/*     */     
/* 168 */     if (uniJDBCParaMarker.getValue() == null)
/*     */     {
/* 170 */       uniJDBCParaMarker.setValue(uniJDBCObjectBuilder.createObject(i));
/*     */     }
/* 172 */     uniJDBCParaMarker.setRegSQLType(i);
/* 173 */     uniJDBCParaMarker.setRegScale(paramInt3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wasNull() throws SQLException {
/* 181 */     if (this.mLastValue == null) {
/* 182 */       throw this.mMsgFactory.createException(951005);
/*     */     }
/*     */     
/* 185 */     return this.mLastValue.isNull();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getString(int paramInt) throws SQLException {
/* 192 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 194 */     return uniJDBCObject.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getBoolean(int paramInt) throws SQLException {
/* 201 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 203 */     return uniJDBCObject.toBoolean();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte getByte(int paramInt) throws SQLException {
/* 210 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 212 */     return uniJDBCObject.toByte();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getShort(int paramInt) throws SQLException {
/* 219 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 221 */     return uniJDBCObject.toShort();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInt(int paramInt) throws SQLException {
/* 228 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 230 */     return uniJDBCObject.toInt();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getLong(int paramInt) throws SQLException {
/* 237 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 239 */     return uniJDBCObject.toLong();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getFloat(int paramInt) throws SQLException {
/* 246 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 248 */     return uniJDBCObject.toFloat();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getDouble(int paramInt) throws SQLException {
/* 255 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 257 */     return uniJDBCObject.toDouble();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal getBigDecimal(int paramInt1, int paramInt2) throws SQLException {
/* 264 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt1);
/*     */     
/* 266 */     return uniJDBCObject.toDecimal(paramInt2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBytes(int paramInt) throws SQLException {
/* 273 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 275 */     return uniJDBCObject.toBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDate(int paramInt) throws SQLException {
/* 282 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 284 */     return uniJDBCObject.toDate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Time getTime(int paramInt) throws SQLException {
/* 291 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 293 */     return uniJDBCObject.toTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Timestamp getTimestamp(int paramInt) throws SQLException {
/* 300 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 302 */     return uniJDBCObject.toTimestamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObject(int paramInt) throws SQLException {
/* 309 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 311 */     UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt);
/*     */     
/* 313 */     int i = uniJDBCParaMarker.getRegSQLType();
/* 314 */     int j = uniJDBCParaMarker.getRegScale();
/*     */     
/* 316 */     UniJDBCObjectBuilder uniJDBCObjectBuilder = this.mConnection.getObjectBuilder();
/*     */     
/* 318 */     return uniJDBCObjectBuilder.toJAVAObject(uniJDBCObject, i, j);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal getBigDecimal(int paramInt) throws SQLException {
/* 327 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 329 */     return uniJDBCObject.toDecimal();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObject(int paramInt, Map paramMap) throws SQLException {
/* 336 */     notSupport();
/* 337 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ref getRef(int paramInt) throws SQLException {
/* 344 */     notSupport();
/* 345 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Blob getBlob(int paramInt) throws SQLException {
/* 352 */     notSupport();
/* 353 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Clob getClob(int paramInt) throws SQLException {
/* 360 */     notSupport();
/* 361 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array getArray(int paramInt) throws SQLException {
/* 368 */     notSupport();
/* 369 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDate(int paramInt, Calendar paramCalendar) throws SQLException {
/* 376 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 378 */     return uniJDBCObject.toDate(paramCalendar);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Time getTime(int paramInt, Calendar paramCalendar) throws SQLException {
/* 385 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 387 */     return uniJDBCObject.toTime(paramCalendar);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Timestamp getTimestamp(int paramInt, Calendar paramCalendar) throws SQLException {
/* 394 */     UniJDBCObject uniJDBCObject = getParamValue(paramInt);
/*     */     
/* 396 */     return uniJDBCObject.toTimestamp(paramCalendar);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerOutParameter(int paramInt1, int paramInt2, String paramString) throws SQLException {
/* 403 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array getArray(String paramString) throws SQLException {
/* 410 */     notSupport();
/* 411 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BigDecimal getBigDecimal(String paramString) throws SQLException {
/* 417 */     notSupport();
/* 418 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Blob getBlob(String paramString) throws SQLException {
/* 423 */     notSupport();
/* 424 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(String paramString) throws SQLException {
/* 429 */     notSupport();
/* 430 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte getByte(String paramString) throws SQLException {
/* 436 */     notSupport();
/* 437 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBytes(String paramString) throws SQLException {
/* 443 */     notSupport();
/* 444 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Reader getCharacterStream(int paramInt) throws SQLException {
/* 450 */     notSupport();
/* 451 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Reader getCharacterStream(String paramString) throws SQLException {
/* 457 */     notSupport();
/* 458 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Clob getClob(String paramString) throws SQLException {
/* 463 */     notSupport();
/* 464 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDate(String paramString) throws SQLException {
/* 470 */     notSupport();
/* 471 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDate(String paramString, Calendar paramCalendar) throws SQLException {
/* 477 */     notSupport();
/* 478 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double getDouble(String paramString) throws SQLException {
/* 484 */     notSupport();
/* 485 */     return 0.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getFloat(String paramString) throws SQLException {
/* 491 */     notSupport();
/* 492 */     return 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInt(String paramString) throws SQLException {
/* 498 */     notSupport();
/* 499 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getLong(String paramString) throws SQLException {
/* 505 */     notSupport();
/* 506 */     return 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Reader getNCharacterStream(int paramInt) throws SQLException {
/* 512 */     notSupport();
/* 513 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Reader getNCharacterStream(String paramString) throws SQLException {
/* 519 */     notSupport();
/* 520 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public NClob getNClob(int paramInt) throws SQLException {
/* 525 */     notSupport();
/* 526 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public NClob getNClob(String paramString) throws SQLException {
/* 531 */     notSupport();
/* 532 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNString(int paramInt) throws SQLException {
/* 538 */     notSupport();
/* 539 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNString(String paramString) throws SQLException {
/* 545 */     notSupport();
/* 546 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObject(String paramString) throws SQLException {
/* 552 */     notSupport();
/* 553 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getObject(String paramString, Map<String, Class<?>> paramMap) throws SQLException {
/* 560 */     notSupport();
/* 561 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Ref getRef(String paramString) throws SQLException {
/* 567 */     notSupport();
/* 568 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RowId getRowId(int paramInt) throws SQLException {
/* 574 */     notSupport();
/* 575 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RowId getRowId(String paramString) throws SQLException {
/* 581 */     notSupport();
/* 582 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SQLXML getSQLXML(int paramInt) throws SQLException {
/* 588 */     notSupport();
/* 589 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SQLXML getSQLXML(String paramString) throws SQLException {
/* 595 */     notSupport();
/* 596 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getShort(String paramString) throws SQLException {
/* 602 */     notSupport();
/* 603 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getString(String paramString) throws SQLException {
/* 609 */     notSupport();
/* 610 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Time getTime(String paramString) throws SQLException {
/* 616 */     notSupport();
/* 617 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Time getTime(String paramString, Calendar paramCalendar) throws SQLException {
/* 623 */     notSupport();
/* 624 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Timestamp getTimestamp(String paramString) throws SQLException {
/* 630 */     notSupport();
/* 631 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Timestamp getTimestamp(String paramString, Calendar paramCalendar) throws SQLException {
/* 638 */     notSupport();
/* 639 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public URL getURL(int paramInt) throws SQLException {
/* 645 */     notSupport();
/* 646 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public URL getURL(String paramString) throws SQLException {
/* 652 */     notSupport();
/* 653 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerOutParameter(String paramString, int paramInt) throws SQLException {
/* 660 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerOutParameter(String paramString, int paramInt1, int paramInt2) throws SQLException {
/* 667 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerOutParameter(String paramString1, int paramInt, String paramString2) throws SQLException {
/* 674 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAsciiStream(String paramString, InputStream paramInputStream) throws SQLException {
/* 681 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAsciiStream(String paramString, InputStream paramInputStream, int paramInt) throws SQLException {
/* 688 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAsciiStream(String paramString, InputStream paramInputStream, long paramLong) throws SQLException {
/* 695 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBigDecimal(String paramString, BigDecimal paramBigDecimal) throws SQLException {
/* 702 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBinaryStream(String paramString, InputStream paramInputStream) throws SQLException {
/* 709 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBinaryStream(String paramString, InputStream paramInputStream, int paramInt) throws SQLException {
/* 716 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBinaryStream(String paramString, InputStream paramInputStream, long paramLong) throws SQLException {
/* 723 */     notSupport();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlob(String paramString, Blob paramBlob) throws SQLException {
/* 728 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlob(String paramString, InputStream paramInputStream) throws SQLException {
/* 734 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlob(String paramString, InputStream paramInputStream, long paramLong) throws SQLException {
/* 740 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBoolean(String paramString, boolean paramBoolean) throws SQLException {
/* 746 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setByte(String paramString, byte paramByte) throws SQLException {
/* 752 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBytes(String paramString, byte[] paramArrayOfbyte) throws SQLException {
/* 758 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCharacterStream(String paramString, Reader paramReader) throws SQLException {
/* 765 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCharacterStream(String paramString, Reader paramReader, int paramInt) throws SQLException {
/* 772 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCharacterStream(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 779 */     notSupport();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setClob(String paramString, Clob paramClob) throws SQLException {
/* 784 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClob(String paramString, Reader paramReader) throws SQLException {
/* 790 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClob(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 796 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDate(String paramString, Date paramDate) throws SQLException {
/* 802 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDate(String paramString, Date paramDate, Calendar paramCalendar) throws SQLException {
/* 809 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDouble(String paramString, double paramDouble) throws SQLException {
/* 815 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFloat(String paramString, float paramFloat) throws SQLException {
/* 821 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInt(String paramString, int paramInt) throws SQLException {
/* 827 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLong(String paramString, long paramLong) throws SQLException {
/* 833 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNCharacterStream(String paramString, Reader paramReader) throws SQLException {
/* 840 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNCharacterStream(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 847 */     notSupport();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNClob(String paramString, NClob paramNClob) throws SQLException {
/* 852 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNClob(String paramString, Reader paramReader) throws SQLException {
/* 858 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNClob(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 864 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNString(String paramString1, String paramString2) throws SQLException {
/* 871 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNull(String paramString, int paramInt) throws SQLException {
/* 877 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNull(String paramString1, int paramInt, String paramString2) throws SQLException {
/* 884 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObject(String paramString, Object paramObject) throws SQLException {
/* 890 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObject(String paramString, Object paramObject, int paramInt) throws SQLException {
/* 897 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setObject(String paramString, Object paramObject, int paramInt1, int paramInt2) throws SQLException {
/* 904 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRowId(String paramString, RowId paramRowId) throws SQLException {
/* 910 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSQLXML(String paramString, SQLXML paramSQLXML) throws SQLException {
/* 917 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setShort(String paramString, short paramShort) throws SQLException {
/* 923 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setString(String paramString1, String paramString2) throws SQLException {
/* 929 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTime(String paramString, Time paramTime) throws SQLException {
/* 935 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTime(String paramString, Time paramTime, Calendar paramCalendar) throws SQLException {
/* 942 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimestamp(String paramString, Timestamp paramTimestamp) throws SQLException {
/* 949 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimestamp(String paramString, Timestamp paramTimestamp, Calendar paramCalendar) throws SQLException {
/* 956 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setURL(String paramString, URL paramURL) throws SQLException {
/* 962 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeOnCompletion() throws SQLException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCloseOnCompletion() throws SQLException {
/* 974 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T getObject(int paramInt, Class<T> paramClass) throws SQLException {
/* 980 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T getObject(String paramString, Class<T> paramClass) throws SQLException {
/* 986 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCCallableStatementImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */