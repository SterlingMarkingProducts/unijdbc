/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniContext;
/*     */ import asjava.uniclientlibs.UniString;
/*     */ import asjava.unirpc.UniRPCException;
/*     */ import asjava.unirpc.UniRPCPacket;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniSequentialFile
/*     */   extends UniBase
/*     */ {
/*     */   protected int uniFileHandle;
/*     */   private UniContext context;
/*     */   private String uniSeqFileName;
/*     */   private String uniRecordName;
/*     */   private UniString uniReturnString;
/*     */   private int uniReturnCode;
/*     */   private int uniCreateFlag;
/*     */   private int uniBlockSize;
/*     */   private int uniTimeout;
/*     */   private boolean isFileOpen;
/*     */   
/*     */   UniSequentialFile() throws UniSequentialFileException {
/*  44 */     throw new UniSequentialFileException(88889);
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
/*     */   UniSequentialFile(UniSession paramUniSession, Object paramObject1, Object paramObject2, boolean paramBoolean) throws UniSequentialFileException {
/*  56 */     this.context = new UniContext(paramUniSession);
/*     */     
/*  58 */     (new Object[5])[0] = paramObject1; (new Object[5])[1] = paramObject2; (new Object[5])[2] = 
/*  59 */       Boolean.valueOf(paramBoolean); (new Object[5])[3] = this.context; this; this.logger.finer("Enter: aFileName = {0}, aRecordID = {1}, aCreateFlag = {2}", new Object[] { null, null, null, null, "<init>" });
/*  60 */     UniJava.uniLog("Enter UniSequentialFile::UniSequentialFile( UniSession aSession, Object aFileName, Object aRecordID, boolean aCreateFlag )");
/*     */     
/*  62 */     synchronized (this) {
/*     */       
/*  64 */       if (paramUniSession == null) {
/*     */         
/*  66 */         UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(39120);
/*     */         
/*  68 */         String str = "UniSequentialFile::UniSequentialFile( UniSession aSession, Object aFileName, Object aRecordID, boolean aCreateFlag ) " + uniSequentialFileException.getMessage();
/*  69 */         UniJava.uniLog(str);
/*  70 */         throw uniSequentialFileException;
/*     */       } 
/*     */       
/*  73 */       this.uniParentSession = paramUniSession;
/*  74 */       this.uniConnection = paramUniSession.connection;
/*     */ 
/*     */       
/*  77 */       this.uniSeqFileName = paramObject1.toString();
/*  78 */       this.uniRecordName = paramObject2.toString();
/*  79 */       this.uniEncryptionType = this.uniParentSession.getDefaultEncryptionType();
/*  80 */       this.isFileOpen = false;
/*  81 */       this.uniTimeout = 0;
/*  82 */       this.uniBlockSize = 0;
/*  83 */       this.uniFileHandle = 0;
/*     */       
/*  85 */       if (paramBoolean) {
/*  86 */         this.uniCreateFlag = 1;
/*     */       } else {
/*  88 */         this.uniCreateFlag = 0;
/*     */       } 
/*     */       
/*  91 */       open();
/*  92 */       UniJava.uniLog("Exit UniSequentialFile::UniSequentialFile( UniSession aSession, Object aFileName, Object aRecordID, boolean aCreateFlag )");
/*     */     } 
/*     */     
/*  95 */     this; this.logger.finer("Exit", new Object[] { "<init>" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() throws UniSequentialFileException {
/* 106 */     this.logger.finer("Enter{0}", new Object[] { this.context, "close" });
/* 107 */     UniJava.uniLog("Enter UniSequentialFile::close()");
/*     */     
/* 109 */     synchronized (this) {
/*     */       
/* 111 */       checkEntryConditions(true);
/*     */ 
/*     */       
/*     */       try {
/* 115 */         this.outPacket.write(0, 6);
/* 116 */         this.outPacket.write(1, this.uniFileHandle);
/*     */         
/* 118 */         this.uniConnection.call(this.outPacket, this.inPacket);
/*     */         
/* 120 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 121 */         if (this.uniReturnCode == 0)
/*     */         {
/*     */           
/* 124 */           this.isFileOpen = false;
/* 125 */           this.uniParentSession = null;
/* 126 */           this.uniConnection = null;
/* 127 */           this.inPacket = null;
/* 128 */           this.outPacket = null;
/* 129 */           this.uniFileHandle = 0;
/*     */         }
/*     */         else
/*     */         {
/* 133 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 134 */           String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::close()";
/* 135 */           UniJava.uniLog(str);
/* 136 */           throw uniSequentialFileException;
/*     */         }
/*     */       
/* 139 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 142 */         UniJava.uniLog(uniRPCException.getMessage());
/* 143 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 147 */     UniJava.uniLog("Exit UniSequentialFile::close()");
/* 148 */     this.logger.finer("Exit", new Object[] { "close" });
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
/*     */   public void fileSeek(int paramInt1, int paramInt2) throws UniSequentialFileException {
/* 166 */     this.logger.finer("Enter: aRelPos = {0}, aOffset = {1}{2}", new Object[] { Integer.valueOf(paramInt1), Integer.valueOf(paramInt2), this.context, "fileSeek" });
/*     */     
/* 168 */     UniJava.uniLog("Enter UniSequentialFile::fileSeek( int aRelPos, int aOffset )");
/* 169 */     synchronized (this) {
/* 170 */       if (paramInt1 < 0 || paramInt1 > 2) {
/*     */         
/* 172 */         UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(14022);
/* 173 */         throw uniSequentialFileException;
/*     */       } 
/*     */ 
/*     */       
/* 177 */       checkEntryConditions(false);
/*     */ 
/*     */       
/*     */       try {
/* 181 */         this.outPacket.write(0, 47);
/* 182 */         this.outPacket.write(1, this.uniFileHandle);
/* 183 */         this.outPacket.write(2, paramInt2);
/* 184 */         this.outPacket.write(3, paramInt1);
/*     */         
/* 186 */         this.uniConnection.call(this.outPacket, this.inPacket);
/*     */         
/* 188 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 189 */         this.uniStatus = 0;
/* 190 */         if (this.uniReturnCode != 0)
/*     */         {
/* 192 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 193 */           String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::fileSeek( int aRelPos, int aOffset )";
/* 194 */           UniJava.uniLog(str);
/* 195 */           throw uniSequentialFileException;
/*     */         }
/*     */       
/* 198 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 201 */         UniJava.uniLog(uniRPCException.getMessage());
/* 202 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 206 */     UniJava.uniLog("Exit UniSequentialFile::fileSeek( int aRelPos, int aOffset )");
/* 207 */     this.logger.finer("Exit", new Object[] { "fileSeek" });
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
/*     */   public int getReadSize() {
/* 219 */     this.logger.finer("Enter", new Object[] { "getReadSize" });
/* 220 */     this.logger.finer("Exit blocksize = {0}", new Object[] { Integer.valueOf(this.uniBlockSize), "getReadSize" });
/* 221 */     return this.uniBlockSize;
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
/*     */   public int getTimeout() {
/* 233 */     this.logger.finer("Enter", new Object[] { "getTimeout" });
/* 234 */     this.logger.finer("Exit timeout = {0}", new Object[] { Integer.valueOf(this.uniTimeout), "getTimeout" });
/* 235 */     UniJava.uniLog("UniSequentialFile::Timeout property " + this.uniTimeout);
/* 236 */     return this.uniTimeout;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOpen() {
/* 247 */     this.logger.finer("Enter", new Object[] { "isOpen" });
/* 248 */     this.logger.finer("Exit isFileOpen = {0}", new Object[] { Boolean.valueOf(this.isFileOpen), "isOpen" });
/* 249 */     return this.isFileOpen;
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
/*     */   public void open() throws UniSequentialFileException {
/* 261 */     this.logger.finer("Enter: open seq file:{0}, recordID = {1}{2}", new Object[] { this.uniSeqFileName, this.uniRecordName, this.context, "open" });
/* 262 */     UniJava.uniLog("Enter UniSequentialFile::open()");
/* 263 */     synchronized (this) {
/*     */       
/* 265 */       checkEntryConditions(false);
/*     */ 
/*     */       
/*     */       try {
/* 269 */         this.inPacket = new UniRPCPacket(this.uniConnection);
/* 270 */         this.outPacket = new UniRPCPacket(this.uniConnection);
/*     */         
/* 272 */         this.outPacket.write(0, 35);
/* 273 */         this.outPacket.write(1, encode(this.uniSeqFileName));
/* 274 */         this.outPacket.write(2, encode(this.uniRecordName));
/* 275 */         this.outPacket.write(3, this.uniCreateFlag);
/*     */         
/* 277 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 279 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*     */ 
/*     */         
/* 282 */         if (this.uniReturnCode == 0)
/*     */         {
/* 284 */           this.uniStatus = this.inPacket.readInteger(1);
/* 285 */           this.uniFileHandle = this.inPacket.readInteger(2);
/* 286 */           this.isFileOpen = true;
/*     */         }
/*     */         else
/*     */         {
/* 290 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 291 */           String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::open()";
/* 292 */           UniJava.uniLog(str);
/* 293 */           throw uniSequentialFileException;
/*     */         }
/*     */       
/* 296 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 299 */         UniJava.uniLog(uniRPCException.getMessage());
/* 300 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 304 */     UniJava.uniLog("Exit UniSequentialFile::open()");
/* 305 */     this.logger.finer("Exit", new Object[] { "open" });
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
/*     */   public UniString readBlk() throws UniSequentialFileException {
/* 326 */     this.logger.finer("Enter", new Object[] { "readBlk" });
/* 327 */     this.logger.finest("read blocksize = {0} default block size = {1}{2}", new Object[] { Integer.valueOf(this.uniBlockSize), Integer.valueOf(8192), this.context, "readBlk" });
/* 328 */     UniJava.uniLog("Enter UniSequentialFile::readBlk()");
/*     */     
/* 330 */     synchronized (this) {
/*     */       
/* 332 */       checkEntryConditions(true);
/*     */ 
/*     */       
/*     */       try {
/* 336 */         this.outPacket.write(0, 38);
/* 337 */         this.outPacket.write(1, this.uniFileHandle);
/* 338 */         this.outPacket.write(2, (this.uniBlockSize != 0) ? this.uniBlockSize : 8192);
/*     */         
/* 340 */         UniString uniString = new UniString(this.uniParentSession);
/* 341 */         this.uniReturnString = null;
/*     */         
/* 343 */         while (this.uniStatus == 0) {
/*     */           
/* 345 */           this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */           
/* 347 */           this.uniReturnCode = this.inPacket.readInteger(0);
/*     */           
/* 349 */           if (this.uniReturnCode == 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 357 */             this.uniStatus = this.inPacket.readInteger(1);
/*     */ 
/*     */             
/* 360 */             if (this.uniBlockSize != 0) {
/*     */               
/* 362 */               this.uniReturnString = new UniString(this.uniParentSession, this.inPacket.readBytes(2));
/* 363 */               setReadSize(this.uniReturnString.length());
/* 364 */               this.logger.finer("Exit: get data size = {0}, data = {1}{2}", new Object[] { Integer.valueOf(this.uniReturnString.length()), this.uniReturnString, this.context, "readBlk" });
/* 365 */               UniJava.uniLog("UniSequentialFile::readBlk() " + this.uniReturnString.toString());
/* 366 */               UniJava.uniLog("Exit UniSequentialFile::readBlk()");
/* 367 */               return this.uniReturnString;
/*     */             } 
/*     */ 
/*     */ 
/*     */             
/* 372 */             uniString.append(this.inPacket.readBytes(2));
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/* 377 */           setReadSize(0);
/* 378 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 379 */           throw uniSequentialFileException;
/*     */         } 
/*     */         
/* 382 */         this.uniReturnString = uniString;
/* 383 */         setReadSize(this.uniReturnString.length());
/* 384 */         this.logger.finer("Exit: get data size = {0}, data = {1}{2}", new Object[] { Integer.valueOf(this.uniReturnString.length()), this.uniReturnString, this.context, "readBlk" });
/* 385 */         UniJava.uniLog("UniSequentialFile::readBlk() " + this.uniReturnString.toString());
/* 386 */         UniJava.uniLog("Exit UniSequentialFile::readBlk()");
/* 387 */         return this.uniReturnString;
/*     */       }
/* 389 */       catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 392 */         UniJava.uniLog(uniRPCException.getMessage());
/* 393 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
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
/*     */   public UniString readLine() throws UniSequentialFileException {
/* 414 */     this.logger.finer("Enter", new Object[] { "readLine" });
/*     */     
/* 416 */     UniJava.uniLog("Enter UniSequentialFile::readLine()");
/* 417 */     synchronized (this) {
/*     */       
/* 419 */       checkEntryConditions(true);
/*     */ 
/*     */       
/*     */       try {
/* 423 */         this.outPacket.write(0, 41);
/* 424 */         this.outPacket.write(1, this.uniFileHandle);
/*     */         
/* 426 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 428 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*     */ 
/*     */         
/* 431 */         if (this.uniReturnCode == 0) {
/*     */           
/* 433 */           this.uniStatus = this.inPacket.readInteger(1);
/* 434 */           this.uniReturnString = new UniString(this.uniParentSession, this.inPacket.readBytes(2));
/* 435 */           this.logger.finer("Exit: get a line = {0}{1}", new Object[] { this.uniReturnString, this.context, "readLine" });
/*     */           
/* 437 */           UniJava.uniLog("UniSequentialFile::readLine() " + this.uniReturnString.toString());
/* 438 */           UniJava.uniLog("Exit UniSequentialFile::readLine()");
/* 439 */           return this.uniReturnString;
/*     */         } 
/*     */ 
/*     */         
/* 443 */         this.uniStatus = 0;
/* 444 */         UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 445 */         String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::readLine()";
/* 446 */         UniJava.uniLog(str);
/* 447 */         throw uniSequentialFileException;
/*     */ 
/*     */       
/*     */       }
/* 451 */       catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 454 */         UniJava.uniLog(uniRPCException.getMessage());
/* 455 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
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
/*     */   public void setReadSize(int paramInt) {
/* 469 */     this.logger.finer("Enter: block size = {0}", new Object[] { Integer.valueOf(paramInt), "setReadSize" });
/* 470 */     synchronized (this) {
/*     */       
/* 472 */       if (paramInt < 0) {
/* 473 */         paramInt = 0;
/*     */       }
/* 475 */       this.uniBlockSize = paramInt;
/*     */     } 
/* 477 */     this.logger.finer("Exit", new Object[] { "setReadSize" });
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
/*     */   public void setTimeout(int paramInt) throws UniSequentialFileException {
/* 490 */     this.logger.finer("Enter: aTimeOut = {0}", new Object[] { Integer.valueOf(paramInt), "setTimeout" });
/*     */     
/* 492 */     UniJava.uniLog("Enter UniSequentialFile::setTimeout( int aTimeOut )");
/* 493 */     synchronized (this) {
/*     */       
/* 495 */       checkEntryConditions(true);
/*     */ 
/*     */       
/* 498 */       if (paramInt < 0) {
/* 499 */         paramInt = 0;
/*     */       }
/* 501 */       this.uniTimeout = paramInt;
/*     */ 
/*     */       
/*     */       try {
/* 505 */         this.outPacket.write(0, 55);
/* 506 */         this.outPacket.write(1, this.uniFileHandle);
/* 507 */         this.outPacket.write(2, this.uniTimeout);
/*     */         
/* 509 */         this.uniConnection.call(this.outPacket, this.inPacket);
/*     */         
/* 511 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 512 */         if (this.uniReturnCode != 0)
/*     */         {
/* 514 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 515 */           String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::setTimeout( int aTimeOut )";
/*     */           
/* 517 */           UniJava.uniLog(str);
/* 518 */           throw uniSequentialFileException;
/*     */         }
/*     */       
/* 521 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 524 */         UniJava.uniLog(uniRPCException.getMessage());
/* 525 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 529 */     UniJava.uniLog("Exit UniSequentialFile::setTimeout()");
/* 530 */     this.logger.finer("Exit", new Object[] { "setTimeout" });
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
/*     */   public void writeBlk(Object paramObject) throws UniSequentialFileException {
/* 542 */     this.logger.finer("Enter: aString = {0}{1}", new Object[] { paramObject, this.context, "writeBlk" });
/* 543 */     UniJava.uniLog("Enter UniSequentialFile::writeBlk( Object aString )");
/*     */     
/* 545 */     synchronized (this) {
/*     */       
/* 547 */       checkEntryConditions(true);
/*     */ 
/*     */       
/*     */       try {
/* 551 */         this.outPacket.write(0, 62);
/* 552 */         this.outPacket.write(1, this.uniFileHandle);
/* 553 */         if (UniString.class.isInstance(paramObject)) {
/* 554 */           this.outPacket.write(2, ((UniString)paramObject).getBytes());
/*     */         } else {
/* 556 */           this.outPacket.write(2, encode(paramObject.toString()));
/*     */         } 
/* 558 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 560 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 561 */         if (this.uniReturnCode == 0)
/*     */         {
/* 563 */           this.uniStatus = this.inPacket.readInteger(1);
/*     */         }
/*     */         else
/*     */         {
/* 567 */           this.uniStatus = 0;
/* 568 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 569 */           String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::writeBlk( Object aString )";
/*     */           
/* 571 */           UniJava.uniLog(str);
/* 572 */           throw uniSequentialFileException;
/*     */         }
/*     */       
/* 575 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 578 */         UniJava.uniLog(uniRPCException.getMessage());
/* 579 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/* 582 */     this.logger.finer("Exit", new Object[] { "writeBlk" });
/* 583 */     UniJava.uniLog("Exit UniSequentialFile::writeBlk( Object aString )");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeEOF() throws UniSequentialFileException {
/* 594 */     this.logger.finer("Enter", new Object[] { "writeEOF" });
/* 595 */     UniJava.uniLog("Enter UniSequentialFile::writeEOF()");
/*     */     
/* 597 */     synchronized (this) {
/*     */       
/* 599 */       checkEntryConditions(true);
/*     */ 
/*     */       
/*     */       try {
/* 603 */         this.outPacket.write(0, 60);
/* 604 */         this.outPacket.write(1, this.uniFileHandle);
/*     */         
/* 606 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 608 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 609 */         if (this.uniReturnCode != 0)
/*     */         {
/* 611 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 612 */           String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::writeEOF()";
/*     */           
/* 614 */           UniJava.uniLog(str);
/* 615 */           throw uniSequentialFileException;
/*     */         }
/*     */       
/* 618 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 621 */         UniJava.uniLog(uniRPCException.getMessage());
/* 622 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 626 */     this.logger.finer("Exit", new Object[] { "writeEOF" });
/* 627 */     UniJava.uniLog("Exit UniSequentialFile::writeEOF()");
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
/*     */   public void writeLine(Object paramObject) throws UniSequentialFileException {
/* 639 */     this.logger.finer("Enter: aString  = {0}{1}", new Object[] { paramObject, "writeLine" });
/* 640 */     UniJava.uniLog("Enter UniSequentialFile::writeLine( Object aString )");
/*     */     
/* 642 */     synchronized (this) {
/*     */       
/* 644 */       checkEntryConditions(true);
/*     */ 
/*     */       
/*     */       try {
/* 648 */         this.outPacket.write(0, 64);
/* 649 */         this.outPacket.write(1, this.uniFileHandle);
/* 650 */         if (UniString.class.isInstance(paramObject)) {
/* 651 */           this.outPacket.write(2, ((UniString)paramObject).getBytes());
/*     */         } else {
/* 653 */           this.outPacket.write(2, encode(paramObject.toString()));
/*     */         } 
/* 655 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 657 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 658 */         if (this.uniReturnCode == 0)
/*     */         {
/* 660 */           this.uniStatus = this.inPacket.readInteger(1);
/*     */         }
/*     */         else
/*     */         {
/* 664 */           this.uniStatus = 0;
/* 665 */           UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(this.uniReturnCode);
/* 666 */           String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::writeLine( Object aString )";
/*     */           
/* 668 */           UniJava.uniLog(str);
/* 669 */           throw uniSequentialFileException;
/*     */         }
/*     */       
/* 672 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 675 */         UniJava.uniLog(uniRPCException.getMessage());
/* 676 */         throw new UniSequentialFileException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/* 679 */     this.logger.finer("Exit", new Object[] { "writeLine" });
/* 680 */     UniJava.uniLog("Exit UniSequentialFile::writeLine( Object aString )");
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
/*     */   private void checkEntryConditions(boolean paramBoolean) throws UniSequentialFileException {
/* 694 */     if (!isOpen())
/*     */     {
/*     */       
/* 697 */       if (paramBoolean) {
/*     */         
/* 699 */         String str1 = this.uniSeqFileName + ":" + this.uniRecordName;
/* 700 */         this.uniStatus = -1;
/* 701 */         UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(45000, str1);
/* 702 */         String str2 = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::checkEntryConditions()";
/* 703 */         UniJava.uniLog(str2);
/* 704 */         throw uniSequentialFileException;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 709 */     if (isCommandActive()) {
/*     */       
/* 711 */       UniSequentialFileException uniSequentialFileException = new UniSequentialFileException(30114);
/* 712 */       String str = uniSequentialFileException.getMessage() + " Source: " + uniSequentialFileException.getCause() + " Method: UniSequentialFile::checkEntryConditions()";
/* 713 */       UniJava.uniLog(str);
/* 714 */       throw uniSequentialFileException;
/*     */     } 
/*     */ 
/*     */     
/* 718 */     this.uniStatus = 0;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniSequentialFile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */