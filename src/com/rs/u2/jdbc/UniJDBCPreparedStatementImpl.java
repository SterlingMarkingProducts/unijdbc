/*     */ package com.rs.u2.jdbc;
/*     */ public class UniJDBCPreparedStatementImpl extends UniJDBCStatementImpl implements UniJDBCPreparedStatement { protected UniJDBCParaMarker[] mParameters;
/*     */   private boolean mExecuted = false;
/*     */   private int _isDDL;
/*     */   
/*     */   public void setInput(int paramInt, UniJDBCObject paramUniJDBCObject) throws SQLException {
/*     */     if (this.mParameters == null || paramInt < 0 || paramInt > this.mParameters.length)
/*     */       throw this.mMsgFactory.createException(930009); 
/*     */   }
/*     */   
/*     */   protected UniJDBCParaMarker getParaMarker(int paramInt) throws SQLException {
/*     */     paramInt--;
/*     */     if (this.mParameters == null || paramInt < 0 || paramInt >= this.mParameters.length)
/*     */       throw this.mMsgFactory.createException(930009); 
/*     */     return this.mParameters[paramInt];
/*     */   }
/*     */   
/*     */   public ResultSet executeQuery() throws SQLException {
/*     */     if (this.mTrace.mLevel >= 5)
/*     */       this.mTrace.writeTrace("executeQuery() on statement:enter:" + this); 
/*     */     if (this.mClosed)
/*     */       throw this.mMsgFactory.createException(951071); 
/*     */     if (this.mExecuted) {
/*     */       this.mProtocol.executeCancel();
/*     */       this.mExecuted = false;
/*     */     } 
/*     */     this.mProtocol.executeStatementQuery(this);
/*     */     if (this.mTrace.mLevel >= 5)
/*     */       this.mTrace.writeTrace("executeQuery() on statement:leave:" + this); 
/*     */     this.mResultSetReturned = true;
/*     */     this.mSavedResult.reset();
/*     */     this.mExecuted = true;
/*     */     return this.mSavedResult;
/*     */   }
/*     */   
/*  36 */   public UniJDBCPreparedStatementImpl(UniJDBCConnection paramUniJDBCConnection, String paramString) throws SQLException { super(paramUniJDBCConnection);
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
/* 560 */     this._isDDL = -1; this._isDDL = -1; if (this.mEscapeProcessing) { this.mCommandString = this.mConnection.nativeSQL(paramString); } else { this.mCommandString = paramString; }  if (!this.mConnection.isUniverse() || !isDDL()) this.mProtocol.executePrepare(this);  this.mParameters = this.mProtocol.getParameters(); this.mCursorOpen = true; this.mExecuted = false; }
/* 561 */   public int executeUpdate() throws SQLException { if (this.mClosed) throw this.mMsgFactory.createException(951071);  if (this.mExecuted) { this.mProtocol.executeCancel(); this.mExecuted = false; }  this.mProtocol.executeStatementQuery(this); this.mResultSetReturned = false; this.mSavedResult.reset(); this.mExecuted = true; return this.mProtocol.getUpdateCount(); } public void setNull(int paramInt1, int paramInt2) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1); UniJDBCObjectBuilder uniJDBCObjectBuilder = this.mConnection.getObjectBuilder(); int i = uniJDBCObjectBuilder.toLocalType(paramInt2); UniJDBCObject uniJDBCObject = uniJDBCObjectBuilder.createObject(i); uniJDBCParaMarker.setValue(uniJDBCObject); } public void setBoolean(int paramInt, boolean paramBoolean) throws SQLException { UniJDBCFLOAT uniJDBCFLOAT; UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); if (this.mConnection.isUniverse()) { UniJDBCINTEGER uniJDBCINTEGER = new UniJDBCINTEGER(this.mConnection); } else { uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); }  uniJDBCFLOAT.fromBoolean(paramBoolean); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setByte(int paramInt, byte paramByte) throws SQLException { UniJDBCFLOAT uniJDBCFLOAT; UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); if (this.mConnection.isUniverse()) { UniJDBCSMALLINT uniJDBCSMALLINT = new UniJDBCSMALLINT(this.mConnection); } else { uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); }  uniJDBCFLOAT.fromByte(paramByte); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setShort(int paramInt, short paramShort) throws SQLException { UniJDBCFLOAT uniJDBCFLOAT; UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); if (this.mConnection.isUniverse()) { UniJDBCSMALLINT uniJDBCSMALLINT = new UniJDBCSMALLINT(this.mConnection); } else { uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); }  uniJDBCFLOAT.fromShort(paramShort); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setInt(int paramInt1, int paramInt2) throws SQLException { UniJDBCFLOAT uniJDBCFLOAT; UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1); if (this.mConnection.isUniverse()) { UniJDBCINTEGER uniJDBCINTEGER = new UniJDBCINTEGER(this.mConnection); } else { uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); }  uniJDBCFLOAT.fromInt(paramInt2); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setLong(int paramInt, long paramLong) throws SQLException { UniJDBCFLOAT uniJDBCFLOAT; UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); if (this.mConnection.isUniverse()) { UniJDBCDECIMAL uniJDBCDECIMAL = new UniJDBCDECIMAL(this.mConnection); } else { uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); }  uniJDBCFLOAT.fromLong(paramLong); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setFloat(int paramInt, float paramFloat) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCFLOAT uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); uniJDBCFLOAT.fromFloat(paramFloat); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setDouble(int paramInt, double paramDouble) throws SQLException { UniJDBCFLOAT uniJDBCFLOAT; UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); if (this.mConnection.isUniverse()) { UniJDBCDOUBLE uniJDBCDOUBLE = new UniJDBCDOUBLE(this.mConnection); } else { uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); }  uniJDBCFLOAT.fromDouble(paramDouble); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setBigDecimal(int paramInt, BigDecimal paramBigDecimal) throws SQLException { UniJDBCFLOAT uniJDBCFLOAT; UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); if (this.mConnection.isUniverse()) { UniJDBCDECIMAL uniJDBCDECIMAL = new UniJDBCDECIMAL(this.mConnection); } else { uniJDBCFLOAT = new UniJDBCFLOAT(this.mConnection); }  uniJDBCFLOAT.fromDecimal(paramBigDecimal); uniJDBCParaMarker.setValue(uniJDBCFLOAT); } public void setString(int paramInt, String paramString) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCVARCHAR uniJDBCVARCHAR = new UniJDBCVARCHAR(this.mConnection); uniJDBCVARCHAR.fromString(paramString); uniJDBCParaMarker.setValue(uniJDBCVARCHAR); } public void setBytes(int paramInt, byte[] paramArrayOfbyte) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCVARCHAR uniJDBCVARCHAR = new UniJDBCVARCHAR(this.mConnection); uniJDBCVARCHAR.fromBytes(paramArrayOfbyte); uniJDBCParaMarker.setValue(uniJDBCVARCHAR); } public void setDate(int paramInt, Date paramDate) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCDATE uniJDBCDATE = new UniJDBCDATE(this.mConnection); uniJDBCDATE.fromDate(paramDate); uniJDBCParaMarker.setValue(uniJDBCDATE); } public void setTime(int paramInt, Time paramTime) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCTIME uniJDBCTIME = new UniJDBCTIME(this.mConnection); uniJDBCTIME.fromTime(paramTime); uniJDBCParaMarker.setValue(uniJDBCTIME); } public void setTimestamp(int paramInt, Timestamp paramTimestamp) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCDateTime uniJDBCDateTime = new UniJDBCDateTime(this.mConnection); uniJDBCDateTime.fromTimestamp(paramTimestamp); uniJDBCParaMarker.setValue(uniJDBCDateTime); } private static final String[] dmls = new String[] { "SELECT", "DELETE", "INSERT", "UPDATE", "CALL" }; public void setAsciiStream(int paramInt1, InputStream paramInputStream, int paramInt2) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1); UniJDBCVARCHAR uniJDBCVARCHAR = new UniJDBCVARCHAR(this.mConnection); uniJDBCVARCHAR.fromAsciiStream(paramInputStream, paramInt2); uniJDBCParaMarker.setValue(uniJDBCVARCHAR); } public void setUnicodeStream(int paramInt1, InputStream paramInputStream, int paramInt2) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1); UniJDBCVARCHAR uniJDBCVARCHAR = new UniJDBCVARCHAR(this.mConnection); uniJDBCVARCHAR.fromUnicodeStream(paramInputStream, paramInt2); uniJDBCParaMarker.setValue(uniJDBCVARCHAR); } public void setBinaryStream(int paramInt1, InputStream paramInputStream, int paramInt2) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1); UniJDBCVARCHAR uniJDBCVARCHAR = new UniJDBCVARCHAR(this.mConnection); uniJDBCVARCHAR.fromAsciiStream(paramInputStream, paramInt2); uniJDBCParaMarker.setValue(uniJDBCVARCHAR); } public void clearParameters() throws SQLException { if (this.mParameters != null) for (byte b = 0; b < this.mParameters.length; b++) this.mParameters[b].clear();   } public void setObject(int paramInt, Object paramObject) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCObjectBuilder uniJDBCObjectBuilder = this.mConnection.getObjectBuilder(); UniJDBCObject uniJDBCObject = uniJDBCObjectBuilder.toJDBCObject(paramObject); uniJDBCParaMarker.setValue(uniJDBCObject); } public void setObject(int paramInt1, Object paramObject, int paramInt2, int paramInt3) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1); UniJDBCObjectBuilder uniJDBCObjectBuilder = this.mConnection.getObjectBuilder(); int i = uniJDBCObjectBuilder.toLocalType(paramInt2); UniJDBCObject uniJDBCObject = uniJDBCObjectBuilder.toJDBCObject(paramObject, i, paramInt3); uniJDBCParaMarker.setValue(uniJDBCObject); }
/*     */   public void setObject(int paramInt1, Object paramObject, int paramInt2) throws SQLException { setObject(paramInt1, paramObject, paramInt2, 0); }
/*     */   public boolean execute() throws SQLException { if (this.mClosed) throw this.mMsgFactory.createException(951071);  if (this.mExecuted) { this.mProtocol.executeCancel(); this.mExecuted = false; }  if (this.mConnection.isUniverse() && isDDL()) { this.mProtocol.executePrepare(this); this.mResultSetReturned = false; this.mSavedResult.reset(); return true; }  this.mProtocol.executeStatementQuery(this); int i = this.mProtocol.getStatementType(); this.mResultSetReturned = true; boolean bool = false; if (i == 2) { this.mResultSetReturned = false; this.mCursorOpen = true; bool = true; } else if (i == 3) { this.mUpdateCount = this.mProtocol.getUpdateCount(); this.mCursorOpen = true; } else if (i == 1 && this.mConnection.isUniverse()) { this.mResultSetReturned = false; this.mCursorOpen = true; bool = true; }  this.mSavedResult.reset(); return bool; }
/*     */   public void addBatch() throws SQLException { notSupport(); }
/* 565 */   private boolean isDDL() { if (this._isDDL == -1) {
/* 566 */       StringTokenizer stringTokenizer = new StringTokenizer(this.mCommandString, " \t\r\n");
/*     */       
/* 568 */       this._isDDL = 0;
/* 569 */       if (stringTokenizer.hasMoreTokens()) {
/*     */         
/* 571 */         String str = stringTokenizer.nextToken();
/*     */         
/* 573 */         this._isDDL = 1;
/*     */         
/* 575 */         for (byte b = 0; b < dmls.length; b++) {
/* 576 */           if (str.equalsIgnoreCase(dmls[b])) {
/* 577 */             this._isDDL = 0;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 584 */     return (this._isDDL == 1); } public void setCharacterStream(int paramInt1, Reader paramReader, int paramInt2) throws SQLException { notSupport(); } public void setRef(int paramInt, Ref paramRef) throws SQLException { notSupport(); } public void setBlob(int paramInt, Blob paramBlob) throws SQLException { notSupport(); }
/*     */   public void setClob(int paramInt, Clob paramClob) throws SQLException { notSupport(); }
/*     */   public void setArray(int paramInt, Array paramArray) throws SQLException { notSupport(); }
/*     */   public ResultSetMetaData getMetaData() throws SQLException { return this.mProtocol.getResultSetMetaData(); }
/*     */   public void setDate(int paramInt, Date paramDate, Calendar paramCalendar) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCDATE uniJDBCDATE = new UniJDBCDATE(this.mConnection); uniJDBCDATE.fromDate(paramDate, paramCalendar); uniJDBCParaMarker.setValue(uniJDBCDATE); }
/*     */   public void setTime(int paramInt, Time paramTime, Calendar paramCalendar) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCTIME uniJDBCTIME = new UniJDBCTIME(this.mConnection); uniJDBCTIME.fromTime(paramTime, paramCalendar); uniJDBCParaMarker.setValue(uniJDBCTIME); }
/*     */   public void setTimestamp(int paramInt, Timestamp paramTimestamp, Calendar paramCalendar) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt); UniJDBCVARCHAR uniJDBCVARCHAR = new UniJDBCVARCHAR(this.mConnection); uniJDBCVARCHAR.fromTimestamp(paramTimestamp, paramCalendar); uniJDBCParaMarker.setValue(uniJDBCVARCHAR); }
/*     */   public void setNull(int paramInt1, int paramInt2, String paramString) throws SQLException { UniJDBCParaMarker uniJDBCParaMarker = getParaMarker(paramInt1); UniJDBCVARCHAR uniJDBCVARCHAR = new UniJDBCVARCHAR(this.mConnection); uniJDBCVARCHAR.nullify(); uniJDBCParaMarker.setValue(uniJDBCVARCHAR); }
/* 592 */   public ParameterMetaData getParameterMetaData() throws SQLException { return new UniParameterMetaData(this.mProtocol.getParameters(), this.mMsgFactory); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAsciiStream(int paramInt, InputStream paramInputStream) throws SQLException {
/* 603 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAsciiStream(int paramInt, InputStream paramInputStream, long paramLong) throws SQLException {
/* 611 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBinaryStream(int paramInt, InputStream paramInputStream) throws SQLException {
/* 619 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBinaryStream(int paramInt, InputStream paramInputStream, long paramLong) throws SQLException {
/* 627 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlob(int paramInt, InputStream paramInputStream) throws SQLException {
/* 634 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlob(int paramInt, InputStream paramInputStream, long paramLong) throws SQLException {
/* 641 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCharacterStream(int paramInt, Reader paramReader) throws SQLException {
/* 649 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCharacterStream(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 657 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClob(int paramInt, Reader paramReader) throws SQLException {
/* 663 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClob(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 670 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNCharacterStream(int paramInt, Reader paramReader) throws SQLException {
/* 678 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNCharacterStream(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 686 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNClob(int paramInt, NClob paramNClob) throws SQLException {
/* 692 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNClob(int paramInt, Reader paramReader) throws SQLException {
/* 698 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNClob(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 705 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNString(int paramInt, String paramString) throws SQLException {
/* 713 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRowId(int paramInt, RowId paramRowId) throws SQLException {
/* 720 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSQLXML(int paramInt, SQLXML paramSQLXML) throws SQLException {
/* 728 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setURL(int paramInt, URL paramURL) throws SQLException {
/* 735 */     notSupport();
/*     */   } }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCPreparedStatementImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */