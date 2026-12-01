/*      */ package com.rs.u2.jdbc;
/*      */ 
/*      */ import java.io.InputStream;
/*      */ import java.io.Reader;
/*      */ import java.math.BigDecimal;
/*      */ import java.net.URL;
/*      */ import java.sql.Array;
/*      */ import java.sql.Blob;
/*      */ import java.sql.Clob;
/*      */ import java.sql.Date;
/*      */ import java.sql.NClob;
/*      */ import java.sql.Ref;
/*      */ import java.sql.ResultSetMetaData;
/*      */ import java.sql.RowId;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.SQLWarning;
/*      */ import java.sql.SQLXML;
/*      */ import java.sql.Statement;
/*      */ import java.sql.Time;
/*      */ import java.sql.Timestamp;
/*      */ import java.util.Calendar;
/*      */ import java.util.Map;
/*      */ 
/*      */ public class UniJDBCResultSetImpl
/*      */   implements UniJDBCResultSet
/*      */ {
/*      */   protected UniJDBCConnection mConnection;
/*   28 */   protected UniJDBCObject mLastColumn = null;
/*      */   
/*      */   protected UniJDBCTrace mTrace;
/*      */   
/*      */   protected UniJDBCMsgFactory mMsgFactory;
/*      */   
/*      */   private UniJDBCStatement mStatement;
/*      */   
/*      */   private UniJDBCProtocol mProtocol;
/*      */   
/*      */   private SQLWarning mResultWarnings;
/*      */   
/*      */   private boolean mIsOpen;
/*      */   private boolean mHasNextRow;
/*      */   private int mRowCount;
/*      */   private boolean _scrollable;
/*      */   private int _maxRows;
/*      */   
/*      */   public UniJDBCResultSetImpl(UniJDBCStatement paramUniJDBCStatement) throws SQLException {
/*   47 */     this.mConnection = paramUniJDBCStatement.getUniJDBCConnection();
/*   48 */     this.mStatement = paramUniJDBCStatement;
/*   49 */     this.mProtocol = paramUniJDBCStatement.getUniJDBCProtocol();
/*   50 */     this.mIsOpen = true;
/*   51 */     this.mHasNextRow = false;
/*   52 */     this.mRowCount = 0;
/*      */     
/*   54 */     this.mTrace = this.mConnection.getTrace();
/*   55 */     this.mMsgFactory = this.mConnection.getMsgFactory();
/*      */   }
/*      */ 
/*      */   
/*      */   public UniJDBCResultSetImpl(UniJDBCConnection paramUniJDBCConnection) {
/*   60 */     this.mConnection = paramUniJDBCConnection;
/*   61 */     this.mStatement = null;
/*   62 */     this.mProtocol = null;
/*   63 */     this.mIsOpen = true;
/*   64 */     this.mHasNextRow = false;
/*   65 */     this.mRowCount = 0;
/*   66 */     this.mTrace = paramUniJDBCConnection.getTrace();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniJDBCStatement getUniJDBCStatement() {
/*   74 */     return this.mStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void reset() {
/*   82 */     this.mIsOpen = true;
/*   83 */     this.mHasNextRow = false;
/*   84 */     this.mRowCount = 0;
/*      */     
/*   86 */     this._scrollable = false;
/*   87 */     this._maxRows = 0;
/*      */     
/*   89 */     if (this.mStatement != null) {
/*   90 */       this._scrollable = (this.mStatement.getRSType() != 1003);
/*      */       try {
/*   92 */         this._maxRows = this.mStatement.getMaxRows();
/*   93 */       } catch (SQLException sQLException) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void markClosed() {
/*  104 */     this.mIsOpen = false;
/*      */   }
/*      */ 
/*      */   
/*      */   private void notSupport() throws SQLException {
/*  109 */     throw this.mMsgFactory.createException(951016);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void getColumnValue(int paramInt) throws SQLException {
/*  115 */     if (!this.mIsOpen) {
/*  116 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  118 */     if (!this.mHasNextRow) {
/*  119 */       throw this.mMsgFactory.createException(951051);
/*      */     }
/*  121 */     this.mLastColumn = this.mProtocol.getColumnValue(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void getColumnValue(String paramString) throws SQLException {
/*  127 */     if (!this.mIsOpen) {
/*  128 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  130 */     if (!this.mHasNextRow) {
/*  131 */       throw this.mMsgFactory.createException(951051);
/*      */     }
/*  133 */     int i = this.mProtocol.getColumnIndex(paramString);
/*  134 */     this.mLastColumn = this.mProtocol.getColumnValue(i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean next() throws SQLException {
/*  145 */     if (!this.mIsOpen) {
/*  146 */       if (this.mTrace.mLevel >= 1) {
/*  147 */         this.mTrace.writeTrace("ResultSet is closed. return false.");
/*      */       }
/*  149 */       throw this.mMsgFactory.createException(951053);
/*      */     } 
/*      */     
/*  152 */     if (!this._scrollable)
/*      */     {
/*  154 */       if (this._maxRows > 0 && 
/*  155 */         this.mRowCount >= this._maxRows) {
/*      */         
/*  157 */         if (this.mTrace.mLevel >= 2) {
/*  158 */           this.mTrace.writeTrace("ResultSet:over-maximum rows. return false.");
/*      */         }
/*  160 */         this.mHasNextRow = false;
/*  161 */         return false;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  166 */     this.mHasNextRow = this.mProtocol.nextRow();
/*      */     
/*  168 */     if (!this._scrollable && 
/*  169 */       this.mHasNextRow) {
/*  170 */       this.mRowCount++;
/*      */     }
/*      */ 
/*      */     
/*  174 */     if (this.mTrace.mLevel >= 2) {
/*  175 */       this.mTrace.writeTrace("mHasNextRow=" + this.mHasNextRow + ",mRowCount=" + this.mRowCount);
/*      */     }
/*  177 */     return this.mHasNextRow;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void close() throws SQLException {
/*  183 */     if (this.mTrace.mLevel >= 5) {
/*  184 */       this.mTrace.writeTrace("UniJDBCResultSetImpl#close():enter" + this);
/*      */     }
/*      */
/*      */     // JDBC 4 spec: calling close() on a ResultSet that is already closed is a no-op.
/*  187 */     if (!this.mIsOpen) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  197 */     if (this.mStatement != null && this.mStatement.isInternalStatement()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  203 */       if (this.mTrace.mLevel >= 2) {
/*  204 */         this.mTrace.writeTrace("UniJDBCResultSetImpl#Internal-statement-detected:call mStatement.close():" + this);
/*      */       }
/*  206 */       this.mStatement.close();
/*      */     } else {
/*  208 */       if (this.mTrace.mLevel >= 2) {
/*  209 */         this.mTrace.writeTrace("UniJDBCResultSetImpl#close():set mIsOpen to flase for rs:" + this);
/*      */       }
/*      */       
/*  212 */       this.mIsOpen = false;
/*      */     } 
/*      */ 
/*      */     
/*  216 */     if (this.mTrace.mLevel >= 5) {
/*  217 */       this.mTrace.writeTrace("UniJDBCResultSetImpl#close():leave" + this);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean wasNull() throws SQLException {
/*  224 */     if (!this.mIsOpen) {
/*  225 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  227 */     if (this.mLastColumn == null) {
/*  228 */       return false;
/*      */     }
/*  230 */     return this.mLastColumn.isNull();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getString(int paramInt) throws SQLException {
/*  236 */     getColumnValue(paramInt);
/*  237 */     String str = this.mLastColumn.toString();
/*      */     
/*  239 */     if (this.mTrace.mLevel >= 2) {
/*  240 */       this.mTrace.writeTrace("getString(" + paramInt + ") returns '" + str + "'");
/*      */     }
/*  242 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getBoolean(int paramInt) throws SQLException {
/*  248 */     getColumnValue(paramInt);
/*  249 */     return this.mLastColumn.toBoolean();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte getByte(int paramInt) throws SQLException {
/*  255 */     getColumnValue(paramInt);
/*  256 */     return this.mLastColumn.toByte();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getShort(int paramInt) throws SQLException {
/*  262 */     getColumnValue(paramInt);
/*  263 */     return this.mLastColumn.toShort();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getInt(int paramInt) throws SQLException {
/*  269 */     getColumnValue(paramInt);
/*  270 */     return this.mLastColumn.toInt();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long getLong(int paramInt) throws SQLException {
/*  276 */     getColumnValue(paramInt);
/*  277 */     return this.mLastColumn.toLong();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getFloat(int paramInt) throws SQLException {
/*  283 */     getColumnValue(paramInt);
/*  284 */     return this.mLastColumn.toFloat();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public double getDouble(int paramInt) throws SQLException {
/*  290 */     getColumnValue(paramInt);
/*  291 */     return this.mLastColumn.toDouble();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BigDecimal getBigDecimal(int paramInt1, int paramInt2) throws SQLException {
/*  297 */     getColumnValue(paramInt1);
/*  298 */     return this.mLastColumn.toDecimal(paramInt2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] getBytes(int paramInt) throws SQLException {
/*  304 */     getColumnValue(paramInt);
/*  305 */     return this.mLastColumn.toBytes();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Date getDate(int paramInt) throws SQLException {
/*  311 */     getColumnValue(paramInt);
/*  312 */     return this.mLastColumn.toDate();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Time getTime(int paramInt) throws SQLException {
/*  318 */     getColumnValue(paramInt);
/*  319 */     return this.mLastColumn.toTime();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Timestamp getTimestamp(int paramInt) throws SQLException {
/*  325 */     getColumnValue(paramInt);
/*  326 */     return this.mLastColumn.toTimestamp();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public InputStream getAsciiStream(int paramInt) throws SQLException {
/*  332 */     getColumnValue(paramInt);
/*  333 */     return this.mLastColumn.toAsciiStream();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public InputStream getUnicodeStream(int paramInt) throws SQLException {
/*  339 */     getColumnValue(paramInt);
/*  340 */     return this.mLastColumn.toUnicodeStream();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public InputStream getBinaryStream(int paramInt) throws SQLException {
/*  346 */     getColumnValue(paramInt);
/*  347 */     return this.mLastColumn.toBinaryStream();
/*      */   }
/*      */ 
/*      */   
/*      */   public Statement getStatement() throws SQLException {
/*  352 */     return this.mStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getString(String paramString) throws SQLException {
/*  358 */     getColumnValue(paramString);
/*  359 */     String str = this.mLastColumn.toString();
/*  360 */     if (this.mTrace.mLevel >= 2) {
/*  361 */       this.mTrace.writeTrace("getString('" + paramString + "') returns '" + str + "'");
/*      */     }
/*  363 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getBoolean(String paramString) throws SQLException {
/*  369 */     getColumnValue(paramString);
/*  370 */     return this.mLastColumn.toBoolean();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte getByte(String paramString) throws SQLException {
/*  376 */     getColumnValue(paramString);
/*  377 */     return this.mLastColumn.toByte();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getShort(String paramString) throws SQLException {
/*  383 */     getColumnValue(paramString);
/*  384 */     return this.mLastColumn.toShort();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getInt(String paramString) throws SQLException {
/*  390 */     getColumnValue(paramString);
/*  391 */     return this.mLastColumn.toInt();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long getLong(String paramString) throws SQLException {
/*  397 */     getColumnValue(paramString);
/*  398 */     return this.mLastColumn.toLong();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getFloat(String paramString) throws SQLException {
/*  404 */     getColumnValue(paramString);
/*  405 */     return this.mLastColumn.toFloat();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public double getDouble(String paramString) throws SQLException {
/*  411 */     getColumnValue(paramString);
/*  412 */     return this.mLastColumn.toDouble();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BigDecimal getBigDecimal(String paramString, int paramInt) throws SQLException {
/*  418 */     getColumnValue(paramString);
/*  419 */     return this.mLastColumn.toDecimal(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] getBytes(String paramString) throws SQLException {
/*  425 */     getColumnValue(paramString);
/*  426 */     return this.mLastColumn.toBytes();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Date getDate(String paramString) throws SQLException {
/*  432 */     getColumnValue(paramString);
/*  433 */     return this.mLastColumn.toDate();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Time getTime(String paramString) throws SQLException {
/*  439 */     getColumnValue(paramString);
/*  440 */     return this.mLastColumn.toTime();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Timestamp getTimestamp(String paramString) throws SQLException {
/*  446 */     getColumnValue(paramString);
/*  447 */     return this.mLastColumn.toTimestamp();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public InputStream getAsciiStream(String paramString) throws SQLException {
/*  453 */     getColumnValue(paramString);
/*  454 */     return this.mLastColumn.toAsciiStream();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public InputStream getUnicodeStream(String paramString) throws SQLException {
/*  460 */     getColumnValue(paramString);
/*  461 */     return this.mLastColumn.toUnicodeStream();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public InputStream getBinaryStream(String paramString) throws SQLException {
/*  467 */     getColumnValue(paramString);
/*  468 */     return this.mLastColumn.toBinaryStream();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public SQLWarning getWarnings() throws SQLException {
/*  474 */     if (!this.mIsOpen) {
/*  475 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  477 */     if (this.mProtocol != null) {
/*  478 */       SQLWarning sQLWarning = this.mProtocol.getWarnings();
/*      */       
/*  480 */       if (sQLWarning != null) {
/*  481 */         addWarning(sQLWarning);
/*  482 */         this.mProtocol.clearWarnings();
/*      */       } 
/*      */     } 
/*  485 */     return this.mResultWarnings;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearWarnings() throws SQLException {
/*  491 */     if (!this.mIsOpen) {
/*  492 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  494 */     this.mResultWarnings = null;
/*      */   }
/*      */ 
/*      */   
/*      */   private void addWarning(SQLWarning paramSQLWarning) {
/*  499 */     if (this.mResultWarnings == null) {
/*  500 */       this.mResultWarnings = paramSQLWarning;
/*      */     } else {
/*  502 */       SQLWarning sQLWarning = this.mResultWarnings;
/*  503 */       while (sQLWarning.getNextWarning() != null) {
/*  504 */         sQLWarning = sQLWarning.getNextWarning();
/*      */       }
/*  506 */       sQLWarning.setNextWarning(paramSQLWarning);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCursorName() throws SQLException {
/*  513 */     if (!this.mIsOpen) {
/*  514 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  516 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSetMetaData getMetaData() throws SQLException {
/*  522 */     if (!this.mIsOpen) {
/*  523 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  525 */     return this.mProtocol.getResultSetMetaData();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getObject(int paramInt) throws SQLException {
/*  531 */     getColumnValue(paramInt);
/*  532 */     return this.mLastColumn.toObject();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int findColumn(String paramString) throws SQLException {
/*  538 */     if (!this.mIsOpen) {
/*  539 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  541 */     return this.mProtocol.getColumnIndex(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getObject(String paramString) throws SQLException {
/*  547 */     getColumnValue(paramString);
/*  548 */     return this.mLastColumn.toObject();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Reader getCharacterStream(int paramInt) throws SQLException {
/*  554 */     notSupport();
/*  555 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Reader getCharacterStream(String paramString) throws SQLException {
/*  561 */     notSupport();
/*  562 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BigDecimal getBigDecimal(int paramInt) throws SQLException {
/*  568 */     getColumnValue(paramInt);
/*  569 */     return this.mLastColumn.toDecimal();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BigDecimal getBigDecimal(String paramString) throws SQLException {
/*  575 */     getColumnValue(paramString);
/*  576 */     return this.mLastColumn.toDecimal();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkOpenScrollable() throws SQLException {
/*  582 */     if (!this.mIsOpen) {
/*  583 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  585 */     if (!this._scrollable) {
/*  586 */       throw this.mMsgFactory.createException(951060);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isBeforeFirst() throws SQLException {
/*  593 */     checkOpenScrollable();
/*      */     
/*  595 */     return this.mProtocol.testRowPosition(0);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAfterLast() throws SQLException {
/*  601 */     checkOpenScrollable();
/*      */     
/*  603 */     return this.mProtocol.testRowPosition(3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isFirst() throws SQLException {
/*  609 */     checkOpenScrollable();
/*      */     
/*  611 */     return this.mProtocol.testRowPosition(1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isLast() throws SQLException {
/*  617 */     checkOpenScrollable();
/*      */     
/*  619 */     return this.mProtocol.testRowPosition(2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void beforeFirst() throws SQLException {
/*  625 */     checkOpenScrollable();
/*      */     
/*  627 */     this.mProtocol.moveRow(0, -1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void afterLast() throws SQLException {
/*  634 */     checkOpenScrollable();
/*      */     
/*  636 */     this.mProtocol.moveRow(3, -1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean first() throws SQLException {
/*  642 */     checkOpenScrollable();
/*      */     
/*  644 */     this.mHasNextRow = this.mProtocol.moveRow(1, -1);
/*      */     
/*  646 */     return this.mHasNextRow;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean last() throws SQLException {
/*  652 */     checkOpenScrollable();
/*  653 */     this.mHasNextRow = this.mProtocol.moveRow(2, -1);
/*      */     
/*  655 */     return this.mHasNextRow;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getRow() throws SQLException {
/*  661 */     if (!this.mIsOpen) {
/*  662 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  664 */     if (!this._scrollable) {
/*  665 */       if (this.mHasNextRow) {
/*  666 */         return this.mRowCount;
/*      */       }
/*  668 */       return 0;
/*      */     } 
/*      */     
/*  671 */     return this.mProtocol.getCurrentRow();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean absolute(int paramInt) throws SQLException {
/*  678 */     checkOpenScrollable();
/*      */     
/*  680 */     this.mHasNextRow = this.mProtocol.moveRow(7, paramInt);
/*      */     
/*  682 */     return this.mHasNextRow;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean relative(int paramInt) throws SQLException {
/*  688 */     checkOpenScrollable();
/*      */     
/*  690 */     this.mHasNextRow = this.mProtocol.moveRow(6, paramInt);
/*      */     
/*  692 */     return this.mHasNextRow;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean previous() throws SQLException {
/*  698 */     checkOpenScrollable();
/*      */     
/*  700 */     this.mHasNextRow = this.mProtocol.moveRow(5, -1);
/*      */     
/*  702 */     return this.mHasNextRow;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFetchDirection(int paramInt) throws SQLException {
/*  708 */     if (paramInt != 1003) {
/*  709 */       notSupport();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getFetchDirection() throws SQLException {
/*  716 */     if (!this.mIsOpen) {
/*  717 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  719 */     return 1003;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFetchSize(int paramInt) throws SQLException {
/*  725 */     if (!this.mIsOpen) {
/*  726 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getFetchSize() throws SQLException {
/*  733 */     if (!this.mIsOpen) {
/*  734 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  736 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getType() throws SQLException {
/*  742 */     if (!this.mIsOpen) {
/*  743 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  745 */     return this.mStatement.getRSType();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getConcurrency() throws SQLException {
/*  751 */     if (!this.mIsOpen) {
/*  752 */       throw this.mMsgFactory.createException(951053);
/*      */     }
/*  754 */     return this.mStatement.getRSConcurrency();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean rowUpdated() throws SQLException {
/*  760 */     notSupport();
/*  761 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean rowInserted() throws SQLException {
/*  767 */     notSupport();
/*  768 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean rowDeleted() throws SQLException {
/*  774 */     notSupport();
/*  775 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNull(int paramInt) throws SQLException {
/*  781 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBoolean(int paramInt, boolean paramBoolean) throws SQLException {
/*  787 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateByte(int paramInt, byte paramByte) throws SQLException {
/*  793 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateShort(int paramInt, short paramShort) throws SQLException {
/*  799 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateInt(int paramInt1, int paramInt2) throws SQLException {
/*  805 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateLong(int paramInt, long paramLong) throws SQLException {
/*  811 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateFloat(int paramInt, float paramFloat) throws SQLException {
/*  817 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateDouble(int paramInt, double paramDouble) throws SQLException {
/*  823 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBigDecimal(int paramInt, BigDecimal paramBigDecimal) throws SQLException {
/*  829 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateString(int paramInt, String paramString) throws SQLException {
/*  835 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBytes(int paramInt, byte[] paramArrayOfbyte) throws SQLException {
/*  841 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateDate(int paramInt, Date paramDate) throws SQLException {
/*  847 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateTime(int paramInt, Time paramTime) throws SQLException {
/*  853 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateTimestamp(int paramInt, Timestamp paramTimestamp) throws SQLException {
/*  859 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAsciiStream(int paramInt1, InputStream paramInputStream, int paramInt2) throws SQLException {
/*  865 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBinaryStream(int paramInt1, InputStream paramInputStream, int paramInt2) throws SQLException {
/*  871 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateCharacterStream(int paramInt1, Reader paramReader, int paramInt2) throws SQLException {
/*  877 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateObject(int paramInt1, Object paramObject, int paramInt2) throws SQLException {
/*  883 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateObject(int paramInt, Object paramObject) throws SQLException {
/*  889 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNull(String paramString) throws SQLException {
/*  895 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBoolean(String paramString, boolean paramBoolean) throws SQLException {
/*  901 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateByte(String paramString, byte paramByte) throws SQLException {
/*  907 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateShort(String paramString, short paramShort) throws SQLException {
/*  913 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateInt(String paramString, int paramInt) throws SQLException {
/*  919 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateLong(String paramString, long paramLong) throws SQLException {
/*  925 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateFloat(String paramString, float paramFloat) throws SQLException {
/*  931 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateDouble(String paramString, double paramDouble) throws SQLException {
/*  937 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBigDecimal(String paramString, BigDecimal paramBigDecimal) throws SQLException {
/*  943 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateString(String paramString1, String paramString2) throws SQLException {
/*  949 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBytes(String paramString, byte[] paramArrayOfbyte) throws SQLException {
/*  955 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateDate(String paramString, Date paramDate) throws SQLException {
/*  961 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateTime(String paramString, Time paramTime) throws SQLException {
/*  967 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateTimestamp(String paramString, Timestamp paramTimestamp) throws SQLException {
/*  973 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAsciiStream(String paramString, InputStream paramInputStream, int paramInt) throws SQLException {
/*  979 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBinaryStream(String paramString, InputStream paramInputStream, int paramInt) throws SQLException {
/*  985 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateCharacterStream(String paramString, Reader paramReader, int paramInt) throws SQLException {
/*  991 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateObject(String paramString, Object paramObject, int paramInt) throws SQLException {
/*  997 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateObject(String paramString, Object paramObject) throws SQLException {
/* 1003 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void insertRow() throws SQLException {
/* 1009 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateRow() throws SQLException {
/* 1015 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void deleteRow() throws SQLException {
/* 1021 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void refreshRow() throws SQLException {
/* 1027 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void cancelRowUpdates() throws SQLException {
/* 1033 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveToInsertRow() throws SQLException {
/* 1039 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveToCurrentRow() throws SQLException {
/* 1045 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getObject(int paramInt, Map paramMap) throws SQLException {
/* 1051 */     notSupport();
/* 1052 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Ref getRef(int paramInt) throws SQLException {
/* 1058 */     notSupport();
/* 1059 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Blob getBlob(int paramInt) throws SQLException {
/* 1065 */     notSupport();
/* 1066 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Clob getClob(int paramInt) throws SQLException {
/* 1072 */     notSupport();
/* 1073 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Array getArray(int paramInt) throws SQLException {
/* 1079 */     notSupport();
/* 1080 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getObject(String paramString, Map paramMap) throws SQLException {
/* 1086 */     notSupport();
/* 1087 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Ref getRef(String paramString) throws SQLException {
/* 1093 */     notSupport();
/* 1094 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Blob getBlob(String paramString) throws SQLException {
/* 1100 */     notSupport();
/* 1101 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Clob getClob(String paramString) throws SQLException {
/* 1107 */     notSupport();
/* 1108 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Array getArray(String paramString) throws SQLException {
/* 1114 */     notSupport();
/* 1115 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Date getDate(int paramInt, Calendar paramCalendar) throws SQLException {
/* 1121 */     getColumnValue(paramInt);
/* 1122 */     return this.mLastColumn.toDate(paramCalendar);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Date getDate(String paramString, Calendar paramCalendar) throws SQLException {
/* 1128 */     getColumnValue(paramString);
/* 1129 */     return this.mLastColumn.toDate(paramCalendar);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Time getTime(int paramInt, Calendar paramCalendar) throws SQLException {
/* 1135 */     getColumnValue(paramInt);
/* 1136 */     return this.mLastColumn.toTime(paramCalendar);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Time getTime(String paramString, Calendar paramCalendar) throws SQLException {
/* 1142 */     getColumnValue(paramString);
/* 1143 */     return this.mLastColumn.toTime(paramCalendar);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Timestamp getTimestamp(int paramInt, Calendar paramCalendar) throws SQLException {
/* 1149 */     getColumnValue(paramInt);
/* 1150 */     return this.mLastColumn.toTimestamp(paramCalendar);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Timestamp getTimestamp(String paramString, Calendar paramCalendar) throws SQLException {
/* 1156 */     getColumnValue(paramString);
/* 1157 */     return this.mLastColumn.toTimestamp(paramCalendar);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getHoldability() throws SQLException {
/* 1163 */     notSupport();
/* 1164 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Reader getNCharacterStream(int paramInt) throws SQLException {
/* 1170 */     notSupport();
/* 1171 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Reader getNCharacterStream(String paramString) throws SQLException {
/* 1177 */     notSupport();
/* 1178 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public NClob getNClob(int paramInt) throws SQLException {
/* 1183 */     notSupport();
/* 1184 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public NClob getNClob(String paramString) throws SQLException {
/* 1189 */     notSupport();
/* 1190 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNString(int paramInt) throws SQLException {
/* 1196 */     notSupport();
/* 1197 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNString(String paramString) throws SQLException {
/* 1203 */     notSupport();
/* 1204 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public RowId getRowId(int paramInt) throws SQLException {
/* 1210 */     notSupport();
/* 1211 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public RowId getRowId(String paramString) throws SQLException {
/* 1217 */     notSupport();
/* 1218 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public SQLXML getSQLXML(int paramInt) throws SQLException {
/* 1224 */     notSupport();
/* 1225 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public SQLXML getSQLXML(String paramString) throws SQLException {
/* 1231 */     notSupport();
/* 1232 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public URL getURL(int paramInt) throws SQLException {
/* 1238 */     notSupport();
/* 1239 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public URL getURL(String paramString) throws SQLException {
/* 1245 */     notSupport();
/* 1246 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isClosed() throws SQLException {
/* 1251 */     return !this.mIsOpen;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateArray(int paramInt, Array paramArray) throws SQLException {
/* 1257 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateArray(String paramString, Array paramArray) throws SQLException {
/* 1263 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAsciiStream(int paramInt, InputStream paramInputStream) throws SQLException {
/* 1270 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAsciiStream(String paramString, InputStream paramInputStream) throws SQLException {
/* 1277 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAsciiStream(int paramInt, InputStream paramInputStream, long paramLong) throws SQLException {
/* 1284 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAsciiStream(String paramString, InputStream paramInputStream, long paramLong) throws SQLException {
/* 1291 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBinaryStream(int paramInt, InputStream paramInputStream) throws SQLException {
/* 1298 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBinaryStream(String paramString, InputStream paramInputStream) throws SQLException {
/* 1305 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBinaryStream(int paramInt, InputStream paramInputStream, long paramLong) throws SQLException {
/* 1312 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBinaryStream(String paramString, InputStream paramInputStream, long paramLong) throws SQLException {
/* 1319 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateBlob(int paramInt, Blob paramBlob) throws SQLException {
/* 1324 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateBlob(String paramString, Blob paramBlob) throws SQLException {
/* 1329 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateBlob(int paramInt, InputStream paramInputStream) throws SQLException {
/* 1334 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateBlob(String paramString, InputStream paramInputStream) throws SQLException {
/* 1339 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBlob(int paramInt, InputStream paramInputStream, long paramLong) throws SQLException {
/* 1345 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateBlob(String paramString, InputStream paramInputStream, long paramLong) throws SQLException {
/* 1352 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateCharacterStream(int paramInt, Reader paramReader) throws SQLException {
/* 1359 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateCharacterStream(String paramString, Reader paramReader) throws SQLException {
/* 1366 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateCharacterStream(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 1373 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateCharacterStream(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 1380 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateClob(int paramInt, Clob paramClob) throws SQLException {
/* 1385 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateClob(String paramString, Clob paramClob) throws SQLException {
/* 1390 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateClob(int paramInt, Reader paramReader) throws SQLException {
/* 1395 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateClob(String paramString, Reader paramReader) throws SQLException {
/* 1400 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateClob(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 1406 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateClob(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 1412 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNCharacterStream(int paramInt, Reader paramReader) throws SQLException {
/* 1419 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNCharacterStream(String paramString, Reader paramReader) throws SQLException {
/* 1426 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNCharacterStream(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 1433 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNCharacterStream(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 1440 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNClob(int paramInt, NClob paramNClob) throws SQLException {
/* 1445 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNClob(String paramString, NClob paramNClob) throws SQLException {
/* 1450 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNClob(int paramInt, Reader paramReader) throws SQLException {
/* 1455 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNClob(String paramString, Reader paramReader) throws SQLException {
/* 1460 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNClob(int paramInt, Reader paramReader, long paramLong) throws SQLException {
/* 1466 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNClob(String paramString, Reader paramReader, long paramLong) throws SQLException {
/* 1472 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNString(int paramInt, String paramString) throws SQLException {
/* 1478 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNString(String paramString1, String paramString2) throws SQLException {
/* 1484 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateRef(int paramInt, Ref paramRef) throws SQLException {
/* 1489 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateRef(String paramString, Ref paramRef) throws SQLException {
/* 1494 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateRowId(int paramInt, RowId paramRowId) throws SQLException {
/* 1500 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateRowId(String paramString, RowId paramRowId) throws SQLException {
/* 1506 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateSQLXML(int paramInt, SQLXML paramSQLXML) throws SQLException {
/* 1512 */     notSupport();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateSQLXML(String paramString, SQLXML paramSQLXML) throws SQLException {
/* 1518 */     notSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isWrapperFor(Class<?> paramClass) throws SQLException {
/* 1523 */     return paramClass.isAssignableFrom(getClass());
/*      */   }
/*      */ 
/*      */   
/*      */   public <T> T unwrap(Class<T> paramClass) throws SQLException {
/* 1528 */     if (paramClass.isAssignableFrom(getClass()))
/*      */     {
/* 1530 */       return (T)this;
/*      */     }
/* 1532 */     throw new SQLException("Cannot unwrap to " + paramClass.getName());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> T getObject(int paramInt, Class<T> paramClass) throws SQLException {
/* 1538 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> T getObject(String paramString, Class<T> paramClass) throws SQLException {
/* 1544 */     return null;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCResultSetImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */