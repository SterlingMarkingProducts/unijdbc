/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.util.TreeMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCFetchBufferCache
/*     */ {
/*     */   private TreeMap _bufferTree;
/*     */   private UniJDBCFetchBuffer _headerLRU;
/*     */   private int _totalBuffers;
/*     */   private int _totalRows;
/*     */   private long _totalMemoryUsed;
/*     */   private long _totalDiskUsed;
/*     */   private int _maxRows;
/*     */   private long _maxMemoryUsage;
/*     */   private long _maxDiskUsage;
/*     */   private File _mainDir;
/*  60 */   private final String PropMaxRows = "SCC_MAXROWS";
/*  61 */   private final String PropMaxMem = "SCC_MAXMEM";
/*  62 */   private final String PropMaxDisk = "SCC_MAXDISK";
/*  63 */   private final String PropTmpDir = "SCC_TMP";
/*     */ 
/*     */ 
/*     */   
/*     */   private UniJDBCFetchBuffer _tmpNode;
/*     */ 
/*     */   
/*     */   private boolean _deleted = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCFetchBufferCache(UniJDBCProperties paramUniJDBCProperties) throws Exception {
/*  75 */     initialize(paramUniJDBCProperties);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void finalize() {
/*  81 */     destroy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void destroy() {
/*  87 */     if (this._deleted) {
/*     */       return;
/*     */     }
/*  90 */     this._deleted = true;
/*     */     
/*  92 */     UniJDBCFetchBuffer uniJDBCFetchBuffer = this._headerLRU.getNext();
/*  93 */     while (uniJDBCFetchBuffer != this._headerLRU) {
/*     */       try {
/*  95 */         uniJDBCFetchBuffer.destroy();
/*  96 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*  99 */       uniJDBCFetchBuffer = uniJDBCFetchBuffer.getNext();
/*     */     } 
/*     */     
/*     */     try {
/* 103 */       if (this._mainDir != null) {
/* 104 */         this._mainDir.delete();
/*     */       }
/* 106 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/* 114 */     destroy();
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
/*     */   private void initialize(UniJDBCProperties paramUniJDBCProperties) throws Exception {
/* 131 */     this._headerLRU = new UniJDBCFetchBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 136 */     this._bufferTree = new TreeMap<>(this._headerLRU);
/*     */ 
/*     */ 
/*     */     
/* 140 */     this._tmpNode = new UniJDBCFetchBuffer();
/*     */     
/* 142 */     this._totalBuffers = 0;
/* 143 */     this._totalRows = 0;
/* 144 */     this._totalMemoryUsed = 0L;
/* 145 */     this._totalDiskUsed = 0L;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 150 */     this._maxRows = -1;
/* 151 */     String str = paramUniJDBCProperties.getProperty("SCC_MAXROWS");
/* 152 */     if (str != null && str.length() > 0) {
/*     */       try {
/* 154 */         this._maxRows = Integer.parseInt(str);
/* 155 */       } catch (NumberFormatException numberFormatException) {
/* 156 */         this._maxRows = -1;
/*     */       } 
/*     */     }
/*     */     
/* 160 */     this._maxMemoryUsage = -1L;
/* 161 */     str = paramUniJDBCProperties.getProperty("SCC_MAXMEM");
/* 162 */     if (str != null && str.length() > 0) {
/*     */       try {
/* 164 */         this._maxMemoryUsage = Long.parseLong(str) * 1024L;
/* 165 */       } catch (NumberFormatException numberFormatException) {
/* 166 */         this._maxMemoryUsage = -1L;
/*     */       } 
/*     */     }
/*     */     
/* 170 */     this._maxDiskUsage = -1L;
/* 171 */     str = paramUniJDBCProperties.getProperty("SCC_MAXDISK");
/* 172 */     if (str != null && str.length() > 0) {
/*     */       try {
/* 174 */         this._maxDiskUsage = Long.parseLong(str) * 1024L;
/* 175 */       } catch (NumberFormatException numberFormatException) {
/* 176 */         this._maxDiskUsage = -1L;
/*     */       } 
/*     */     }
/*     */     
/* 180 */     if (this._maxDiskUsage == 0L) {
/* 181 */       this._mainDir = null;
/*     */       
/*     */       return;
/*     */     } 
/* 185 */     File file1 = null;
/* 186 */     File file2 = null;
/*     */     
/* 188 */     str = paramUniJDBCProperties.getProperty("SCC_TMP");
/* 189 */     if (str != null && str.length() > 0) {
/* 190 */       file1 = new File(str);
/* 191 */       if (!file1.exists()) {
/* 192 */         throw new Exception("Unable locate '" + str + "'");
/*     */       }
/*     */     } 
/*     */     
/* 196 */     for (byte b = 0; b < 10; ) {
/*     */ 
/*     */ 
/*     */       
/* 200 */       if (file1 == null) {
/* 201 */         file2 = File.createTempFile("u2sc", ".sc");
/*     */       } else {
/* 203 */         file2 = File.createTempFile("u2sc", ".sc", file1);
/*     */       } 
/* 205 */       boolean bool = file2.delete();
/*     */       
/* 207 */       if (!bool) {
/* 208 */         throw new Exception("Unable to delete the temp-file for creating scrollable cursor dir.");
/*     */       }
/*     */       
/* 211 */       bool = file2.mkdir();
/* 212 */       if (!bool) {
/* 213 */         file2 = null;
/*     */         
/*     */         b++;
/*     */       } 
/*     */     } 
/*     */     
/* 219 */     if (file2 == null) {
/* 220 */       throw new Exception("Unable to create the temp-dir for the scrollable cursor.");
/*     */     }
/* 222 */     this._mainDir = file2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   File getFetchBufferTmpFile(int paramInt) {
/* 228 */     if (this._mainDir == null) {
/* 229 */       return null;
/*     */     }
/*     */     
/* 232 */     String str = paramInt + ".sb";
/*     */     
/* 234 */     return new File(this._mainDir, str);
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
/*     */   public synchronized UniJDBCFetchBuffer searchRow(int paramInt) {
/* 250 */     this._tmpNode.changeKey(paramInt, 1);
/*     */     
/* 252 */     return (UniJDBCFetchBuffer)this._bufferTree.get(this._tmpNode);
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
/*     */   public synchronized boolean update(UniJDBCFetchBuffer paramUniJDBCFetchBuffer) {
/*     */     UniJDBCFetchBuffer uniJDBCFetchBuffer;
/* 273 */     while ((uniJDBCFetchBuffer = (UniJDBCFetchBuffer)this._bufferTree.remove(paramUniJDBCFetchBuffer)) != null)
/*     */     {
/* 275 */       removeBufferFromLRU(uniJDBCFetchBuffer, true);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 282 */     int i = paramUniJDBCFetchBuffer.getRows();
/* 283 */     int j = paramUniJDBCFetchBuffer.getMemoryUsage();
/* 284 */     int k = paramUniJDBCFetchBuffer.getDiskUsage();
/*     */ 
/*     */ 
/*     */     
/* 288 */     while (this._maxRows > 0 && 
/* 289 */       i + this._totalRows > this._maxRows && 
/* 290 */       removeLastLRUBuffer());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 304 */     byte b = 0;
/*     */ 
/*     */     
/* 307 */     while (!b) {
/*     */       
/* 309 */       if (this._maxMemoryUsage < 0L) {
/*     */         
/* 311 */         b = 109;
/*     */         
/*     */         break;
/*     */       } 
/* 315 */       if (this._maxMemoryUsage > 0L)
/*     */       {
/* 317 */         if (j + this._totalMemoryUsed <= this._maxMemoryUsage) {
/* 318 */           b = 109;
/*     */           
/*     */           break;
/*     */         } 
/*     */       }
/* 323 */       if (this._maxDiskUsage < 0L) {
/*     */         
/* 325 */         b = 100;
/*     */         
/*     */         break;
/*     */       } 
/* 329 */       if (this._maxDiskUsage > 0L && 
/* 330 */         k + this._totalDiskUsed <= this._maxDiskUsage) {
/* 331 */         b = 100;
/*     */ 
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */ 
/*     */       
/* 339 */       if (!removeLastLRUBuffer()) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 344 */         b = 109;
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/* 352 */       if (b == 109) {
/* 353 */         paramUniJDBCFetchBuffer.load();
/*     */       } else {
/* 355 */         paramUniJDBCFetchBuffer.save();
/*     */       } 
/* 357 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 366 */     this._bufferTree.put(paramUniJDBCFetchBuffer, paramUniJDBCFetchBuffer);
/*     */ 
/*     */     
/* 369 */     this._headerLRU.linkNext(paramUniJDBCFetchBuffer);
/*     */ 
/*     */     
/* 372 */     this._totalRows += i;
/* 373 */     this._totalMemoryUsed += paramUniJDBCFetchBuffer.getMemoryUsed();
/* 374 */     this._totalDiskUsed += paramUniJDBCFetchBuffer.getDiskUsed();
/* 375 */     this._totalBuffers++;
/*     */     
/* 377 */     paramUniJDBCFetchBuffer.verify();
/* 378 */     verify(null);
/* 379 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void removeBufferFromLRU(UniJDBCFetchBuffer paramUniJDBCFetchBuffer, boolean paramBoolean) {
/* 388 */     int i = paramUniJDBCFetchBuffer.getRows();
/* 389 */     this._totalRows -= i;
/*     */     
/* 391 */     i = paramUniJDBCFetchBuffer.getMemoryUsed();
/* 392 */     this._totalMemoryUsed -= i;
/*     */     
/* 394 */     i = paramUniJDBCFetchBuffer.getDiskUsed();
/* 395 */     this._totalDiskUsed -= i;
/*     */     
/* 397 */     this._totalBuffers--;
/*     */ 
/*     */     
/* 400 */     paramUniJDBCFetchBuffer.removeFromChain();
/*     */     
/* 402 */     if (paramBoolean) {
/*     */       try {
/* 404 */         paramUniJDBCFetchBuffer.destroy();
/* 405 */       } catch (Exception exception) {}
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean removeLastLRUBuffer() {
/* 413 */     UniJDBCFetchBuffer uniJDBCFetchBuffer = this._headerLRU.getPrev();
/*     */     
/* 415 */     if (uniJDBCFetchBuffer == this._headerLRU) {
/* 416 */       return false;
/*     */     }
/*     */     
/* 419 */     return _removeBuffer(uniJDBCFetchBuffer, true);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean _removeBuffer(UniJDBCFetchBuffer paramUniJDBCFetchBuffer, boolean paramBoolean) {
/* 424 */     if (this._bufferTree.remove(paramUniJDBCFetchBuffer) == null) {
/* 425 */       return false;
/*     */     }
/*     */     
/* 428 */     removeBufferFromLRU(paramUniJDBCFetchBuffer, paramBoolean);
/*     */     
/* 430 */     return true;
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
/*     */   public boolean removeBuffer(UniJDBCFetchBuffer paramUniJDBCFetchBuffer) {
/* 449 */     return _removeBuffer(paramUniJDBCFetchBuffer, false);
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
/*     */   public int verify(StringBuffer paramStringBuffer) {
/* 464 */     int i = 0;
/* 465 */     byte b1 = 0;
/* 466 */     byte b2 = 0;
/* 467 */     byte b3 = 0;
/* 468 */     long l1 = 0L;
/* 469 */     long l2 = 0L;
/*     */     
/* 471 */     boolean bool = false;
/*     */     
/* 473 */     if (paramStringBuffer == null) {
/* 474 */       paramStringBuffer = new StringBuffer();
/* 475 */       bool = true;
/*     */     } 
/*     */     
/* 478 */     UniJDBCFetchBuffer uniJDBCFetchBuffer = this._headerLRU.getNext();
/* 479 */     while (uniJDBCFetchBuffer != this._headerLRU) {
/* 480 */       b1++;
/*     */       
/* 482 */       long l = uniJDBCFetchBuffer.getMemoryUsed();
/* 483 */       if (l != 0L) {
/* 484 */         b2++;
/* 485 */         l1 += l;
/*     */       } 
/*     */       
/* 488 */       l = uniJDBCFetchBuffer.getDiskUsed();
/* 489 */       if (l != 0L) {
/* 490 */         b3++;
/* 491 */         l2 += l;
/*     */       } 
/*     */       
/* 494 */       i += uniJDBCFetchBuffer.getRows();
/*     */ 
/*     */       
/* 497 */       uniJDBCFetchBuffer = uniJDBCFetchBuffer.getNext();
/*     */     } 
/*     */     
/* 500 */     byte b4 = 0;
/*     */     
/* 502 */     paramStringBuffer.append("cache-info:\n");
/*     */     
/* 504 */     paramStringBuffer.append("totalBuffers   :").append(this._totalBuffers)
/* 505 */       .append("(").append(b2).append("M+").append(b3).append("D)\n");
/* 506 */     if (b1 != this._totalBuffers) {
/* 507 */       paramStringBuffer.append("****wrong _totalBuffers vs totBufs:" + b1 + "\n");
/* 508 */       b4++;
/*     */     } 
/* 510 */     if (b1 != b2 + b3) {
/* 511 */       paramStringBuffer.append("****totBufs(" + b1 + ") != (" + b2 + "M + " + b3 + "D)\n");
/* 512 */       b4++;
/*     */     } 
/*     */     
/* 515 */     paramStringBuffer.append("totalRows      :").append(this._totalRows).append("\n");
/* 516 */     if (i != this._totalRows) {
/* 517 */       paramStringBuffer.append("****incorrect _totalRows vs totRows:" + i + "\n");
/* 518 */       b4++;
/*     */     } 
/* 520 */     if (this._maxRows > 0 && this._totalRows > this._maxRows) {
/* 521 */       paramStringBuffer.append("****MaxRows violation - _maxRows:" + this._maxRows + "\n");
/* 522 */       b4++;
/*     */     } 
/*     */     
/* 525 */     paramStringBuffer.append("totalMemoryUsed:").append(this._totalMemoryUsed).append("\n");
/* 526 */     if (l1 != this._totalMemoryUsed) {
/* 527 */       paramStringBuffer.append("****incorrect _totalMemoryUsed vs totMems:" + l1 + "\n");
/* 528 */       b4++;
/*     */     } 
/* 530 */     if (this._maxMemoryUsage >= 0L && this._totalMemoryUsed > this._maxMemoryUsage) {
/* 531 */       paramStringBuffer.append("****MaxMemoryUsage violation - _maxMemoryUsage:" + this._maxMemoryUsage + "\n");
/* 532 */       b4++;
/*     */     } 
/*     */     
/* 535 */     paramStringBuffer.append("totalDiskUsed  :").append(this._totalDiskUsed).append("\n");
/* 536 */     if (l2 != this._totalDiskUsed) {
/* 537 */       paramStringBuffer.append("****Incorrect _totalDiskUsed vs totDisk:" + l2 + "\n");
/* 538 */       b4++;
/*     */     } 
/* 540 */     if (this._maxDiskUsage >= 0L && this._totalDiskUsed > this._maxDiskUsage) {
/* 541 */       paramStringBuffer.append("****MaxDiskUsage violation - _maxDiskUsage:" + this._maxDiskUsage + "\n");
/* 542 */       b4++;
/*     */     } 
/*     */     
/* 545 */     if (bool && b4 != 0) {
/* 546 */       System.out.println(paramStringBuffer.toString());
/*     */     }
/*     */     
/* 549 */     return b4;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCFetchBufferCache.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */