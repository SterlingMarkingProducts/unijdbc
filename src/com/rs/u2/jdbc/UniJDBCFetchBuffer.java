/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.ObjectInputStream;
/*     */ import java.io.ObjectOutputStream;
/*     */ import java.util.Comparator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCFetchBuffer
/*     */   implements Comparator
/*     */ {
/*     */   private UniJDBCFetchBufferCache _cache;
/*     */   private int _startRow;
/*     */   private int _rows;
/*     */   private byte[] _headerBuffer;
/*     */   private byte[] _dataBuffer;
/*     */   private boolean _isLastBuffer;
/*     */   private int _fetchID;
/*     */   private File _diskStorage;
/*     */   private int _resourceSize;
/*     */   private UniJDBCFetchBuffer _prev;
/*     */   private UniJDBCFetchBuffer _next;
/*     */   private boolean _swappedIn;
/*     */   
/*     */   UniJDBCFetchBuffer() {
/*  76 */     this._prev = this._next = this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniJDBCFetchBuffer(int paramInt1, int paramInt2) {
/*  84 */     this._prev = this._next = this;
/*  85 */     this._startRow = paramInt1;
/*  86 */     this._rows = paramInt2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniJDBCFetchBuffer(UniJDBCFetchBufferCache paramUniJDBCFetchBufferCache, int paramInt1, int paramInt2, int paramInt3, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
/*  94 */     initialize(paramUniJDBCFetchBufferCache, paramInt1, paramInt2, paramInt3, paramArrayOfbyte1, paramArrayOfbyte2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initialize(UniJDBCFetchBufferCache paramUniJDBCFetchBufferCache, int paramInt1, int paramInt2, int paramInt3, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
/* 101 */     this._prev = this._next = this;
/* 102 */     this._cache = paramUniJDBCFetchBufferCache;
/* 103 */     this._fetchID = paramInt1;
/* 104 */     this._startRow = paramInt2;
/* 105 */     this._rows = paramInt3;
/* 106 */     this._headerBuffer = paramArrayOfbyte1;
/* 107 */     this._dataBuffer = paramArrayOfbyte2;
/* 108 */     this._diskStorage = null;
/*     */     
/* 110 */     this._resourceSize = this._headerBuffer.length + this._dataBuffer.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniJDBCFetchBuffer(int paramInt, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
/* 117 */     initialize(null, 0, 0, paramInt, paramArrayOfbyte1, paramArrayOfbyte2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   synchronized void updateInfo(UniJDBCFetchBufferCache paramUniJDBCFetchBufferCache, int paramInt1, int paramInt2) {
/* 123 */     this._cache = paramUniJDBCFetchBufferCache;
/* 124 */     this._fetchID = paramInt1;
/* 125 */     this._startRow = paramInt2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   synchronized void changeKey(int paramInt1, int paramInt2) {
/* 134 */     this._startRow = paramInt1;
/* 135 */     this._rows = paramInt2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean contains(int paramInt) {
/* 141 */     if (paramInt >= this._startRow && paramInt < this._startRow + this._rows) {
/* 142 */       return true;
/*     */     }
/* 144 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized int getNextCursorStartRow() {
/* 150 */     return this._startRow + this._rows;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean isLast() {
/* 156 */     return this._isLastBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void setIsLast(boolean paramBoolean) {
/* 161 */     this._isLastBuffer = paramBoolean;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void preAccessHandling() throws Exception {
/* 167 */     this._swappedIn = readIntoMemory();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void postAccessHandling() throws Exception {
/* 174 */     if (this._swappedIn) {
/* 175 */       this._headerBuffer = this._dataBuffer = null;
/* 176 */       this._swappedIn = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void retrieveRow(UniJDBCProtocol paramUniJDBCProtocol, int paramInt) {
/* 183 */     paramUniJDBCProtocol.setRowData(this._headerBuffer, this._dataBuffer, paramInt - this._startRow);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniJDBCFetchBuffer getNext() {
/* 194 */     return this._next;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   UniJDBCFetchBuffer getPrev() {
/* 200 */     return this._prev;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getRows() {
/* 208 */     return this._rows;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getMemoryUsage() {
/* 216 */     return this._resourceSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getMemoryUsed() {
/* 224 */     if (this._diskStorage == null) {
/* 225 */       return this._resourceSize;
/*     */     }
/* 227 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getDiskUsage() {
/* 235 */     return this._resourceSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getDiskUsed() {
/* 243 */     if (this._diskStorage != null) {
/* 244 */       return this._resourceSize;
/*     */     }
/* 246 */     return 0;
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
/*     */   public synchronized void save() throws Exception {
/* 258 */     if (this._diskStorage != null) {
/*     */       return;
/*     */     }
/*     */     
/* 262 */     File file = this._cache.getFetchBufferTmpFile(this._fetchID);
/* 263 */     if (file == null) {
/*     */       return;
/*     */     }
/*     */     
/* 267 */     boolean bool = file.createNewFile();
/* 268 */     if (!bool) {
/* 269 */       throw new Exception("Unable to create storage-file for fetch-buffer-ID:" + this._fetchID);
/*     */     }
/*     */     
/*     */     try {
/* 273 */       FileOutputStream fileOutputStream = new FileOutputStream(file);
/* 274 */       ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
/*     */       
/* 276 */       DiskFetchBuffer diskFetchBuffer = new DiskFetchBuffer();
/* 277 */       diskFetchBuffer.mHeader = this._headerBuffer;
/* 278 */       diskFetchBuffer.mData = this._dataBuffer;
/*     */       
/* 280 */       objectOutputStream.writeObject(diskFetchBuffer);
/*     */       
/* 282 */       objectOutputStream.flush();
/* 283 */       objectOutputStream.close();
/*     */       
/* 285 */       this._headerBuffer = null;
/* 286 */       this._dataBuffer = null;
/*     */     }
/* 288 */     catch (IOException iOException) {
/* 289 */       file.delete();
/* 290 */       throw iOException;
/*     */     } 
/*     */     
/* 293 */     this._diskStorage = file;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean load() throws Exception {
/* 304 */     if (this._diskStorage == null) {
/* 305 */       return false;
/*     */     }
/*     */     
/*     */     try {
/* 309 */       FileInputStream fileInputStream = new FileInputStream(this._diskStorage);
/* 310 */       ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
/*     */       
/* 312 */       DiskFetchBuffer diskFetchBuffer = (DiskFetchBuffer)objectInputStream.readObject();
/*     */       
/* 314 */       objectInputStream.close();
/*     */       
/* 316 */       this._diskStorage.delete();
/*     */       
/* 318 */       this._diskStorage = null;
/* 319 */       this._headerBuffer = diskFetchBuffer.mHeader;
/* 320 */       this._dataBuffer = diskFetchBuffer.mData;
/* 321 */     } catch (IOException iOException) {
/* 322 */       throw iOException;
/*     */     } 
/*     */     
/* 325 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean readIntoMemory() throws Exception {
/* 331 */     if (this._headerBuffer != null && this._dataBuffer != null) {
/* 332 */       return false;
/*     */     }
/*     */     try {
/* 335 */       FileInputStream fileInputStream = new FileInputStream(this._diskStorage);
/* 336 */       ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
/*     */       
/* 338 */       DiskFetchBuffer diskFetchBuffer = (DiskFetchBuffer)objectInputStream.readObject();
/*     */       
/* 340 */       objectInputStream.close();
/*     */       
/* 342 */       this._headerBuffer = diskFetchBuffer.mHeader;
/* 343 */       this._dataBuffer = diskFetchBuffer.mData;
/* 344 */     } catch (IOException iOException) {
/* 345 */       throw iOException;
/*     */     } 
/* 347 */     return true;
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
/*     */   public synchronized void destroy() throws Exception {
/* 362 */     this._headerBuffer = null;
/* 363 */     this._dataBuffer = null;
/*     */     
/* 365 */     if (this._diskStorage != null) {
/* 366 */       this._diskStorage.delete();
/* 367 */       this._diskStorage = null;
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
/*     */ 
/*     */   
/*     */   public int compare(Object paramObject1, Object paramObject2) {
/* 387 */     UniJDBCFetchBuffer uniJDBCFetchBuffer1 = (UniJDBCFetchBuffer)paramObject1;
/* 388 */     UniJDBCFetchBuffer uniJDBCFetchBuffer2 = (UniJDBCFetchBuffer)paramObject2;
/*     */     
/* 390 */     int i = uniJDBCFetchBuffer1._startRow;
/* 391 */     int j = uniJDBCFetchBuffer1._startRow + uniJDBCFetchBuffer1._rows - 1;
/*     */     
/* 393 */     int k = uniJDBCFetchBuffer2._startRow;
/* 394 */     int m = uniJDBCFetchBuffer2._startRow + uniJDBCFetchBuffer2._rows - 1;
/*     */     
/* 396 */     if (i > m) {
/* 397 */       return 1;
/*     */     }
/* 399 */     if (k > j) {
/* 400 */       return -1;
/*     */     }
/*     */ 
/*     */     
/* 404 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equal(Object paramObject) {
/* 413 */     if (compare(this, paramObject) == 0) {
/* 414 */       return true;
/*     */     }
/* 416 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void linkNext(UniJDBCFetchBuffer paramUniJDBCFetchBuffer) {
/* 425 */     paramUniJDBCFetchBuffer._next = this._next;
/* 426 */     paramUniJDBCFetchBuffer._prev = this;
/*     */     
/* 428 */     this._next._prev = paramUniJDBCFetchBuffer;
/* 429 */     this._next = paramUniJDBCFetchBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void linkPrev(UniJDBCFetchBuffer paramUniJDBCFetchBuffer) {
/* 438 */     this._prev.linkNext(paramUniJDBCFetchBuffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeFromChain() {
/* 445 */     UniJDBCFetchBuffer uniJDBCFetchBuffer1 = this._prev;
/* 446 */     UniJDBCFetchBuffer uniJDBCFetchBuffer2 = this._next;
/*     */     
/* 448 */     uniJDBCFetchBuffer1._next = uniJDBCFetchBuffer2;
/* 449 */     uniJDBCFetchBuffer2._prev = uniJDBCFetchBuffer1;
/*     */     
/* 451 */     this._prev = this._next = this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 460 */     StringBuffer stringBuffer = new StringBuffer();
/*     */     
/* 462 */     stringBuffer.append("cache=").append(this._cache);
/*     */     
/* 464 */     stringBuffer.append(",fbid=" + this._fetchID);
/* 465 */     stringBuffer.append(",startRow=" + this._startRow);
/* 466 */     stringBuffer.append(",rows=" + this._rows);
/* 467 */     stringBuffer.append(",size=" + this._resourceSize);
/* 468 */     stringBuffer.append(",where=" + ((this._diskStorage == null) ? "memory" : "disk"));
/*     */     
/* 470 */     return stringBuffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   void verify() {
/* 475 */     if ((this._headerBuffer == null || this._dataBuffer == null) && this._diskStorage == null)
/* 476 */       System.out.println("Error:" + toString()); 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCFetchBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */