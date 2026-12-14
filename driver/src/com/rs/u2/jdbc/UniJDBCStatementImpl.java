/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.SQLWarning;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCStatementImpl
/*     */   implements UniJDBCStatement
/*     */ {
/*     */   protected UniJDBCConnection mConnection;
/*     */   protected UniJDBCProtocol mProtocol;
/*  36 */   private SQLWarning mStmtWarnings = null;
/*     */ 
/*     */   
/*     */   private boolean mInternalStmtFlag = false;
/*     */ 
/*     */   
/*     */   protected int mStatementType;
/*     */ 
/*     */   
/*     */   protected UniJDBCParameter[] mParameters;
/*     */ 
/*     */   
/*     */   protected boolean mCursorOpen = false;
/*     */   
/*  50 */   protected String mCursorName = null;
/*  51 */   protected String mCommandString = null;
/*     */   
/*     */   protected boolean mEscapeProcessing = true;
/*  54 */   protected UniJDBCResultSet mSavedResult = null;
/*     */   
/*  56 */   protected int mNumQMarks = 0;
/*     */   
/*  58 */   protected int mUpdateCount = -1;
/*     */ 
/*     */   
/*     */   protected boolean mResultSetReturned = true;
/*     */   
/*     */   protected boolean mClosed = false;
/*     */   
/*     */   protected UniJDBCMsgFactory mMsgFactory;
/*     */   
/*     */   protected UniJDBCTrace mTrace;
/*     */   
/*  69 */   private int mRSType = 1003;
/*  70 */   private int mRSConcurrency = 1007;
/*     */   
/*     */   private boolean mUseUd72ColumnLabel = false;
/*     */   
/*     */   private int mMaxFileds;
/*     */   private int mMaxRows;
/*     */   
/*     */   protected void notSupport() throws SQLException {
/*  78 */     throw this.mMsgFactory.createException(951007);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCommandString() {
/*  99 */     return this.mCommandString;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCConnection getUniJDBCConnection() {
/* 107 */     return this.mConnection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void markInternalStatement(boolean paramBoolean) {
/* 115 */     this.mInternalStmtFlag = paramBoolean;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInternalStatement() {
/* 123 */     return this.mInternalStmtFlag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCProtocol getUniJDBCProtocol() {
/* 131 */     return this.mProtocol;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getqmarks() {
/* 139 */     return this.mNumQMarks;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setqmarks(int paramInt) {
/* 147 */     this.mNumQMarks = paramInt;
/* 148 */     if (paramInt == 0) {
/* 149 */       this.mParameters = null;
/*     */     } else {
/* 151 */       this.mParameters = new UniJDBCParameter[paramInt];
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStatementType() {
/* 160 */     return this.mStatementType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCursorName() {
/* 168 */     return this.mCursorName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCursorOpen() {
/* 177 */     return this.mCursorOpen;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void closeCursor() throws SQLException {
/* 184 */     if (this.mTrace.mLevel >= 5) {
/* 185 */       this.mTrace.writeTrace("UniJDBCStatement#closeCursor():enter" + this);
/*     */     }
/*     */
/*     */     // Idempotent: closing an already-closed statement's cursor is a no-op.
/* 188 */     if (this.mClosed) {
/*     */       return;
/*     */     }
/*     */
/* 192 */     if (this.mCursorOpen) {
/* 193 */       if (this.mTrace.mLevel >= 5) {
/* 194 */         this.mTrace.writeTrace("UniJDBCStatement#closeCursor():to executeClose() on protocol" + this + ", and set mCursorOpen to false.");
/*     */       }
/* 196 */       this.mProtocol.executeClose(this);
/* 197 */       this.mCursorOpen = false;
/*     */     }
/*     */
/* 200 */     if (this.mTrace.mLevel >= 5) {
/* 201 */       this.mTrace.writeTrace("UniJDBCStatement#closeCursor():leave" + this);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResultSet executeQuery(String paramString) throws SQLException {
/* 212 */     if (this.mClosed) {
/* 213 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */     
/* 216 */     if (this.mCursorOpen) {
/* 217 */       this.mProtocol.executeClose(this);
/* 218 */       this.mCursorOpen = false;
/*     */     } 
/*     */     
/* 221 */     if (this.mEscapeProcessing) {
/* 222 */       this.mCommandString = this.mConnection.nativeSQL(paramString);
/*     */     } else {
/* 224 */       this.mCommandString = paramString;
/*     */     } 
/*     */     
/* 227 */     this.mProtocol.executeStatementQuery(this);
/*     */
/* 229 */     this.mCursorOpen = true;
/*     */
/* 231 */     this.mResultSetReturned = true;
/*     */     // Current result is a ResultSet: getUpdateCount() must report -1 (a stale
/*     */     // count from a prior write on a reused statement would break drain loops).
/*     */     this.mUpdateCount = -1;
/* 232 */     this.mSavedResult.reset();
/*     */
/* 234 */     return this.mSavedResult;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int executeUpdate(String paramString) throws SQLException {
/* 240 */     if (this.mClosed) {
/* 241 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */
/* 244 */     if (this.mCursorOpen) {
/* 245 */       this.mProtocol.executeClose(this);
/* 246 */       this.mCursorOpen = false;
/*     */     }
/*     */
/* 249 */     if (this.mEscapeProcessing) {
/* 250 */       this.mCommandString = this.mConnection.nativeSQL(paramString);
/*     */     } else {
/* 252 */       this.mCommandString = paramString;
/*     */     }
/*     */
/* 255 */     this.mProtocol.executeStatementQuery(this);
/*     */
/* 257 */     this.mCursorOpen = true;
/*     */
/* 259 */     this.mResultSetReturned = false;
/* 260 */     this.mSavedResult.reset();
/*     */
/*     */     // UPDATE/INSERT/DELETE do not return a result set and the server cursor exists
/*     */     // only to carry the update count. Close it immediately so no phantom cursor
/*     */     // (and no associated record/file lock) lingers on the U2 server until the
/*     */     // statement is explicitly closed. If the close itself fails, leave
/*     */     // mCursorOpen=true so Statement.close() will retry it.
/* 262 */     if (this.mProtocol.getStatementType() == 3) {
/*     */       int count = this.mProtocol.getUpdateCount();
/*     */       this.mUpdateCount = count;
/*     */       closeCursorAfterWrite();
/*     */       return count;
/*     */     }
/*     */     this.mUpdateCount = 0;
/* 265 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   // The write has already been applied on the server when this runs. If closing
/*     */   // its cursor fails, throwing would report a completed write as failed and invite
/*     */   // the caller to run it twice. Keep the count, leave mCursorOpen=true so close()
/*     */   // retries the cursor close, and record the failure in the trace instead.
/*     */   private void closeCursorAfterWrite() {
/*     */     this.mCursorOpen = true;
/*     */     try {
/*     */       this.mProtocol.executeClose(this);
/*     */       this.mCursorOpen = false;
/*     */     } catch (SQLException sQLException) {
/*     */       // no result set exists for a write; do not let getMoreResults() offer one
/*     */       this.mResultSetReturned = true;
/*     */       if (this.mTrace.mLevel >= 1) {
/*     */         this.mTrace.writeTrace("UniJDBCStatement: cursor close after a completed write failed; will retry on close():" + sQLException);
/*     */       }
/*     */     }
/*     */   }
/*     */
/*     */   public void close() throws SQLException {
/* 271 */     if (this.mTrace.mLevel >= 5) {
/* 272 */       this.mTrace.writeTrace("UniJDBCStatement#close():enter" + this);
/*     */     }
/*     */
/*     */     // JDBC 4 spec: calling close() on a Statement that is already closed is a no-op.
/* 278 */     if (this.mClosed) {
/*     */       return;
/*     */     }
/*     */
/*     */     // Flip mClosed eagerly so that even if server-side cursor-close fails we do
/*     */     // not re-enter from a finalizer or double-close and retry forever.
/*     */     this.mClosed = true;
/*     */
/*     */     try {
/* 282 */       if (this.mCursorOpen) {
/* 283 */         this.mProtocol.executeClose(this);
/* 284 */         this.mCursorOpen = false;
/*     */       }
/*     */     } finally {
/*     */       if (this.mSavedResult != null) {
/* 287 */         this.mSavedResult.markClosed();
/*     */       }
/* 289 */       this.mConnection.removeFromStmtList(this);
/*     */     }
/*     */
/* 292 */     if (this.mTrace.mLevel >= 5)
/* 293 */       this.mTrace.writeTrace("UniJDBCStatement#close():leave");
/*     */   }
/*     */   
/*     */   public UniJDBCStatementImpl(UniJDBCConnection paramUniJDBCConnection) throws SQLException {
/* 297 */     this.mMaxFileds = 0;
/* 298 */     this.mMaxRows = 0; this.mConnection = paramUniJDBCConnection;
/*     */     this.mProtocol = paramUniJDBCConnection.createProtocol();
/*     */     this.mMsgFactory = paramUniJDBCConnection.getMsgFactory();
/*     */     this.mTrace = paramUniJDBCConnection.getTrace();
/*     */     this.mUseUd72ColumnLabel = paramUniJDBCConnection.isUseUd72ColumnLabel();
/* 303 */     this.mSavedResult = new UniJDBCResultSetImpl(this); } public int getMaxFieldSize() throws SQLException { return this.mMaxFileds; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxFieldSize(int paramInt) throws SQLException {
/* 309 */     this.mMaxFileds = paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxRows() throws SQLException {
/* 315 */     return this.mMaxRows;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxRows(int paramInt) throws SQLException {
/* 321 */     this.mMaxRows = paramInt;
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
/*     */   public void setEscapeProcessing(boolean paramBoolean) throws SQLException {
/* 333 */     this.mEscapeProcessing = paramBoolean;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getQueryTimeout() throws SQLException {
/* 339 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setQueryTimeout(int paramInt) throws SQLException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancel() throws SQLException {
/* 355 */     if (this.mClosed) {
/* 356 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */     
/* 359 */     if (this.mCursorOpen) {
/* 360 */       this.mProtocol.executeCancel();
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
/*     */   public SQLWarning getWarnings() throws SQLException {
/* 374 */     return this.mStmtWarnings;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearWarnings() throws SQLException {
/* 381 */     if (this.mSavedResult != null && !this.mSavedResult.isClosed()) {
/* 382 */       this.mSavedResult.clearWarnings();
/*     */     }
/* 384 */     this.mStmtWarnings = null;
/*     */   }
/*     */ 
/*     */   
/*     */   private void addWarning(SQLWarning paramSQLWarning) {
/* 389 */     if (this.mStmtWarnings == null) {
/* 390 */       this.mStmtWarnings = paramSQLWarning;
/*     */     } else {
/* 392 */       SQLWarning sQLWarning = this.mStmtWarnings;
/* 393 */       while (sQLWarning.getNextWarning() != null) {
/* 394 */         sQLWarning = sQLWarning.getNextWarning();
/*     */       }
/* 396 */       sQLWarning.setNextWarning(paramSQLWarning);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCursorName(String paramString) throws SQLException {
/* 403 */     this.mCursorName = paramString;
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
/*     */   public boolean execute(String paramString) throws SQLException {
/* 419 */     if (this.mClosed) {
/* 420 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */     
/* 423 */     if (this.mCursorOpen) {
/* 424 */       this.mProtocol.executeClose(this);
/* 425 */       this.mCursorOpen = false;
/*     */     } 
/*     */     
/* 428 */     if (this.mEscapeProcessing) {
/* 429 */       this.mCommandString = this.mConnection.nativeSQL(paramString);
/*     */     } else {
/* 431 */       this.mCommandString = paramString;
/*     */     } 
/*     */     
/* 434 */     this.mProtocol.executeStatementQuery(this);
/*     */     
/* 436 */     int i = this.mProtocol.getStatementType();
/*     */     
/* 438 */     this.mResultSetReturned = true;
/* 439 */     boolean bool = false;
/*     */     // Default to "no update count"; the type-3 (write) branch overwrites this
/*     */     // with the real row count. Prevents a stale count on statement reuse.
/*     */     this.mUpdateCount = -1;
/*     */
/* 441 */     if (i == 2) {
/* 442 */       this.mResultSetReturned = false;
/* 443 */       this.mCursorOpen = true;
/* 444 */       bool = true;
/* 445 */     } else if (i == 3) {
/* 446 */       this.mUpdateCount = this.mProtocol.getUpdateCount();
/*     */       // UPDATE/INSERT/DELETE: close the server cursor immediately so it does not
/*     */       // keep a record/file lock on the U2 server until the statement is closed.
/*     */       closeCursorAfterWrite();
/* 448 */     } else if (i == 1 &&
/* 449 */       this.mConnection.isUniverse()) {
/* 450 */       this.mResultSetReturned = false;
/* 451 */       this.mCursorOpen = true;
/* 452 */       bool = true;
/*     */     }
/*     */
/* 455 */     this.mSavedResult.reset();
/* 456 */     return bool;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ResultSet getResultSet() throws SQLException {
/* 462 */     if (this.mClosed) {
/* 463 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */     
/* 466 */     if (!this.mCursorOpen) {
/* 467 */       throw this.mMsgFactory.createException(951001);
/*     */     }
/*     */     
/* 470 */     if (!this.mResultSetReturned) {
/* 471 */       this.mResultSetReturned = true;
/* 472 */       return this.mSavedResult;
/*     */     } 
/* 474 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUpdateCount() throws SQLException {
/* 480 */     if (this.mClosed) {
/* 481 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */     
/* 484 */     return this.mUpdateCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getMoreResults() throws SQLException {
/* 492 */     if (this.mClosed) {
/* 493 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */
/* 496 */     if (this.mCursorOpen &&
/* 497 */       !this.mResultSetReturned) {
/* 498 */       this.mResultSetReturned = true;
/*     */       // Current result is a ResultSet: JDBC requires getUpdateCount() to be -1.
/*     */       this.mUpdateCount = -1;
/* 499 */       return true;
/*     */     }
/*     */
/*     */     // No more results. JDBC contract: callers drain results by looping until
/*     */     // (getMoreResults() == false && getUpdateCount() == -1). ColdFusion and
/*     */     // Lucee both run exactly that loop after every execute(). Without resetting
/*     */     // mUpdateCount here, a successful UPDATE leaves its row count in place and
/*     */     // the engine's loop never terminates -- the "UPDATE succeeds but the request
/*     */     // hangs forever" bug. SELECTs escaped because a fresh statement's
/*     */     // mUpdateCount is still the initial -1.
/*     */     this.mUpdateCount = -1;
/* 502 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFetchDirection(int paramInt) throws SQLException {
/* 508 */     if (paramInt != 1000) {
/* 509 */       throw this.mMsgFactory.createException(950002);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFetchDirection() throws SQLException {
/* 516 */     return 1000;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFetchSize() throws SQLException {
/* 522 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFetchSize(int paramInt) throws SQLException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getResultSetConcurrency() throws SQLException {
/* 534 */     if (this.mClosed) {
/* 535 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */     
/* 538 */     if (!this.mCursorOpen) {
/* 539 */       throw this.mMsgFactory.createException(951001);
/*     */     }
/*     */     
/* 542 */     return 1007;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getResultSetType() throws SQLException {
/* 548 */     if (this.mClosed) {
/* 549 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/*     */     
/* 552 */     if (!this.mCursorOpen) {
/* 553 */       throw this.mMsgFactory.createException(951001);
/*     */     }
/* 555 */     return 1003;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addBatch(String paramString) throws SQLException {
/* 561 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearBatch() throws SQLException {
/* 567 */     notSupport();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] executeBatch() throws SQLException {
/* 573 */     notSupport();
/* 574 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Connection getConnection() throws SQLException {
/* 580 */     if (this.mClosed) {
/* 581 */       throw this.mMsgFactory.createException(951000);
/*     */     }
/* 583 */     return this.mConnection;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRSType(int paramInt) {
/* 589 */     this.mRSType = paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRSType() {
/* 595 */     return this.mRSType;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRSConcurrency(int paramInt) {
/* 601 */     this.mRSConcurrency = paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRSConcurrency() {
/* 607 */     return this.mRSConcurrency;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean execute(String paramString, int paramInt) throws SQLException {
/* 614 */     notSupport();
/* 615 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean execute(String paramString, int[] paramArrayOfint) throws SQLException {
/* 621 */     notSupport();
/* 622 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean execute(String paramString, String[] paramArrayOfString) throws SQLException {
/* 629 */     notSupport();
/* 630 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int executeUpdate(String paramString, int paramInt) throws SQLException {
/* 637 */     notSupport();
/* 638 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int executeUpdate(String paramString, int[] paramArrayOfint) throws SQLException {
/* 645 */     notSupport();
/* 646 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int executeUpdate(String paramString, String[] paramArrayOfString) throws SQLException {
/* 653 */     notSupport();
/* 654 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ResultSet getGeneratedKeys() throws SQLException {
/* 660 */     notSupport();
/* 661 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getMoreResults(int paramInt) throws SQLException {
/*     */     // This driver never has more than one open result per statement, so every
/*     */     // close mode (CLOSE_CURRENT_RESULT / KEEP_CURRENT_RESULT / CLOSE_ALL_RESULTS)
/*     */     // behaves identically to the no-arg form. Some CF/Lucee versions call this
/*     */     // variant in their result-draining loop; throwing "Not supported" here broke
/*     */     // them for no reason.
/* 667 */     return getMoreResults();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getResultSetHoldability() throws SQLException {
/* 674 */     notSupport();
/* 675 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isClosed() throws SQLException {
/* 680 */     return this.mClosed;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isPoolable() throws SQLException {
/* 686 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPoolable(boolean paramBoolean) throws SQLException {
/* 692 */     notSupport();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWrapperFor(Class<?> paramClass) throws SQLException {
/* 697 */     return paramClass.isAssignableFrom(getClass());
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> T unwrap(Class<T> paramClass) throws SQLException {
/* 702 */     if (paramClass.isAssignableFrom(getClass()))
/*     */     {
/* 704 */       return (T)this;
/*     */     }
/* 706 */     throw new SQLException("Cannot unwrap to " + paramClass.getName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isUseUd72ColumnLabel() {
/* 715 */     return this.mUseUd72ColumnLabel;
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
/* 727 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCStatementImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */