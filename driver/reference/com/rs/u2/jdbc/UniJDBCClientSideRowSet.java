/*     */ package com.rs.u2.jdbc;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCClientSideRowSet
/*     */ {
/*     */   private static final int POSITION_BEFORE_FIRST = 0;
/*     */   private static final int POSITION_FIRST_ROW = 1;
/*     */   private static final int POSITION_LAST_ROW = 2147483645;
/*     */   private static final int POSITION_AFTER_LAST = 2147483646;
/*     */   private UniJDBCStatement _statement;
/*     */   private UniJDBCProtocol _protocol;
/*     */   private int _currentRow;
/*     */   private UniJDBCFetchBufferCache _cache;
/*     */   private int _rsType;
/*     */   private UniJDBCFetchBuffer _buffer;
/*     */   private int _cursorRow;
/*  72 */   private int _bufferID = 0;
/*     */ 
/*     */   
/*  75 */   private int _lastRow = -1;
/*     */ 
/*     */   
/*  78 */   private int _maxRow = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private UniJDBCMsgFactory _msgFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCClientSideRowSet(UniJDBCProperties paramUniJDBCProperties, UniJDBCProtocol paramUniJDBCProtocol, UniJDBCStatement paramUniJDBCStatement) throws SQLException {
/*  89 */     this._protocol = paramUniJDBCProtocol;
/*  90 */     this._statement = paramUniJDBCStatement;
/*     */     
/*  92 */     this._msgFactory = paramUniJDBCStatement.getUniJDBCConnection().getMsgFactory();
/*     */     
/*  94 */     this._rsType = this._statement.getRSType();
/*     */     
/*  96 */     this._maxRow = this._statement.getMaxRows();
/*     */ 
/*     */     
/*  99 */     if (this._rsType == 1003) {
/* 100 */       this._cache = null;
/*     */     } else {
/*     */       try {
/* 103 */         this._cache = new UniJDBCFetchBufferCache(paramUniJDBCProperties);
/* 104 */       } catch (Exception exception) {
/* 105 */         throw this._msgFactory.createException(951056, exception);
/*     */       } 
/*     */     } 
/*     */     
/* 109 */     this._currentRow = 0;
/*     */ 
/*     */     
/* 112 */     this._cursorRow = 0;
/*     */ 
/*     */     
/* 115 */     this._buffer = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean moveRow(int paramInt1, int paramInt2) throws SQLException {
/*     */     int i;
/* 127 */     switch (paramInt1) {
/*     */       case 0:
/* 129 */         this._currentRow = 0;
/*     */ 
/*     */ 
/*     */         
/* 133 */         return false;
/*     */       
/*     */       case 1:
/* 136 */         return absolute(1);
/*     */       
/*     */       case 2:
/* 139 */         if (this._lastRow < 0) {
/* 140 */           searchLastRow();
/*     */         }
/* 142 */         i = this._lastRow;
/*     */         
/* 144 */         if (tryGetRow(i)) {
/* 145 */           this._currentRow = i;
/* 146 */           return true;
/*     */         } 
/* 148 */         return false;
/*     */       
/*     */       case 3:
/* 151 */         this._currentRow = 2147483646;
/*     */ 
/*     */ 
/*     */         
/* 155 */         return false;
/*     */       
/*     */       case 4:
/* 158 */         return next();
/*     */       
/*     */       case 5:
/* 161 */         return previous();
/*     */       
/*     */       case 6:
/* 164 */         return relative(paramInt2);
/*     */       
/*     */       case 7:
/* 167 */         return absolute(paramInt2);
/*     */     } 
/*     */     
/* 170 */     throw this._msgFactory.createException(951057);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCurrentRow() throws SQLException {
/* 181 */     switch (this._currentRow) {
/*     */       case 0:
/*     */       case 2147483646:
/* 184 */         return 0;
/*     */     } 
/* 186 */     return this._currentRow;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean testRowPosition(int paramInt) throws SQLException {
/*     */     int i;
/* 195 */     switch (paramInt) {
/*     */       case 0:
/* 197 */         return (this._currentRow == 0);
/*     */       
/*     */       case 1:
/* 200 */         return (this._currentRow == 1);
/*     */       
/*     */       case 2:
/* 203 */         if (this._currentRow == 0 || this._currentRow == 2147483646)
/*     */         {
/* 205 */           return false;
/*     */         }
/*     */         
/* 208 */         if (this._lastRow >= 0)
/*     */         {
/* 210 */           return (this._currentRow == this._lastRow);
/*     */         }
/*     */         
/* 213 */         i = this._currentRow + 1;
/*     */ 
/*     */ 
/*     */         
/* 217 */         if (this._buffer != null && 
/* 218 */           this._buffer.contains(i)) {
/* 219 */           return false;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 224 */         if (this._cache.searchRow(i) != null)
/*     */         {
/* 226 */           return false;
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 232 */         if (tryFetchRow(i) != null) {
/* 233 */           return false;
/*     */         }
/*     */ 
/*     */         
/* 237 */         return true;
/*     */ 
/*     */       
/*     */       case 3:
/* 241 */         return (this._currentRow == 2147483646);
/*     */     } 
/*     */     
/* 244 */     return false;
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
/*     */   private boolean next() throws SQLException {
/* 257 */     int i = this._currentRow;
/*     */     
/* 259 */     if (i == 2147483646) {
/* 260 */       return false;
/*     */     }
/*     */     
/* 263 */     if (i == 0) {
/* 264 */       i = 1;
/*     */     } else {
/* 266 */       i++;
/*     */ 
/*     */ 
/*     */       
/* 270 */       if (this._lastRow > 0 && i > this._lastRow) {
/* 271 */         this._currentRow = 2147483646;
/* 272 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 276 */     if (tryGetRow(i)) {
/* 277 */       this._currentRow = i;
/* 278 */       return true;
/*     */     } 
/* 280 */     if (this._lastRow >= 0 && i > this._lastRow) {
/* 281 */       this._currentRow = 2147483646;
/*     */     }
/* 283 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void changeCurrentBufferTo(UniJDBCFetchBuffer paramUniJDBCFetchBuffer) throws SQLException {
/*     */     try {
/* 295 */       if (paramUniJDBCFetchBuffer != null) {
/* 296 */         paramUniJDBCFetchBuffer.preAccessHandling();
/* 297 */         this._cache.removeBuffer(paramUniJDBCFetchBuffer);
/*     */       } 
/*     */       
/* 300 */       if (this._buffer != null) {
/* 301 */         this._buffer.postAccessHandling();
/* 302 */         this._cache.update(this._buffer);
/* 303 */         this._buffer = null;
/*     */       } 
/*     */       
/* 306 */       this._buffer = paramUniJDBCFetchBuffer;
/*     */     }
/* 308 */     catch (Exception exception) {
/* 309 */       throw this._msgFactory.createException(951056, exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void searchLastRow() throws SQLException {
/* 317 */     if (this._lastRow < 0) {
/* 318 */       tryGetRow(2147483645);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean tryGetRow(int paramInt) throws SQLException {
/* 327 */     UniJDBCFetchBuffer uniJDBCFetchBuffer = null;
/*     */     
/* 329 */     if (paramInt != 2147483645) {
/*     */ 
/*     */       
/* 332 */       if (this._buffer != null && 
/* 333 */         this._buffer.contains(paramInt)) {
/* 334 */         this._buffer.retrieveRow(this._protocol, paramInt);
/*     */         
/* 336 */         return true;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 342 */       uniJDBCFetchBuffer = this._cache.searchRow(paramInt);
/* 343 */       if (uniJDBCFetchBuffer != null)
/*     */       {
/*     */         
/* 346 */         changeCurrentBufferTo(uniJDBCFetchBuffer);
/*     */         
/* 348 */         this._buffer.retrieveRow(this._protocol, paramInt);
/* 349 */         return true;
/*     */       }
/*     */     
/* 352 */     } else if (this._lastRow >= 0) {
/* 353 */       if (this._lastRow == 0) {
/* 354 */         return false;
/*     */       }
/* 356 */       paramInt = this._lastRow;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 364 */     uniJDBCFetchBuffer = tryFetchRow(paramInt);
/*     */     
/* 366 */     if (uniJDBCFetchBuffer != null) {
/*     */ 
/*     */       
/* 369 */       changeCurrentBufferTo(uniJDBCFetchBuffer);
/*     */       
/* 371 */       if (paramInt == 2147483645) {
/* 372 */         paramInt = this._lastRow;
/*     */       }
/*     */       
/* 375 */       this._buffer.retrieveRow(this._protocol, paramInt);
/*     */       
/* 377 */       return true;
/*     */     } 
/* 379 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private UniJDBCFetchBuffer tryFetchRow(int paramInt) throws SQLException {
/* 390 */     if (this._cursorRow != 0 && paramInt < this._cursorRow) {
/*     */ 
/*     */ 
/*     */       
/* 394 */       this._protocol.reexecuteCursor();
/*     */ 
/*     */       
/* 397 */       this._cursorRow = 0;
/*     */     } 
/*     */     
/* 400 */     UniJDBCFetchBuffer uniJDBCFetchBuffer = null;
/*     */     
/*     */     do {
/* 403 */       uniJDBCFetchBuffer = this._protocol.fetchNextBuffer();
/*     */       
/* 405 */       uniJDBCFetchBuffer.updateInfo(this._cache, this._bufferID++, (this._cursorRow == 0) ? 1 : this._cursorRow);
/*     */       
/* 407 */       this._cursorRow = uniJDBCFetchBuffer.getNextCursorStartRow();
/*     */       
/* 409 */       if (this._lastRow < 0 && this._maxRow > 0 && this._maxRow < this._cursorRow) {
/* 410 */         this._lastRow = this._maxRow;
/* 411 */         if (paramInt == 2147483645)
/*     */         {
/* 413 */           paramInt = this._lastRow;
/*     */         }
/*     */       } 
/*     */       
/* 417 */       if (this._lastRow < 0 && uniJDBCFetchBuffer.isLast()) {
/* 418 */         this._lastRow = this._cursorRow - 1;
/* 419 */         if (paramInt == 2147483645)
/*     */         {
/* 421 */           paramInt = this._lastRow;
/*     */         }
/*     */       } 
/*     */       
/* 425 */       if (uniJDBCFetchBuffer.getRows() == 0) {
/* 426 */         uniJDBCFetchBuffer = null;
/*     */         
/*     */         break;
/*     */       } 
/* 430 */       this._cache.update(uniJDBCFetchBuffer);
/*     */     
/*     */     }
/* 433 */     while (!uniJDBCFetchBuffer.contains(paramInt));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 438 */     return uniJDBCFetchBuffer;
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
/*     */   private boolean previous() throws SQLException {
/* 450 */     int i = this._currentRow;
/*     */     
/* 452 */     if (i == 0) {
/* 453 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 457 */     if (i == 2147483646) {
/* 458 */       searchLastRow();
/* 459 */       i = this._lastRow;
/*     */     } else {
/* 461 */       i--;
/* 462 */       if (i <= 0) {
/* 463 */         this._currentRow = 0;
/* 464 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 468 */     if (tryGetRow(i)) {
/* 469 */       this._currentRow = i;
/* 470 */       return true;
/*     */     } 
/* 472 */     throw this._msgFactory.createException(951058);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean relative(int paramInt) throws SQLException {
/* 481 */     if (this._currentRow == 0) {
/* 482 */       throw this._msgFactory.createException(951059);
/*     */     }
/* 484 */     if (this._currentRow == 2147483646) {
/* 485 */       throw this._msgFactory.createException(951059);
/*     */     }
/*     */     
/* 488 */     int i = this._currentRow + paramInt;
/*     */     
/* 490 */     if (i <= 0) {
/* 491 */       this._currentRow = 0;
/* 492 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 496 */     if (this._lastRow >= 0 && 
/* 497 */       i > this._lastRow) {
/* 498 */       this._currentRow = 2147483646;
/* 499 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 503 */     if (tryGetRow(i)) {
/* 504 */       this._currentRow = i;
/* 505 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 509 */     if (this._lastRow >= 0 && 
/* 510 */       i > this._lastRow) {
/* 511 */       this._currentRow = 2147483646;
/*     */     }
/*     */ 
/*     */     
/* 515 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean absolute(int paramInt) throws SQLException {
/* 524 */     int i = paramInt;
/*     */     
/* 526 */     if (i < 0) {
/* 527 */       searchLastRow();
/*     */       
/* 529 */       i = this._lastRow + i + 1;
/*     */     } 
/*     */     
/* 532 */     if (i <= 0) {
/* 533 */       this._currentRow = 0;
/* 534 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 538 */     if (this._lastRow >= 0 && 
/* 539 */       i > this._lastRow) {
/* 540 */       this._currentRow = 2147483646;
/* 541 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 545 */     if (tryGetRow(i)) {
/* 546 */       this._currentRow = i;
/* 547 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 551 */     if (this._lastRow >= 0 && 
/* 552 */       i > this._lastRow) {
/* 553 */       this._currentRow = 2147483646;
/*     */     }
/*     */ 
/*     */     
/* 557 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/* 566 */     if (this._buffer != null) {
/*     */       try {
/* 568 */         this._buffer.destroy();
/* 569 */       } catch (Exception exception) {}
/*     */     }
/*     */ 
/*     */     
/* 573 */     this._cache.close();
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCClientSideRowSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */