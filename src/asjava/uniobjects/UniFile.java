/*      */ package asjava.uniobjects;
/*      */ 
/*      */ import asjava.uniclientlibs.UniByteArrayTokenizer;
/*      */ import asjava.uniclientlibs.UniContext;
/*      */ import asjava.uniclientlibs.UniDataSet;
/*      */ import asjava.uniclientlibs.UniDynArray;
/*      */ import asjava.uniclientlibs.UniException;
/*      */ import asjava.uniclientlibs.UniRecord;
/*      */ import asjava.uniclientlibs.UniString;
/*      */ import asjava.uniclientlibs.UniStringException;
/*      */ import asjava.unirpc.UniRPCException;
/*      */ import asjava.unirpc.UniRPCPacket;
/*      */ import java.util.logging.Level;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UniFile
/*      */   extends UniBase
/*      */ {
/*      */   public UniFile() throws UniFileException {
/*   69 */     throw new UniFileException(88889);
/*      */   }
/*      */ 
/*      */   
/*      */   public UniFile(UniSession paramUniSession, Object paramObject, int paramInt) throws UniFileException {
/*   74 */     this.context = new UniContext(paramUniSession);
/*   75 */     UniJava.uniLog("Enter UniFile::UniFile(UniSession aSession, Object aFileName, int aDictFlag)");
/*   76 */     (new Object[4])[0] = paramObject; (new Object[4])[1] = Integer.valueOf(paramInt); (new Object[4])[2] = this.context; this; this.logger.log(Level.FINER, "Enter: aFileName = {0}, flag = {1}{2}", new Object[] { null, null, null, "<init>" });
/*   77 */     synchronized (this) {
/*   78 */       if (paramUniSession == null) {
/*      */         
/*   80 */         UniFileException uniFileException = new UniFileException(39120);
/*      */         
/*   82 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + "Method: UniFile(UniSession aSession, Object aFileName, int aDictFlag)";
/*      */         
/*   84 */         UniJava.uniLog(str);
/*   85 */         throw uniFileException;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*   90 */       if (paramObject == null || paramObject.toString().equals("")) {
/*   91 */         UniFileException uniFileException = new UniFileException(30112);
/*   92 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + "Method: UniFile(UniSession aSession, Object aFileName, int aDictFlag)";
/*      */         
/*   94 */         UniJava.uniLog(str);
/*   95 */         throw uniFileException;
/*      */       } 
/*      */ 
/*      */       
/*   99 */       this.uniParentSession = paramUniSession;
/*  100 */       this.uniConnection = this.uniParentSession.connection;
/*  101 */       this.inPacket = null;
/*  102 */       this.outPacket = null;
/*      */       
/*  104 */       this.uniFileName = new UniString(this.uniParentSession, paramObject.toString());
/*  105 */       this.uniDictFlag = paramInt;
/*      */ 
/*      */ 
/*      */       
/*  109 */       this.uniLockCount = 0;
/*  110 */       this.isFileOpen = false;
/*      */ 
/*      */ 
/*      */       
/*  114 */       setBlockingStrategy(this.uniParentSession.getDefaultBlockingStrategy());
/*  115 */       setLockStrategy(this.uniParentSession.getDefaultLockStrategy());
/*  116 */       setReleaseStrategy(this.uniParentSession.getDefaultReleaseStrategy());
/*  117 */       setEncryptionType(this.uniParentSession.getDefaultEncryptionType());
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  122 */       open();
/*  123 */       UniJava.uniLog("Exit UniFile::UniFile(UniSession aSession, Object aFileName, int aDictFlag)");
/*  124 */       (new Object[2])[0] = this.context; this; this.logger.finer("Exit{0}", new Object[] { null, "<init>" });
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearFile() throws UniFileException {
/*  139 */     UniJava.uniLog("Enter UniFile::clearFile():" + this.uniFileName);
/*  140 */     this.logger.finer("Enter {0}", new Object[] { this.context, "clearFile" });
/*  141 */     this.logger.log(Level.INFO, "begin clear file {0}{1}", new Object[] { this.uniFileName, this.context, "clearFile" });
/*      */     
/*  143 */     synchronized (this) {
/*      */       
/*  145 */       checkEntryConditions(true, false);
/*      */       
/*      */       try {
/*  148 */         this.outPacket.write(0, 3);
/*  149 */         this.outPacket.write(1, this.uniFileHandle);
/*      */         
/*  151 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */         
/*  153 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */ 
/*      */         
/*  156 */         if (this.uniReturnCode != 0) {
/*  157 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/*  158 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::clearFile()";
/*  159 */           UniJava.uniLog(str);
/*  160 */           throw uniFileException;
/*      */         } 
/*  162 */       } catch (UniException uniException) {
/*      */         
/*  164 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/*  165 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::clearFile()";
/*  166 */         UniJava.uniLog(str);
/*  167 */         throw uniFileException;
/*      */       } 
/*      */     } 
/*      */     
/*  171 */     UniJava.uniLog("Exit UniFile::clearFile(): " + this.uniFileName);
/*  172 */     this.logger.finer("Exit {0}", new Object[] { this.context, "clearFile" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void close() throws UniFileException {
/*  183 */     UniJava.uniLog("Enter UniFile::close():" + this.uniFileName);
/*  184 */     this.logger.log(Level.INFO, "Enter: Begin to close file:{0}{1}", new Object[] { this.uniFileName, this.context, "close" });
/*      */     
/*  186 */     synchronized (this) {
/*      */ 
/*      */       
/*  189 */       checkEntryConditions(false, false);
/*      */       
/*      */       try {
/*  192 */         this.outPacket.write(0, 5);
/*  193 */         this.outPacket.write(1, this.uniFileHandle);
/*      */         
/*  195 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/*  198 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*  199 */         this.uniLockCount = 0;
/*  200 */         this.isFileOpen = false;
/*      */ 
/*      */         
/*  203 */         if (this.uniReturnCode != 0) {
/*  204 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/*  205 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::close()";
/*  206 */           UniJava.uniLog(str);
/*  207 */           throw uniFileException;
/*      */         } 
/*  209 */       } catch (UniRPCException uniRPCException) {
/*  210 */         UniJava.uniLog(uniRPCException.getMessage());
/*      */         
/*  212 */         throw new UniFileException(uniRPCException.getErrorCode());
/*      */       } 
/*      */     } 
/*  215 */     UniJava.uniLog("Exit UniFile::close():" + this.uniFileName);
/*  216 */     this.logger.finer("Exit {0}", new Object[] { this.context, "close" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void deleteRecord() throws UniFileException {
/*  227 */     UniJava.uniLog("Enter UniFile::deleteRecord()");
/*      */     
/*  229 */     this.logger.finer("Enter{0}", new Object[] { this.context, "deleteRecord" });
/*  230 */     this.logger.log(Level.INFO, "Begin to delete record id = {0}{1}", new Object[] { this.uniRecordID, this.context, "deleteRecord" });
/*      */     
/*  232 */     synchronized (this) {
/*      */ 
/*      */       
/*  235 */       checkEntryConditions(true, true);
/*      */       
/*      */       try {
/*  238 */         this.outPacket.write(0, 14);
/*  239 */         this.outPacket.write(1, this.uniFileHandle);
/*  240 */         this.outPacket.write(2, getDeleteLock());
/*  241 */         this.outPacket.write(3, this.uniRecordID.getBytes());
/*      */         
/*  243 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */         
/*  245 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */         
/*  247 */         if (this.uniReturnCode != 0) {
/*      */           
/*  249 */           this.uniStatus = this.inPacket.readInteger(1);
/*  250 */           throw new UniFileException(this.uniReturnCode);
/*      */         } 
/*  252 */         this.uniStatus = 0;
/*      */       }
/*  254 */       catch (UniException uniException) {
/*  255 */         String str = uniException.getMessage() + " Source: " + uniException.getCause() + " Method: UniFile::deleteRecord()";
/*  256 */         UniJava.uniLog(str);
/*      */         
/*  258 */         throw new UniFileException(uniException.getErrorCode());
/*      */       } 
/*      */     } 
/*  261 */     UniJava.uniLog("Exit UniFile::deleteRecord()");
/*  262 */     this.logger.finer("Exit{0}", new Object[] { this.context, "deleteRecord" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet deleteRecord(UniDataSet paramUniDataSet) throws UniFileException {
/*  278 */     this.logger.finer("Enter{0}", new Object[] { this.context, "deleteRecord" });
/*  279 */     UniJava.uniLog("Enter UniFile::deleteRecord(UniDataSet aDataSet)");
/*  280 */     synchronized (this) {
/*      */ 
/*      */       
/*  283 */       checkEntryConditions(true, false);
/*      */       
/*  285 */       UniDataSet uniDataSet = fileAction(79, paramUniDataSet, (Object)null, 
/*  286 */           getReadLock());
/*      */       
/*  288 */       this.logger.finer("Exit{0}", new Object[] { this.context, "deleteRecord" });
/*  289 */       UniJava.uniLog("Exit UniFile::deleteRecord(UniDataSet aDataSet)");
/*  290 */       return uniDataSet;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void deleteRecord(Object paramObject) throws UniFileException {
/*  304 */     this.logger.log(Level.FINER, "Enter: RecordIDObj = {0}{1}", new Object[] { paramObject, this.context, "deleteRecord" });
/*  305 */     UniJava.uniLog("Enter UniFile::deleteRecord(Object aRecordIDObj)");
/*  306 */     synchronized (this) {
/*  307 */       setRecordID(paramObject);
/*  308 */       deleteRecord();
/*      */     } 
/*      */     
/*  311 */     UniJava.uniLog("Exit UniFile::deleteRecord(Object aRecordIDObj)");
/*  312 */     this.logger.finer("Exit{0}", new Object[] { this.context, "deleteRecord" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDynArray getAkInfo(Object paramObject) throws UniFileException {
/*  344 */     this.logger.log(Level.FINER, "Enter: akNameObj = {0}{1}", new Object[] { paramObject, this.context, "getAkInfo" });
/*  345 */     UniJava.uniLog("Enter UniFile::getAkInfo(Object akNameObj)");
/*  346 */     synchronized (this) {
/*      */       
/*  348 */       checkEntryConditions(true, false);
/*      */       
/*  350 */       String str = paramObject.toString();
/*      */       
/*      */       try {
/*  353 */         this.outPacket.write(0, 27);
/*  354 */         this.outPacket.write(1, this.uniFileHandle);
/*  355 */         this.outPacket.write(2, str.length());
/*  356 */         this.outPacket.writeChars(3, encode(str.toString()));
/*      */         
/*  358 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */         
/*  360 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*  361 */         if (this.uniReturnCode != 0) {
/*  362 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/*  363 */           String str1 = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniJava::getAkInfo(Object akNameObj)";
/*  364 */           UniJava.uniLog(str1);
/*  365 */           throw uniFileException;
/*      */         } 
/*  367 */         this.uniStatus = 0;
/*  368 */         this
/*  369 */           .uniRecord = new UniString(this.uniParentSession, this.inPacket.readBytes(1));
/*  370 */         return new UniDynArray(this.uniRecord);
/*      */       }
/*  372 */       catch (UniException uniException) {
/*      */         
/*  374 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/*  375 */         String str1 = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniJava::getAkInfo(Object akNameObj)";
/*  376 */         UniJava.uniLog(str1);
/*  377 */         throw uniFileException;
/*      */       } finally {
/*  379 */         UniJava.uniLog("Exit UniFile::getAkInfo(Object akNameObj)");
/*  380 */         this.logger.finer("Exit{0}", new Object[] { this.context, "getAkInfo" });
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getBlockingStrategy() {
/*  402 */     return this.uniBlockingStrategy;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getFileName() {
/*  413 */     return this.uniFileName.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getFileType() {
/*  424 */     return this.uniFileType;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLockStrategy() {
/*  443 */     return this.uniLockStrategy;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString getRecord() {
/*  459 */     return this.uniRecord;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getRecordID() {
/*  475 */     return this.uniRecordID.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getReleaseStrategy() {
/*  499 */     return this.uniReleaseStrategy;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOpen() {
/*  511 */     return this.isFileOpen;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRecordLocked() throws UniFileException {
/*  524 */     UniJava.uniLog("Enter UniFile::isRecordLocked()");
/*  525 */     this.logger.finer("Enter{0}", new Object[] { this.context, "isRecordLocked" });
/*      */     
/*  527 */     synchronized (this) {
/*  528 */       int i = 0;
/*      */ 
/*      */       
/*  531 */       checkEntryConditions(true, true);
/*      */       
/*      */       try {
/*  534 */         this.outPacket.write(0, 44);
/*  535 */         this.outPacket.write(1, this.uniFileHandle);
/*  536 */         this.outPacket.write(2, this.uniRecordID.getBytes());
/*      */         
/*  538 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/*  541 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */ 
/*      */         
/*  544 */         if (this.uniReturnCode != 0) {
/*  545 */           throw new UniFileException(this.uniReturnCode);
/*      */         }
/*  547 */         i = this.inPacket.readInteger(1);
/*  548 */         this.uniStatus = this.inPacket.readInteger(2);
/*      */ 
/*      */         
/*  551 */         if (i == 0) {
/*      */           
/*  553 */           this.logger.finest("lock status is false{0}", new Object[] { this.context, "isRecordLocked" });
/*  554 */           UniJava.uniLog("Exit UniFile::isRecordLocked() lock status is false");
/*  555 */           return false;
/*      */         } 
/*      */ 
/*      */         
/*  559 */         UniJava.uniLog("Exit UniFile::isRecordLocked() lock status is true");
/*  560 */         this.logger.finest("lock status is true{0}", new Object[] { this.context, "isRecordLocked" });
/*  561 */         return true;
/*      */       }
/*  563 */       catch (UniException uniException) {
/*      */         
/*  565 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/*  566 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::isRecordLocked()";
/*  567 */         UniJava.uniLog(str);
/*  568 */         throw uniFileException;
/*      */       }
/*      */       finally {
/*      */         
/*  572 */         this.logger.finer("Exit{0}", new Object[] { this.context, "isRecordLocked" });
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRecordLocked(Object paramObject) throws UniFileException {
/*  589 */     synchronized (this) {
/*  590 */       setRecordID(paramObject);
/*  591 */       return isRecordLocked();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString iType(Object paramObject1, Object paramObject2) throws UniFileException {
/*  610 */     UniJava.uniLog("Enter UniFile::iType(Object aRecordIDObj, Object aITypeIDObj) " + this.uniFileName);
/*  611 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj = {0} aITypeIDObj = {1} for file:{2}{3}", new Object[] { paramObject1, paramObject2, this.uniFileName, this.context, "iType" });
/*      */     
/*  613 */     synchronized (this) {
/*  614 */       String str = paramObject1.toString();
/*  615 */       UniString uniString = new UniString(this.uniParentSession, paramObject2.toString());
/*      */ 
/*      */       
/*  618 */       setRecordID(paramObject1);
/*  619 */       checkEntryConditions(true, true);
/*      */       
/*      */       try {
/*  622 */         this.outPacket.write(0, 29);
/*  623 */         this.outPacket.write(1, this.uniFileName.getBytes());
/*  624 */         this.outPacket.write(2, this.uniRecordID.getBytes());
/*  625 */         this.outPacket.write(3, uniString.getBytes());
/*      */         
/*  627 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */         
/*  629 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */         
/*  631 */         if (this.uniReturnCode != 0) {
/*  632 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/*  633 */           String str1 = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::iType(Object aRecordIDObj, Object aITypeIDObj)";
/*      */           
/*  635 */           UniJava.uniLog(str1);
/*  636 */           throw uniFileException;
/*      */         } 
/*      */         
/*  639 */         UniString uniString1 = new UniString(this.uniParentSession, this.inPacket.readBytes(1));
/*  640 */         this.logger.log(Level.FINER, "Get iType = {0}{1}", new Object[] { uniString1, this.context, "iType" });
/*  641 */         UniJava.uniLog("UniFile::iType(Object aRecordIDObj, Object aITypeIDObj) " + uniString1.toString());
/*  642 */         UniJava.uniLog("Exit UniFile::iType(Object aRecordIDObj, Object aITypeIDObj)");
/*  643 */         return uniString1;
/*      */       
/*      */       }
/*  646 */       catch (UniException uniException) {
/*  647 */         String str1 = uniException.getMessage() + this.uniFileName;
/*  648 */         UniJava.uniLog(str1);
/*      */         
/*  650 */         throw new UniFileException(uniException.getErrorCode());
/*      */       }
/*      */       finally {
/*      */         
/*  654 */         this.logger.finer("Exit{0}", new Object[] { this.context, "iType" });
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void lockFile() throws UniFileException {
/*  668 */     this.logger.finer("Enter{0}", new Object[] { this.context, "lockFile" });
/*  669 */     this.logger.log(Level.INFO, "Begin to lock file:{0}{1}", new Object[] { this.uniFileName, this.context, "lockFile" });
/*  670 */     UniJava.uniLog("Enter UniFile::lockFile()");
/*  671 */     synchronized (this) {
/*      */       
/*  673 */       checkEntryConditions(true, false);
/*      */       
/*      */       try {
/*  676 */         this.outPacket.write(0, 20);
/*  677 */         this.outPacket.write(1, this.uniFileHandle);
/*      */         
/*  679 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */         
/*  681 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*      */         
/*  683 */         if (this.uniReturnCode != 0) {
/*  684 */           this.uniStatus = this.inPacket.readInteger(1);
/*  685 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/*  686 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::lockFile()";
/*  687 */           UniJava.uniLog(str);
/*  688 */           throw uniFileException;
/*      */         } 
/*  690 */       } catch (UniException uniException) {
/*      */         
/*  692 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/*  693 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::lockFile()";
/*  694 */         UniJava.uniLog(str);
/*  695 */         throw uniFileException;
/*      */       } finally {
/*      */         
/*  698 */         UniJava.uniLog("Exit UniFile::lockFile()");
/*  699 */         this.logger.finer("Exit{0}", new Object[] { this.context, "lockFile" });
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void lockRecord(int paramInt) throws UniFileException {
/*  720 */     UniJava.uniLog("Enter UniFile::lockRecord(int aLockFlag)");
/*  721 */     this.logger.log(Level.INFO, "Enter: aLockFalg = {0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "lockRecord" });
/*  722 */     synchronized (this) {
/*      */       
/*  724 */       if (paramInt == 0) {
/*      */         
/*  726 */         this.logger.warning("Try to lock a record with UVT_NO_LOCKS flag, nothing is done{0}", new Object[] { this.context, "lockRecord" });
/*  727 */         UniJava.uniLog("Exit UniFile::lockRecord(int aLockFlag)");
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  732 */       checkEntryConditions(true, true);
/*      */       
/*  734 */       this.uniLockFlag = 2;
/*      */       
/*  736 */       if (paramInt == 2) {
/*  737 */         this.uniLockFlag = 4;
/*      */       }
/*  739 */       if (this.uniBlockingStrategy == 1) {
/*  740 */         this.uniLockFlag++;
/*      */       }
/*      */       try {
/*  743 */         this.outPacket.write(0, 43);
/*  744 */         this.outPacket.write(1, this.uniFileHandle);
/*  745 */         this.outPacket.write(2, this.uniLockFlag);
/*  746 */         this.outPacket.write(3, this.uniRecordID.getBytes());
/*      */         
/*  748 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/*  751 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*  752 */         if (this.uniReturnCode != 0) {
/*  753 */           this.uniStatus = this.inPacket.readInteger(1);
/*  754 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/*  755 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::lockRecord(int aLockFlag)";
/*  756 */           UniJava.uniLog(str);
/*  757 */           throw uniFileException;
/*      */         } 
/*  759 */       } catch (UniException uniException) {
/*      */         
/*  761 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/*  762 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::lockRecord(int aLockFlag)";
/*  763 */         UniJava.uniLog(str);
/*  764 */         throw uniFileException;
/*      */       } 
/*      */     } 
/*      */     
/*  768 */     this.logger.finer("Exit{0}", new Object[] { this.context, "lockRecord" });
/*  769 */     UniJava.uniLog("Exit UniFile::lockRecord(int aLockFlag)");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void lockRecord(Object paramObject, int paramInt) throws UniFileException {
/*  790 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj = {0}, aLockFlag = {1}{2}", new Object[] { paramObject, Integer.valueOf(paramInt), this.context, "lockRecord" });
/*      */     
/*  792 */     UniJava.uniLog("Enter UniFile::lockRecord(Object aRecordIDObj, int aLockFlag)");
/*  793 */     synchronized (this) {
/*  794 */       setRecordID(paramObject);
/*  795 */       lockRecord(paramInt);
/*      */     } 
/*      */     
/*  798 */     UniJava.uniLog("Exit UniFile::lockRecord(Object aRecordIDObj, int aLockFlag)");
/*  799 */     this.logger.finer("Exit", new Object[] { "lockRecord" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet lockRecord(UniDataSet paramUniDataSet, int paramInt) throws UniFileException {
/*  822 */     this.logger.finer("Enter{0}", new Object[] { this.context, "lockRecord" });
/*  823 */     UniJava.uniLog("Enter UniFile::lockRecord(UniDataSet aDataSet, int aLockFlag)");
/*      */     
/*  825 */     synchronized (this) {
/*      */       
/*  827 */       checkEntryConditions(true, false);
/*      */       
/*  829 */       this.uniLockFlag = 2;
/*      */       
/*  831 */       if (paramInt == 2) {
/*  832 */         this.uniLockFlag = 4;
/*      */       }
/*  834 */       if (this.uniBlockingStrategy == 1) {
/*  835 */         this.uniLockFlag++;
/*      */       }
/*  837 */       UniDataSet uniDataSet = fileAction(83, paramUniDataSet, (Object)null, this.uniLockFlag);
/*      */ 
/*      */       
/*  840 */       this.logger.finer("Exit", new Object[] { "lockRecord" });
/*  841 */       UniJava.uniLog("Exit UniFile::lockRecord(UniDataSet aDataSet, int aLockFlag)");
/*      */       
/*  843 */       return uniDataSet;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void open() throws UniFileException {
/*  857 */     this.logger.log(Level.INFO, "Enter: Begin to open file:{0}{1}", new Object[] { this.uniFileName, this.context, "open" });
/*      */     
/*  859 */     UniJava.uniLog("Enter UniFile::open(): " + this.uniFileName);
/*  860 */     synchronized (this) {
/*      */       
/*  862 */       checkEntryConditions(false, false);
/*      */       
/*      */       try {
/*  865 */         if (this.outPacket == null) {
/*  866 */           this.outPacket = new UniRPCPacket(this.uniConnection);
/*  867 */           this.inPacket = new UniRPCPacket(this.uniConnection);
/*      */         } 
/*      */         
/*  870 */         this.outPacket.write(0, 34);
/*  871 */         this.outPacket.write(1, this.uniDictFlag);
/*  872 */         this.outPacket.write(2, this.uniFileName.getBytes());
/*  873 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/*  876 */         this.uniStatus = 0;
/*  877 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*  878 */         if (this.uniReturnCode == 0) {
/*  879 */           this.uniStatus = this.inPacket.readInteger(1);
/*  880 */           this.uniFileHandle = this.inPacket.readInteger(2);
/*  881 */           this.uniFileType = this.uniStatus;
/*  882 */           this.isFileOpen = true;
/*      */         } else {
/*  884 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/*  885 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::open()";
/*  886 */           UniJava.uniLog(str);
/*  887 */           throw uniFileException;
/*      */         } 
/*  889 */       } catch (UniException uniException) {
/*      */         
/*  891 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode(), this.uniFileName.toString());
/*  892 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::open()";
/*  893 */         UniJava.uniLog(str);
/*  894 */         throw uniFileException;
/*      */       } 
/*      */     } 
/*      */     
/*  898 */     UniJava.uniLog("Exit UniFile::open(): " + this.uniFileName);
/*  899 */     this.logger.finer("Exit", new Object[] { "open" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString read() throws UniFileException {
/*  914 */     this.logger.finer("Enter {0}", new Object[] { this.context, "read" });
/*  915 */     this.logger.log(Level.INFO, "Enter: read file {0} recordId = {1}{2}", new Object[] { this.uniFileName, this.uniRecordID, this.context, "read" });
/*      */     
/*  917 */     UniJava.uniLog("Enter UniFile::read()");
/*  918 */     synchronized (this) {
/*      */       
/*  920 */       checkEntryConditions(true, true);
/*      */       
/*  922 */       this.uniRecord = null;
/*      */       
/*      */       try {
/*  925 */         this.outPacket.write(0, 37);
/*  926 */         this.outPacket.write(1, this.uniFileHandle);
/*  927 */         this.outPacket.write(2, getReadLock());
/*  928 */         this.outPacket.write(3, this.uniRecordID.getBytes());
/*      */         
/*  930 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/*  933 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*  934 */         this.uniStatus = this.inPacket.readInteger(1);
/*      */ 
/*      */         
/*  937 */         if (this.uniReturnCode == 0) {
/*  938 */           this
/*  939 */             .uniRecord = new UniString(this.uniParentSession, this.inPacket.readBytes(2));
/*  940 */           Lock();
/*  941 */           doReadRelease();
/*      */         } else {
/*  943 */           String str1; UniFileException uniFileException2; String str3; switch (this.uniReturnCode) {
/*      */             
/*      */             case 14005:
/*  946 */               switch (this.uniStatus)
/*      */               { case 1:
/*  948 */                   str1 = new String("A bad partitioning algorithm exists for this file");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  966 */                   uniFileException2 = new UniFileException(str1, 14005);
/*  967 */                   str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::read()";
/*  968 */                   UniJava.uniLog(str3);
/*  969 */                   throw uniFileException2;case 2: str1 = new String("No such part file"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::read()"; UniJava.uniLog(str3); throw uniFileException2;case 3: str1 = new String("Record ID contains unmappable NLS characters"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::read()"; UniJava.uniLog(str3); throw uniFileException2;case 4: str1 = new String("Record data contains unmappable NLS characters"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::read()"; UniJava.uniLog(str3); throw uniFileException2; }  str1 = new String("An IO Error has occured"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::read()"; UniJava.uniLog(str3); throw uniFileException2;
/*      */           } 
/*      */ 
/*      */           
/*  973 */           UniFileException uniFileException1 = new UniFileException(this.uniReturnCode);
/*  974 */           String str2 = uniFileException1.getMessage() + " Source: " + uniFileException1.getCause() + " Method: UniFile::read()";
/*  975 */           UniJava.uniLog(str2);
/*  976 */           throw uniFileException1;
/*      */         } 
/*      */ 
/*      */         
/*  980 */         return this.uniRecord;
/*  981 */       } catch (UniException uniException) {
/*      */         
/*  983 */         String str = uniException.getMessage() + this.uniFileName;
/*  984 */         UniJava.uniLog(str);
/*  985 */         throw new UniFileException(uniException.getErrorCode());
/*      */       } finally {
/*      */         
/*  988 */         this.logger.finer("Exit", new Object[] { "read" });
/*  989 */         UniJava.uniLog("Exit UniFile::read()");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet read(UniDataSet paramUniDataSet) throws UniFileException {
/* 1008 */     this.logger.finer("Enter{0}", new Object[] { this.context, "read" });
/* 1009 */     synchronized (this) {
/*      */       
/* 1011 */       checkEntryConditions(true, false);
/*      */       
/* 1013 */       this.logger.finer("Exit", new Object[] { "read" });
/* 1014 */       return fileAction(76, paramUniDataSet, (Object)null, 
/* 1015 */           getReadLock());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString read(Object paramObject) throws UniFileException {
/* 1032 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj{0}{1}", new Object[] { paramObject, this.context, "read" });
/* 1033 */     synchronized (this) {
/* 1034 */       setRecordID(paramObject);
/* 1035 */       this.logger.finer("Exit", new Object[] { "read" });
/* 1036 */       return read();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString read(Object paramObject, int paramInt) throws UniFileException {
/* 1059 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj = {0}, aLockFlag = {1}{2}", new Object[] { paramObject, Integer.valueOf(paramInt), this.context, "read" });
/* 1060 */     synchronized (this) {
/* 1061 */       this.uniLockFlag = paramInt;
/* 1062 */       this.logger.finer("Exit", new Object[] { "read" });
/* 1063 */       return read(paramObject);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString readField(Object paramObject, int paramInt) throws UniFileException {
/* 1085 */     UniJava.uniLog("Enter UniFile::readField(Object aRecordIDObj, int aFieldNumber)");
/* 1086 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj = {0}, aFieldNumber = {1}{2}", new Object[] { paramObject, Integer.valueOf(paramInt), this.context, "readField" });
/*      */     
/* 1088 */     synchronized (this) {
/* 1089 */       setRecordID(paramObject);
/*      */ 
/*      */       
/* 1092 */       checkEntryConditions(true, false);
/*      */       
/* 1094 */       this.uniRecord = null;
/*      */       
/*      */       try {
/* 1097 */         this.outPacket.write(0, 42);
/* 1098 */         this.outPacket.write(1, this.uniFileHandle);
/* 1099 */         this.outPacket.write(2, getReadLock());
/* 1100 */         this.outPacket.write(3, paramInt);
/* 1101 */         this.outPacket.write(4, this.uniRecordID.getBytes());
/*      */         
/* 1103 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/* 1106 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 1107 */         this.uniStatus = this.inPacket.readInteger(1);
/* 1108 */         if (this.uniReturnCode == 0) {
/* 1109 */           Lock();
/* 1110 */           doReadRelease();
/* 1111 */           this
/* 1112 */             .uniRecord = new UniString(this.uniParentSession, this.inPacket.readBytes(2));
/*      */         } else {
/*      */           String str1; UniFileException uniFileException2; String str3;
/* 1115 */           switch (this.uniReturnCode) {
/*      */             
/*      */             case 14005:
/* 1118 */               switch (this.uniStatus)
/*      */               { case 1:
/* 1120 */                   str1 = new String("A bad partitioning algorithm exists for this file");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/* 1138 */                   uniFileException2 = new UniFileException(str1, 14005);
/* 1139 */                   str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::readField(Object aRecordIDObj, int aFieldNumber)";
/*      */                   
/* 1141 */                   UniJava.uniLog(str3);
/* 1142 */                   throw uniFileException2;case 2: str1 = new String("No such part file"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::readField(Object aRecordIDObj, int aFieldNumber)"; UniJava.uniLog(str3); throw uniFileException2;case 3: str1 = new String("Record ID contains unmappable NLS characters"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::readField(Object aRecordIDObj, int aFieldNumber)"; UniJava.uniLog(str3); throw uniFileException2;case 4: str1 = new String("Record data contains unmappable NLS characters"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::readField(Object aRecordIDObj, int aFieldNumber)"; UniJava.uniLog(str3); throw uniFileException2; }  str1 = new String("An IO Error has occured"); uniFileException2 = new UniFileException(str1, 14005); str3 = uniFileException2.getMessage() + " Source: " + uniFileException2.getCause() + " Method: UniFile::readField(Object aRecordIDObj, int aFieldNumber)"; UniJava.uniLog(str3); throw uniFileException2;
/*      */           } 
/*      */ 
/*      */           
/* 1146 */           UniFileException uniFileException1 = new UniFileException(this.uniReturnCode);
/* 1147 */           String str2 = uniFileException1.getMessage() + " Source: " + uniFileException1.getCause() + " Method: UniFile::readField(Object aRecordIDObj, int aFieldNumber)";
/*      */           
/* 1149 */           UniJava.uniLog(str2);
/* 1150 */           throw uniFileException1;
/*      */         } 
/*      */ 
/*      */         
/* 1154 */         UniJava.uniLog("UniFile::readField(Object aRecordIDObj, int aFieldNumber) " + this.uniRecord.toString());
/* 1155 */         UniJava.uniLog("Exit UniFile::readField(Object aRecordIDObj, int aFieldNumber)");
/* 1156 */         this.logger.log(Level.FINEST, "record = {0}{1}", new Object[] { this.uniRecord, this.context, "readField" });
/* 1157 */         return this.uniRecord;
/* 1158 */       } catch (UniException uniException) {
/*      */         
/* 1160 */         String str = uniException.getMessage() + this.uniFileName;
/* 1161 */         UniJava.uniLog(str);
/* 1162 */         throw new UniFileException(uniException.getErrorCode());
/*      */       } finally {
/*      */         
/* 1165 */         this.logger.finer("Exit", new Object[] { "readField" });
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString readField(Object paramObject, int paramInt1, int paramInt2) throws UniFileException {
/* 1191 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj = {0}, aFieldNumber = {1}, aLockFlag={2}{3}", new Object[] { paramObject, Integer.valueOf(paramInt1), Integer.valueOf(paramInt2), this.context, "readField" });
/*      */     
/* 1193 */     synchronized (this) {
/* 1194 */       this.uniLockFlag = paramInt2;
/* 1195 */       this.logger.finer("Exit", new Object[] { "readField" });
/* 1196 */       return readField(paramObject, paramInt1);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet readField(UniDataSet paramUniDataSet, int paramInt) throws UniFileException {
/* 1214 */     this.logger.log(Level.FINER, "Enter: aRowSet = {0}, aFieldNumber = {1}{2}", new Object[] { paramUniDataSet, Integer.valueOf(paramInt), this.context, "readField" });
/* 1215 */     UniDataSet uniDataSet = null;
/* 1216 */     synchronized (this) {
/*      */       
/* 1218 */       checkEntryConditions(true, false);
/*      */       
/* 1220 */       Integer integer = new Integer(paramInt);
/* 1221 */       String str = integer.toString();
/*      */       
/* 1223 */       uniDataSet = fileAction(77, paramUniDataSet, str, 
/* 1224 */           getReadLock());
/*      */     } 
/*      */     
/* 1227 */     this.logger.log(Level.FINER, "Exit: dataset = {0}{1}", new Object[] { uniDataSet, this.context, "readField" });
/* 1228 */     return uniDataSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet readField(UniDataSet paramUniDataSet, Object paramObject) throws UniFileException {
/* 1245 */     this.logger.log(Level.FINER, "Enter: aRowSet = {0}, aFieldNumber = {1}{2}", new Object[] { paramUniDataSet, paramObject, this.context, "readField" });
/* 1246 */     UniDataSet uniDataSet = null;
/*      */     
/* 1248 */     synchronized (this) {
/*      */       
/* 1250 */       checkEntryConditions(true, false);
/*      */       
/* 1252 */       String str = paramObject.toString();
/*      */       
/* 1254 */       uniDataSet = fileAction(77, paramUniDataSet, str, 
/* 1255 */           getReadLock());
/*      */     } 
/* 1257 */     this.logger.log(Level.FINER, "Exit: dataset = {0}{1}", new Object[] { uniDataSet, this.context, "readField" });
/* 1258 */     return uniDataSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString readNamedField(Object paramObject) throws UniFileException {
/* 1278 */     this.logger.log(Level.FINER, "Enter: aFieldNameObj = {0}{1}", new Object[] { paramObject, this.context, "readNamedField" });
/* 1279 */     UniString uniString = readNamedField(this.uniRecordID, paramObject);
/* 1280 */     this.logger.finer("Exit", new Object[] { "readNamedField" });
/* 1281 */     return uniString;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString readNamedField(Object paramObject1, Object paramObject2) throws UniFileException {
/* 1301 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj = {0}, aFieldNameObj = {1}{2}", new Object[] { paramObject1, paramObject2, this.context, "readNamedField" });
/*      */     
/* 1303 */     UniJava.uniLog("Enter UniFile::readNamedField(Object aRecordIDObj, Object aFieldNameObj)");
/* 1304 */     UniDynArray uniDynArray = null;
/* 1305 */     synchronized (this) {
/* 1306 */       checkEntryConditions(true, false);
/* 1307 */       UniDataSet uniDataSet1 = new UniDataSet(this.uniParentSession);
/* 1308 */       uniDataSet1.insert(paramObject1);
/*      */       
/* 1310 */       UniDataSet uniDataSet2 = readNamedField(uniDataSet1, paramObject2);
/* 1311 */       UniJava.uniLog("UniFile::readNamedField(Object aRecordIDObj, Object aFieldNameObj) " + uniDataSet2.getUniRecord(0).toString());
/* 1312 */       UniJava.uniLog("Exit UniFile::readNamedField(Object aRecordIDObj, Object aFieldNameObj)");
/*      */       
/* 1314 */       this.logger.log(Level.FINEST, "get unirecord = {0}{1}", new Object[] { uniDataSet2.getUniRecord(0), this.context, "readNamedField" });
/* 1315 */       uniDynArray = uniDataSet2.getUniRecord(0).getRecord();
/*      */     } 
/*      */     
/* 1318 */     this.logger.log(Level.FINER, "Exit: fieldData = {0}{1}", new Object[] { uniDynArray, this.context, "readNamedField" });
/* 1319 */     return (UniString)uniDynArray;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet readNamedField(UniDataSet paramUniDataSet, Object paramObject) throws UniFileException {
/* 1338 */     this.logger.log(Level.FINER, "Enter: aRowSet = {0}, aFieldNameObj = {1}{2}", new Object[] { paramUniDataSet, paramObject, this.context, "readNamedField" });
/* 1339 */     UniDataSet uniDataSet = null;
/*      */     
/* 1341 */     synchronized (this) {
/*      */       
/* 1343 */       checkEntryConditions(true, false);
/*      */       
/* 1345 */       uniDataSet = fileAction(78, paramUniDataSet, paramObject, 
/* 1346 */           getReadLock());
/*      */     } 
/*      */     
/* 1349 */     this.logger.log(Level.FINER, "Exit: field data= {0}{1}", new Object[] { uniDataSet, this.context, "readNamedField" });
/*      */     
/* 1351 */     return uniDataSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBlockingStrategy(int paramInt) throws UniFileException {
/* 1366 */     this.logger.log(Level.FINER, "Enter: aBlock={0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "setBlockingStrategy" });
/*      */     
/* 1368 */     if (paramInt < 1 || paramInt > 2) {
/*      */       
/* 1370 */       UniFileException uniFileException = new UniFileException("Blocking strategy must be either UniObjectsTokens.UVT_WAIT_LOCKED(1) or UniObjectsTokens.UVT_RETURN_LOCKED(2)", 14022);
/*      */ 
/*      */       
/* 1373 */       String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Property: int BlockingStrategy";
/* 1374 */       UniJava.uniLog(str);
/* 1375 */       throw uniFileException;
/*      */     } 
/* 1377 */     this.uniBlockingStrategy = paramInt;
/*      */     
/* 1379 */     this.logger.finer("Exit", new Object[] { "setBlockingStrategy" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFileName(Object paramObject) {
/* 1391 */     this.logger.log(Level.FINER, "Enter: aFileNameObj={0}{1}", new Object[] { paramObject, this.context, "setFileName" });
/* 1392 */     this.uniFileName = new UniString(this.uniParentSession, paramObject.toString());
/* 1393 */     this.logger.finer("Exit", new Object[] { "setFileName" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLockStrategy(int paramInt) throws UniFileException {
/* 1408 */     this.logger.log(Level.FINER, "Enter: aLock={0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "setLockStrategy" });
/*      */     
/* 1410 */     if (paramInt < 0 || paramInt > 2) {
/*      */       
/* 1412 */       UniFileException uniFileException = new UniFileException("Locking strategy must be either UniObjectsTokens.UVT_NO_LOCKS(0), UniObjectsTokens.UVT_EXCLUSIVE_UPDATE(1) or UniObjectsTokens.UVT_SHARED_READ(2)", 14022);
/*      */ 
/*      */       
/* 1415 */       String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Property: int LockStrategy";
/* 1416 */       UniJava.uniLog(str);
/* 1417 */       throw uniFileException;
/*      */     } 
/*      */     
/* 1420 */     this.uniLockStrategy = paramInt;
/*      */     
/* 1422 */     this.logger.finer("Exit", new Object[] { "setLockStrategy" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setRecord(Object paramObject) {
/* 1436 */     this.logger.log(Level.FINER, "Enter: aStringObj={0}{1}", new Object[] { paramObject, this.context, "setRecord" });
/*      */     
/* 1438 */     if (UniString.class.isInstance(paramObject)) {
/* 1439 */       this.uniRecord = new UniString((UniString)paramObject);
/*      */     } else {
/* 1441 */       this.uniRecord = new UniString(this.uniParentSession, paramObject);
/*      */     } 
/* 1443 */     this.logger.finer("Exit", new Object[] { "setRecord" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setRecordID(Object paramObject) throws UniFileException {
/* 1458 */     this.logger.log(Level.FINER, "Enter: aStringObj={0}{1}", new Object[] { paramObject, this.context, "setRecordID" });
/* 1459 */     this.uniRecordID = new UniString(this.uniParentSession, paramObject.toString());
/* 1460 */     this.logger.finer("Exit", new Object[] { "setRecordID" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setReleaseStrategy(int paramInt) throws UniFileException {
/* 1473 */     this.logger.log(Level.FINER, "Enter: aRelease={0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "setReleaseStrategy" });
/*      */     
/* 1475 */     if (paramInt < 0 || paramInt > 15) {
/* 1476 */       UniFileException uniFileException = new UniFileException("UniFile.setReleaseStrategy() failed:  Strategy eitherWRITE_RELEASE (1), READ_RELEASE (2), EXPLICIT_RELEASE (4) or CHANGE_RELEASE (8)", 14022);
/*      */ 
/*      */ 
/*      */       
/* 1480 */       String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Property: int ReleaseStrategy";
/* 1481 */       UniJava.uniLog(str);
/* 1482 */       throw uniFileException;
/*      */     } 
/* 1484 */     this.uniReleaseStrategy = paramInt;
/*      */     
/* 1486 */     this.logger.finer("Exit", new Object[] { "setReleaseStrategy" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unlockFile() throws UniFileException {
/* 1498 */     this.logger.finer("Enter{0}", new Object[] { this.context, "unlockFile" });
/*      */     
/* 1500 */     UniJava.uniLog("Enter UniFile::unlockFile()");
/* 1501 */     synchronized (this) {
/*      */       
/* 1503 */       checkEntryConditions(true, false);
/*      */       
/*      */       try {
/* 1506 */         this.outPacket.write(0, 21);
/* 1507 */         this.outPacket.write(1, this.uniFileHandle);
/*      */         
/* 1509 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */         
/* 1511 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 1512 */         if (this.uniReturnCode != 0) {
/* 1513 */           this.uniStatus = this.inPacket.readInteger(1);
/* 1514 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/* 1515 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::unlockFile()";
/* 1516 */           UniJava.uniLog(str);
/* 1517 */           throw uniFileException;
/*      */         } 
/* 1519 */       } catch (UniException uniException) {
/*      */         
/* 1521 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/* 1522 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::unlockFile()";
/* 1523 */         UniJava.uniLog(str);
/* 1524 */         throw uniFileException;
/*      */       } 
/*      */     } 
/*      */     
/* 1528 */     UniJava.uniLog("Exit UniFile::unlockFile()");
/* 1529 */     this.logger.finer("Exit", new Object[] { "unlockFile" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unlockRecord() throws UniFileException {
/* 1541 */     this.logger.finer("Enter{0}", new Object[] { this.context, "unlockRecord" });
/* 1542 */     UniJava.uniLog("Enter UniFile::unlockRecord()");
/* 1543 */     synchronized (this) {
/*      */       
/* 1545 */       checkEntryConditions(true, true);
/*      */       
/* 1547 */       this.logger.log(Level.FINEST, "unlock recordId = {0}{1}", new Object[] { this.uniRecordID, this.context, "unlockRecord" });
/*      */       
/* 1549 */       releaseLock(this.uniRecordID, 0);
/*      */     } 
/* 1551 */     this.logger.finer("Exit", new Object[] { "unlockRecord" });
/* 1552 */     UniJava.uniLog("Exit UniFile::unlockRecord()");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unlockRecord(UniDataSet paramUniDataSet) throws UniFileException {
/* 1567 */     this.logger.log(Level.FINER, "Enter: dataset = {0}{1} ", new Object[] { paramUniDataSet, this.context, "unlockRecord" });
/*      */     
/* 1569 */     UniJava.uniLog("Enter UniFile::unlockRecord(UniDataSet aDataSet)");
/* 1570 */     synchronized (this) {
/*      */       
/* 1572 */       checkEntryConditions(true, false);
/*      */       
/* 1574 */       fileAction(84, paramUniDataSet, (Object)null, 0);
/*      */     } 
/*      */     
/* 1577 */     UniJava.uniLog("Exit UniFile::unlockRecord(UniDataSet aDataSet)");
/* 1578 */     this.logger.finer("Exit", new Object[] { "unlockRecord" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unlockRecord(Object paramObject) throws UniFileException {
/* 1593 */     this.logger.log(Level.FINER, "Enter: aRecordIDObj = {0}{1} ", new Object[] { paramObject, this.context, "unlockRecord" });
/* 1594 */     synchronized (this) {
/* 1595 */       setRecordID(paramObject);
/* 1596 */       unlockRecord();
/*      */     } 
/* 1598 */     this.logger.finer("Exit", new Object[] { "unlockRecord" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write() throws UniFileException {
/* 1616 */     this.logger.finer("Enter{0}", new Object[] { this.context, "write" });
/*      */     
/* 1618 */     UniJava.uniLog("Enter UniFile::write()");
/* 1619 */     synchronized (this) {
/*      */       
/* 1621 */       checkEntryConditions(true, true);
/*      */       
/* 1623 */       this.logger.log(Level.INFO, "Begin to write recordID = {0} record = {1}{2}", new Object[] { this.uniRecordID, this.uniRecord, this.context, "write" });
/*      */       
/*      */       try {
/* 1626 */         this.outPacket.write(0, 61);
/* 1627 */         this.outPacket.write(1, this.uniFileHandle);
/* 1628 */         this.outPacket.write(2, getWriteLock());
/* 1629 */         this.outPacket.write(3, this.uniRecordID.getBytes());
/* 1630 */         this.outPacket.write(4, this.uniRecord.getBytes());
/*      */         
/* 1632 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/* 1635 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 1636 */         if (this.uniReturnCode != 0) {
/* 1637 */           this.uniStatus = this.inPacket.readInteger(1);
/* 1638 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/* 1639 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::write()";
/*      */           
/* 1641 */           UniJava.uniLog(str);
/* 1642 */           throw uniFileException;
/*      */         } 
/* 1644 */         unLock();
/*      */       }
/* 1646 */       catch (UniException uniException) {
/*      */         
/* 1648 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/* 1649 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::write()";
/*      */         
/* 1651 */         UniJava.uniLog(str);
/* 1652 */         throw uniFileException;
/*      */       } 
/*      */     } 
/*      */     
/* 1656 */     UniJava.uniLog("Exit UniFile::write()");
/* 1657 */     this.logger.finer("Exit", new Object[] { "write" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(Object paramObject1, Object paramObject2) throws UniFileException {
/* 1680 */     this.logger.log(Level.FINER, "Enter aRecordIDObj = {0} aRecordDataObj = {1}{2}", new Object[] { paramObject1, paramObject2, this.context, "write" });
/*      */     
/* 1682 */     UniJava.uniLog("Enter UniFile::write(Object aRecordIDObj, Object aRecordDataObj)");
/* 1683 */     synchronized (this) {
/*      */       
/* 1685 */       this.uniRecordID = new UniString(this.uniParentSession, paramObject1.toString());
/* 1686 */       if (UniString.class.isInstance(paramObject2)) {
/* 1687 */         this.uniRecord = new UniString((UniString)paramObject2);
/*      */       } else {
/* 1689 */         this
/* 1690 */           .uniRecord = new UniString(this.uniParentSession, paramObject2.toString());
/* 1691 */       }  write();
/*      */     } 
/*      */     
/* 1694 */     UniJava.uniLog("Exit UniFile::write(Object aRecordIDObj, Object aRecordDataObj)");
/* 1695 */     this.logger.finer("Exit", new Object[] { "write" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(Object paramObject1, Object paramObject2, int paramInt) throws UniFileException {
/* 1721 */     this.logger.log(Level.FINER, "Enter aRecordIDObj = {0} aRecordDataObj = {1}, aLickFlag = {2}{3}", new Object[] { paramObject1, paramObject2, Integer.valueOf(paramInt), this.context, "write" });
/*      */     
/* 1723 */     UniJava.uniLog("Enter UniFile::write(Object aRecordIDObj, Object aRecordDataObj, int aLockFlag)");
/* 1724 */     synchronized (this) {
/* 1725 */       this.uniLockFlag = paramInt;
/* 1726 */       write(paramObject1, paramObject2);
/*      */     } 
/*      */     
/* 1729 */     UniJava.uniLog("Exit UniFile::write(Object aRecordIDObj, Object aRecordDataObj, int aLockFlag)");
/* 1730 */     this.logger.finer("Exit", new Object[] { "write" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet write(UniDataSet paramUniDataSet) throws UniFileException {
/* 1746 */     this.logger.log(Level.FINER, "Enter aDataSet = {0}{1}", new Object[] { paramUniDataSet, this.context, "write" });
/*      */     
/* 1748 */     UniJava.uniLog("Enter UniFile::write(UniDataSet aDataSet)");
/* 1749 */     UniDataSet uniDataSet = null;
/*      */     
/* 1751 */     synchronized (this) {
/*      */       
/* 1753 */       checkEntryConditions(true, false);
/*      */       
/* 1755 */       uniDataSet = fileAction(80, paramUniDataSet, (Object)null, 
/* 1756 */           getWriteLock());
/*      */     } 
/*      */ 
/*      */     
/* 1760 */     this.logger.log(Level.FINER, "Exit dataSet = {0}{1}", new Object[] { uniDataSet, this.context, "write" });
/* 1761 */     UniJava.uniLog("Exit UniFile::write(UniDataSet aDataSet)");
/*      */     
/* 1763 */     return uniDataSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeField(int paramInt) throws UniFileException {
/* 1783 */     this.logger.log(Level.FINER, "Enter uniFieldNumber = {0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "writeField" });
/*      */     
/* 1785 */     UniJava.uniLog("Enter UniFile::writeField(int uniFieldNumber)");
/* 1786 */     synchronized (this) {
/*      */       
/* 1788 */       checkEntryConditions(true, true);
/*      */       
/*      */       try {
/* 1791 */         this.outPacket.write(0, 65);
/* 1792 */         this.outPacket.write(1, this.uniFileHandle);
/* 1793 */         this.outPacket.write(2, getWriteLock());
/* 1794 */         this.outPacket.write(3, paramInt);
/* 1795 */         this.outPacket.write(4, this.uniRecordID.getBytes());
/* 1796 */         this.outPacket.write(5, this.uniRecord.getBytes());
/*      */         
/* 1798 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */ 
/*      */         
/* 1801 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 1802 */         if (this.uniReturnCode != 0) {
/* 1803 */           this.uniStatus = this.inPacket.readInteger(1);
/* 1804 */           UniFileException uniFileException = new UniFileException(this.uniReturnCode);
/* 1805 */           String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::writeField(int uniFieldNumber)";
/*      */           
/* 1807 */           UniJava.uniLog(str);
/* 1808 */           throw uniFileException;
/*      */         } 
/* 1810 */         unLock();
/*      */       }
/* 1812 */       catch (UniException uniException) {
/*      */         
/* 1814 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/* 1815 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::writeField(int uniFieldNumber)";
/*      */         
/* 1817 */         UniJava.uniLog(str);
/* 1818 */         throw uniFileException;
/*      */       } 
/*      */     } 
/* 1821 */     this.logger.finer("Exit", new Object[] { "writeField" });
/* 1822 */     UniJava.uniLog("Exit UniFile::writeField(int uniFieldNumber)");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet writeField(UniDataSet paramUniDataSet, int paramInt) throws UniFileException {
/* 1841 */     this.logger.log(Level.FINER, "Enter aDataSet = {0} uniFieldNumber = {1}{2}", new Object[] { paramUniDataSet, Integer.valueOf(paramInt), this.context, "writeField" });
/* 1842 */     UniJava.uniLog("Enter UniFile::writeField(UniDataSet aDataSet, int uniFieldNumber)");
/* 1843 */     UniDataSet uniDataSet = null;
/*      */     
/* 1845 */     synchronized (this) {
/*      */       
/* 1847 */       checkEntryConditions(true, false);
/*      */       
/* 1849 */       Integer integer = new Integer(paramInt);
/* 1850 */       String str = integer.toString();
/*      */       
/* 1852 */       uniDataSet = fileAction(81, paramUniDataSet, str, 
/* 1853 */           getWriteLock());
/*      */     } 
/*      */     
/* 1856 */     this.logger.finer("Exit", new Object[] { "writeField" });
/* 1857 */     UniJava.uniLog("Exit UniFile::writeField(UniDataSet aDataSet, int uniFieldNumber)");
/* 1858 */     return uniDataSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet writeField(UniDataSet paramUniDataSet, Object paramObject) throws UniFileException {
/* 1878 */     this.logger.log(Level.FINER, "Enter aDataSet = {0} uniFieldNumber = {1}{2}", new Object[] { paramUniDataSet, Integer.valueOf(this.uniFieldNumber), this.context, "writeField" });
/* 1879 */     UniJava.uniLog("Enter UniFile::writeField(UniDataSet aDataSet, Object uniFieldName)");
/* 1880 */     UniDataSet uniDataSet = null;
/*      */     
/* 1882 */     synchronized (this) {
/*      */       
/* 1884 */       checkEntryConditions(true, false);
/* 1885 */       String str = paramObject.toString();
/*      */       
/* 1887 */       uniDataSet = fileAction(81, paramUniDataSet, str, 
/* 1888 */           getWriteLock());
/*      */     } 
/*      */ 
/*      */     
/* 1892 */     this.logger.finer("Exit", new Object[] { "writeField" });
/* 1893 */     UniJava.uniLog("Exit UniFile::writeField(UniDataSet aDataSet, Object uniFieldName)");
/* 1894 */     return uniDataSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeField(Object paramObject1, Object paramObject2, int paramInt) throws UniFileException {
/* 1917 */     this.logger.log(Level.FINER, "Enter aRecordIDObj = {0} aRecordDataObj = {1}, aFieldNumber = {2}{3}", new Object[] { paramObject1, paramObject2, Integer.valueOf(this.uniFieldNumber), this.context, "writeField" });
/*      */     
/* 1919 */     UniJava.uniLog("Enter UniFile::writeField(Object aRecordIDObj, Object aRecordDataObj, int aFieldNumber)");
/* 1920 */     synchronized (this) {
/* 1921 */       setRecordID(paramObject1);
/* 1922 */       if (UniString.class.isInstance(paramObject2)) {
/* 1923 */         this.uniRecord = new UniString((UniString)paramObject2);
/*      */       } else {
/* 1925 */         this
/* 1926 */           .uniRecord = new UniString(this.uniParentSession, paramObject2.toString());
/* 1927 */       }  writeField(paramInt);
/*      */     } 
/*      */     
/* 1930 */     UniJava.uniLog("Exit UniFile::writeField(Object aRecordIDObj, Object aRecordDataObj, int aFieldNumber)");
/* 1931 */     this.logger.finer("Exit", new Object[] { "writeField" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeField(Object paramObject1, Object paramObject2, int paramInt1, int paramInt2) throws UniFileException {
/* 1957 */     this.logger.log(Level.FINER, "Enter aRecordIDObj = {0} aRecordDataObj = {1}, aFieldNumber = {2}, aLockFlag={3}{4}", new Object[] { paramObject1, paramObject2, Integer.valueOf(this.uniFieldNumber), Integer.valueOf(paramInt2), this.context, "writeField" });
/*      */     
/* 1959 */     UniJava.uniLog("Enter UniFile::writeField(Object aRecordIDObj, Object aRecordDataObj, int aFieldNumber, int aLockFlag)");
/* 1960 */     synchronized (this) {
/* 1961 */       this.uniLockFlag = paramInt2;
/* 1962 */       writeField(paramObject1, paramObject2, paramInt1);
/*      */     } 
/*      */     
/* 1965 */     UniJava.uniLog("Exit UniFile::writeField(Object aRecordIDObj, Object aRecordDataObj, int aFieldNumber, int aLockFlag)");
/* 1966 */     this.logger.finer("Exit", new Object[] { "writeField" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeNamedField(Object paramObject1, Object paramObject2) throws UniFileException {
/* 1988 */     this.logger.log(Level.FINER, "Enter aFieldName = {0} aString = {1}{2}", new Object[] { paramObject1, paramObject2, this.context, "writeNamedField" });
/*      */     
/* 1990 */     UniJava.uniLog("Exit UniFile::writeNamedField(Object aFieldName, Object aString)");
/* 1991 */     synchronized (this) {
/* 1992 */       checkEntryConditions(true, true);
/* 1993 */       writeNamedField(this.uniRecordID, paramObject1, paramObject2);
/*      */     } 
/*      */     
/* 1996 */     UniJava.uniLog("Exit UniFile::writeNamedField(Object aFieldName, Object aString)");
/* 1997 */     this.logger.finer("Exit", new Object[] { "writeNamedField" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeNamedField(Object paramObject1, Object paramObject2, Object paramObject3) throws UniFileException {
/* 2021 */     this.logger.log(Level.FINER, "Enter aRecordID = {0} aFieldName = {1} aString = {2}{3}", new Object[] { paramObject1, paramObject2, paramObject3, this.context, "writeNamedField" });
/*      */     
/* 2023 */     UniJava.uniLog("Enter UniFile::writeNamedField(Object aRecordID, Object aFieldName, Object aString)");
/* 2024 */     synchronized (this) {
/* 2025 */       checkEntryConditions(true, false);
/* 2026 */       UniDataSet uniDataSet1 = new UniDataSet(this.uniParentSession);
/* 2027 */       uniDataSet1.insert(paramObject1, paramObject3);
/* 2028 */       UniDataSet uniDataSet2 = writeNamedField(uniDataSet1, paramObject2);
/*      */     } 
/*      */     
/* 2031 */     UniJava.uniLog("Exit UniFile::writeNamedField(Object aRecordID, Object aFieldName, Object aString)");
/* 2032 */     this.logger.finer("Exit", new Object[] { "writeNamedField" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDataSet writeNamedField(UniDataSet paramUniDataSet, Object paramObject) throws UniFileException {
/* 2051 */     this.logger.log(Level.FINER, "Enter aDataSet = {0} aFieldName = {1}{2}", new Object[] { paramUniDataSet, paramObject, this.context, "writeNamedField" });
/* 2052 */     UniJava.uniLog("Enter UniFile::writeNamedField(UniDataSet aDataSet, Object aFieldName)");
/*      */     
/* 2054 */     synchronized (this) {
/*      */       
/* 2056 */       checkEntryConditions(true, false);
/*      */       
/* 2058 */       UniDataSet uniDataSet = fileAction(82, paramUniDataSet, paramObject, 
/* 2059 */           getWriteLock());
/*      */       
/* 2061 */       this.logger.log(Level.FINER, "Exit: DataSet = {0}{1}", new Object[] { uniDataSet, this.context, "writeNamedField" });
/* 2062 */       UniJava.uniLog("Exit UniFile::writeNamedField(UniDataSet aDataSet, Object aFieldName)");
/* 2063 */       return uniDataSet;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int convertField(Object paramObject1, Object paramObject2) throws UniFileException {
/* 2071 */     this.logger.log(Level.FINER, "Enter aFieldNameObj = {0} aFieldDataObj = {1}{2}", new Object[] { paramObject1, paramObject2, this.context, "convertField" });
/*      */     
/* 2073 */     UniString uniString1 = null;
/* 2074 */     UniDictionary uniDictionary = null;
/* 2075 */     String str = null;
/* 2076 */     int i = 0;
/*      */     
/* 2078 */     if (this.uniDictFlag == 1) {
/*      */ 
/*      */       
/* 2081 */       str = "DICT.DICT";
/* 2082 */       uniDictionary = new UniDictionary(this.uniParentSession, "DICT.DICT", 0);
/*      */     }
/*      */     else {
/*      */       
/* 2086 */       str = this.uniFileName.toString();
/* 2087 */       uniDictionary = new UniDictionary(this.uniParentSession, this.uniFileName, 1);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2092 */     UniString uniString2 = uniDictionary.read(paramObject1, 0);
/*      */     
/* 2094 */     uniDictionary.close();
/*      */ 
/*      */     
/* 2097 */     UniDynArray uniDynArray1 = new UniDynArray(uniString2);
/*      */     
/* 2099 */     UniDynArray uniDynArray2 = uniDynArray1.extract(1);
/* 2100 */     switch (uniDynArray2.toString().charAt(0)) {
/*      */       case 'D':
/*      */       case 'd':
/*      */         break;
/*      */       default:
/* 2105 */         throw new UniFileException(40007);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2111 */     UniDynArray uniDynArray3 = uniDynArray1.extract(3);
/*      */ 
/*      */     
/*      */     try {
/* 2115 */       uniString1 = this.uniParentSession.iconv(paramObject2, uniDynArray3);
/* 2116 */     } catch (UniStringException uniStringException) {
/* 2117 */       throw new UniFileException(40009);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2122 */     UniDynArray uniDynArray4 = uniDynArray1.extract(2);
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/* 2127 */       Integer integer = new Integer(uniDynArray4.toString());
/* 2128 */       i = integer.intValue();
/* 2129 */     } catch (NumberFormatException numberFormatException) {
/* 2130 */       throw new UniFileException(40008);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2136 */     this.uniRecord = uniString1;
/*      */     
/* 2138 */     this.logger.log(Level.FINER, "Exit: fieldNumber = {0}", new Object[] { Integer.valueOf(i), "convertField" });
/*      */     
/* 2140 */     return i;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void doOnChangeRelease() throws UniFileException {
/* 2153 */     this.logger.finer("Enter", new Object[] { "doOnChangeRelease" });
/* 2154 */     if ((this.uniReleaseStrategy & 0x8) != 0) {
/*      */       
/* 2156 */       this.logger.log(Level.FINEST, "releaseStrategy = {0}", new Object[] { Integer.valueOf(this.uniReleaseStrategy), "doOnChangeRelease" });
/* 2157 */       singleRelease();
/*      */     } 
/*      */     
/* 2160 */     this.logger.finer("Exit", new Object[] { "doOnChangeRelease" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void doReadRelease() throws UniFileException {
/* 2173 */     this.logger.finer("Enter", new Object[] { "doReadRelease" });
/* 2174 */     if ((this.uniReleaseStrategy & 0x2) != 0) {
/*      */       
/* 2176 */       this.logger.log(Level.FINEST, "releaseStrategy = {0}", new Object[] { Integer.valueOf(this.uniReleaseStrategy), "doReadRelease" });
/* 2177 */       singleRelease();
/*      */     } 
/* 2179 */     this.logger.finer("Exit", new Object[] { "doReadRelease" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int getDeleteLock() {
/* 2190 */     this.logger.finer("Enter{0}", new Object[] { this.context, "getDeleteLock" });
/* 2191 */     byte b = 0;
/*      */     
/* 2193 */     if ((this.uniReleaseStrategy & 0x1) == 0) {
/* 2194 */       b = 3;
/*      */     }
/*      */     
/* 2197 */     if (this.uniBlockingStrategy == 1) {
/* 2198 */       b++;
/*      */     }
/* 2200 */     this.logger.log(Level.FINER, "Exit: delete lockType = {0}", new Object[] { Integer.valueOf(b), "getDeleteLock" });
/*      */     
/* 2202 */     return b;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int getReadLock() {
/* 2213 */     this.logger.finer("Enter", new Object[] { "getReadLock" });
/* 2214 */     byte b = 0;
/*      */     
/* 2216 */     switch (this.uniLockStrategy) {
/*      */       case 2:
/* 2218 */         b = 4;
/*      */         break;
/*      */       case 1:
/* 2221 */         b = 2;
/*      */         break;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2228 */     if (this.uniBlockingStrategy == 1) {
/* 2229 */       b++;
/*      */     }
/* 2231 */     this.logger.log(Level.FINER, "Exit: read lockType = {0}", new Object[] { Integer.valueOf(b), "getReadLock" });
/* 2232 */     return b;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int getWriteLock() {
/* 2243 */     this.logger.finer("Enter", new Object[] { "getWriteLock" });
/*      */     
/* 2245 */     byte b = 0;
/*      */     
/* 2247 */     if ((this.uniReleaseStrategy & 0x1) != 0) {
/* 2248 */       b = 0;
/*      */     } else {
/* 2250 */       b = 5;
/*      */     } 
/*      */     
/* 2253 */     if (this.uniBlockingStrategy == 1) {
/* 2254 */       b++;
/*      */     }
/* 2256 */     this.logger.log(Level.FINER, "Exit: write lockType = {0}", new Object[] { Integer.valueOf(b), "getWriteLock" });
/*      */     
/* 2258 */     return b;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void Lock() {
/* 2269 */     this.logger.finer("Enter", new Object[] { "Lock" });
/* 2270 */     if (this.uniLockStrategy != 0) {
/* 2271 */       this.uniLockCount++;
/* 2272 */       this.logger.log(Level.FINEST, "uniLockCount = {0}", new Object[] { Integer.valueOf(this.uniLockCount), "Lock" });
/*      */     } 
/* 2274 */     this.logger.finer("Exit", new Object[] { "Lock" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void releaseLock(Object paramObject, int paramInt) throws UniFileException {
/* 2292 */     this.logger.log(Level.FINER, "Enter aRecordIDObj={0} aClearFlag = {1}", new Object[] { paramObject, Integer.valueOf(paramInt), "releaseLock" });
/* 2293 */     synchronized (this) {
/*      */       
/* 2295 */       checkEntryConditions(true, false);
/*      */       
/*      */       try {
/* 2298 */         this.outPacket.write(0, 45);
/* 2299 */         this.outPacket.write(1, this.uniFileHandle);
/* 2300 */         this.outPacket.write(2, paramInt);
/* 2301 */         this.outPacket.write(3, encode(paramObject.toString()));
/*      */         
/* 2303 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*      */         
/* 2305 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 2306 */         if (this.uniReturnCode != 0) {
/* 2307 */           throw new UniFileException(this.uniReturnCode);
/*      */         }
/* 2309 */       } catch (UniException uniException) {
/*      */         
/* 2311 */         UniFileException uniFileException = new UniFileException(uniException.getErrorCode());
/* 2312 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::releaseLock(Object aRecordIDObj, int aClearFlag)";
/*      */         
/* 2314 */         UniJava.uniLog(str);
/* 2315 */         throw uniFileException;
/*      */       } 
/*      */     } 
/* 2318 */     this.logger.finer("Exit", new Object[] { "releaseLock" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void singleRelease() throws UniFileException {
/* 2329 */     this.logger.finer("Enter", new Object[] { "singleRelease" });
/* 2330 */     releaseLock(this.uniRecordID, 0);
/* 2331 */     this.logger.finer("Exit", new Object[] { "singleRelease" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void unLock() {
/* 2340 */     this.logger.finer("Enter", new Object[] { "unLock" });
/* 2341 */     if (this.uniLockStrategy != 0) {
/* 2342 */       this.uniLockCount--;
/* 2343 */       this.logger.log(Level.FINEST, "uniLockCount = {0}", new Object[] { Integer.valueOf(this.uniLockCount), "unLock" });
/*      */       
/* 2345 */       if (this.uniLockCount < 0)
/* 2346 */         this.uniLockCount = 0; 
/*      */     } 
/* 2348 */     this.logger.finer("Exit", new Object[] { "unLock" });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected UniDataSet fileAction(int paramInt1, UniDataSet paramUniDataSet, Object paramObject, int paramInt2) throws UniFileException {
/* 2354 */     this.logger.log(Level.FINER, "Enter: actionRequested = {0} dataSet = {1}, fieldList = {2}, lockType = {3}{4}", new Object[] { Integer.valueOf(paramInt1), paramUniDataSet, paramObject, Integer.valueOf(paramInt2), this.context, "fileAction" });
/*      */ 
/*      */     
/* 2357 */     int i = this.uniParentSession.getServerVersion();
/*      */     
/* 2359 */     this.logger.log(Level.FINEST, "serverVersion = {0}{1}", new Object[] { Integer.valueOf(i), this.context, "fileAction" }); try {
/*      */       int j; byte b; UniByteArrayTokenizer uniByteArrayTokenizer1, uniByteArrayTokenizer2; UniDataSet uniDataSet1;
/*      */       byte b1;
/* 2362 */       switch (i) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         case 1:
/* 2369 */           j = paramUniDataSet.getRowCount();
/*      */           
/* 2371 */           b = this.uniParentSession.getMarkByte(0);
/*      */           
/* 2373 */           this.logger.log(Level.FINEST, "numItems = {0}, delimiter = {1}{2}", new Object[] { Integer.valueOf(j), Byte.valueOf(b), this.context, "fileAction" });
/*      */ 
/*      */           
/* 2376 */           uniByteArrayTokenizer1 = new UniByteArrayTokenizer(paramUniDataSet.getIDSetUniDynArray().getBytes(), b);
/*      */           
/* 2378 */           uniByteArrayTokenizer2 = new UniByteArrayTokenizer(paramUniDataSet.getDataSetUniDynArray().getBytes(), b);
/* 2379 */           uniDataSet1 = new UniDataSet(this.uniParentSession);
/*      */           
/* 2381 */           for (b1 = 0; b1 < j; b1++) {
/*      */             
/* 2383 */             UniString uniString1 = new UniString(this.uniParentSession, uniByteArrayTokenizer1.nextToken());
/*      */             
/* 2385 */             UniString uniString2 = new UniString(this.uniParentSession, uniByteArrayTokenizer2.nextToken());
/*      */             
/* 2387 */             switch (paramInt1) {
/*      */               case 76:
/*      */                 try {
/* 2390 */                   UniString uniString = read(uniString1);
/* 2391 */                   UniRecord uniRecord = new UniRecord(uniString1, uniString, this.uniStatus);
/*      */                   
/* 2393 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2394 */                   uniDataSet1.append(uniRecord);
/* 2395 */                 } catch (UniException uniException) {
/* 2396 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2398 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2399 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               case 77:
/*      */                 try {
/* 2404 */                   UniDynArray uniDynArray1 = new UniDynArray(this.uniParentSession, paramObject);
/*      */                   
/* 2406 */                   UniDynArray uniDynArray2 = uniDynArray1.extract(1);
/*      */                   
/* 2408 */                   int k = Integer.parseInt(uniDynArray2.toString());
/*      */                   
/* 2410 */                   UniString uniString = readField(uniString1, k);
/* 2411 */                   UniRecord uniRecord = new UniRecord(uniString1, uniString, this.uniStatus);
/*      */                   
/* 2413 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2414 */                   uniDataSet1.append(uniRecord);
/* 2415 */                 } catch (UniException uniException) {
/* 2416 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2418 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2419 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               case 78:
/*      */                 try {
/* 2424 */                   UniString uniString = readNamedField(uniString1, paramObject);
/*      */                   
/* 2426 */                   UniRecord uniRecord = new UniRecord(uniString1, uniString, this.uniStatus);
/*      */                   
/* 2428 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2429 */                   uniDataSet1.append(uniRecord);
/* 2430 */                 } catch (UniException uniException) {
/* 2431 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2433 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2434 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               case 80:
/*      */                 try {
/* 2439 */                   write(uniString1, uniString2);
/* 2440 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2442 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2443 */                   uniDataSet1.append(uniRecord);
/* 2444 */                 } catch (UniException uniException) {
/* 2445 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2447 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2448 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               case 81:
/*      */                 try {
/* 2453 */                   UniDynArray uniDynArray1 = new UniDynArray(this.uniParentSession, paramObject);
/*      */                   
/* 2455 */                   UniDynArray uniDynArray2 = uniDynArray1.extract(1);
/*      */                   
/* 2457 */                   int k = Integer.parseInt(uniDynArray2.toString());
/*      */                   
/* 2459 */                   writeField(uniString1, uniString2, k);
/* 2460 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2462 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2463 */                   uniDataSet1.append(uniRecord);
/* 2464 */                 } catch (UniException uniException) {
/* 2465 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2467 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2468 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               case 82:
/*      */                 try {
/* 2473 */                   writeNamedField(uniString1, uniString2, paramObject);
/* 2474 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2476 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2477 */                   uniDataSet1.append(uniRecord);
/* 2478 */                 } catch (UniException uniException) {
/* 2479 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2481 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2482 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               case 83:
/*      */                 try {
/* 2487 */                   lockRecord(uniString1, paramInt2);
/* 2488 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2490 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2491 */                   uniDataSet1.append(uniRecord);
/* 2492 */                 } catch (UniException uniException) {
/* 2493 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2495 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2496 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               case 84:
/*      */                 try {
/* 2501 */                   unlockRecord(uniString1);
/* 2502 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2504 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2505 */                   uniDataSet1.append(uniRecord);
/* 2506 */                 } catch (UniException uniException) {
/* 2507 */                   UniRecord uniRecord = new UniRecord(uniString1, new UniString(this.uniParentSession), this.uniStatus);
/*      */                   
/* 2509 */                   uniRecord.setReturnCode(this.uniReturnCode);
/* 2510 */                   uniDataSet1.append(uniRecord);
/*      */                 } 
/*      */                 break;
/*      */               default:
/* 2514 */                 throw new UniFileException(30096);
/*      */             } 
/*      */           } 
/* 2517 */           uniDataSet2 = uniDataSet1; return uniDataSet2;
/*      */       } 
/*      */       
/* 2520 */       UniDataSet uniDataSet2 = serverRequest(paramInt1, paramUniDataSet, paramObject, paramInt2); return uniDataSet2;
/*      */     
/*      */     }
/* 2523 */     catch (UniException uniException) {
/*      */       
/* 2525 */       throw new UniFileException(uniException.getErrorCode());
/*      */     }
/*      */     finally {
/*      */       
/* 2529 */       this.logger.finer("Exit", new Object[] { "fileAction" });
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private UniDataSet serverRequest(int paramInt1, UniDataSet paramUniDataSet, Object paramObject, int paramInt2) throws UniException {
/*      */     UniDynArray uniDynArray3;
/* 2556 */     this.outPacket.write(0, paramInt1);
/* 2557 */     this.outPacket.write(1, this.uniFileHandle);
/* 2558 */     this.outPacket.write(2, paramInt2);
/* 2559 */     this.outPacket.write(3, paramUniDataSet.getIDSetUniDynArray().getBytes());
/* 2560 */     this.outPacket.write(4, paramUniDataSet.getDataSetUniDynArray().getBytes());
/*      */     
/* 2562 */     if (paramObject != null) {
/* 2563 */       this.outPacket.write(5, getByteValue(paramObject));
/*      */     }
/*      */     
/* 2566 */     this.uniConnection.call(this.outPacket, this.inPacket, (byte)getEncryptionType());
/*      */ 
/*      */     
/* 2569 */     int i = this.inPacket.readInteger(0);
/*      */ 
/*      */ 
/*      */     
/* 2573 */     UniDynArray uniDynArray1 = new UniDynArray(this.uniParentSession, this.inPacket.readBytes(1));
/*      */     
/* 2575 */     UniDynArray uniDynArray2 = new UniDynArray(this.uniParentSession, this.inPacket.readBytes(2));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2580 */     if (paramInt1 == 76 || paramInt1 == 77 || paramInt1 == 78) {
/*      */ 
/*      */ 
/*      */       
/* 2584 */       uniDynArray3 = new UniDynArray(this.uniParentSession, this.inPacket.readBytes(3));
/*      */     } else {
/*      */       
/* 2587 */       uniDynArray3 = new UniDynArray(this.uniParentSession);
/*      */     } 
/*      */     
/* 2590 */     return new UniDataSet(paramUniDataSet, uniDynArray3, uniDynArray1, uniDynArray2, i);
/*      */   }
/*      */ 
/*      */   
/*      */   private byte[] getByteValue(Object paramObject) {
/* 2595 */     if (paramObject instanceof byte[])
/* 2596 */       return (byte[])paramObject; 
/* 2597 */     if (paramObject instanceof UniString) {
/* 2598 */       return ((UniString)paramObject).getBytes();
/*      */     }
/* 2600 */     String str = paramObject.toString();
/*      */     
/* 2602 */     if (str.equals(""))
/* 2603 */       return null; 
/* 2604 */     return encode(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkEntryConditions(boolean paramBoolean1, boolean paramBoolean2) throws UniFileException {
/* 2618 */     if (!isOpen())
/*      */     {
/* 2620 */       if (paramBoolean1) {
/* 2621 */         this.uniStatus = -1;
/*      */         
/* 2623 */         UniFileException uniFileException = new UniFileException(45000, this.uniFileName.toString());
/* 2624 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::checkEntryConditions()";
/* 2625 */         UniJava.uniLog(str);
/* 2626 */         throw uniFileException;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 2631 */     if (isCommandActive()) {
/* 2632 */       UniFileException uniFileException = new UniFileException(30114);
/* 2633 */       String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::checkEntryConditions()";
/* 2634 */       UniJava.uniLog(str);
/* 2635 */       throw uniFileException;
/*      */     } 
/*      */     
/* 2638 */     if (paramBoolean2)
/*      */     {
/* 2640 */       if (this.uniRecordID == null || this.uniRecordID.equals("")) {
/*      */         
/* 2642 */         UniFileException uniFileException = new UniFileException(45002);
/*      */         
/* 2644 */         String str = uniFileException.getMessage() + " Source: " + uniFileException.getCause() + " Method: UniFile::checkEntryConditions()";
/* 2645 */         UniJava.uniLog(str);
/* 2646 */         throw uniFileException;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 2651 */     this.uniStatus = 0;
/*      */   }
/*      */   
/* 2654 */   private UniContext context = null;
/*      */ 
/*      */   
/* 2657 */   protected int uniFileHandle = 0;
/*      */   
/*      */   private static final boolean THROW_EXCEPTION = true;
/*      */   
/*      */   private static final boolean NO_EXCEPTION = false;
/*      */   
/*      */   private static final boolean CHECK_RECORD = true;
/*      */   
/*      */   private static final boolean NO_RECORD = false;
/*      */   
/*      */   private UniString uniFileName;
/*      */   
/*      */   private UniString uniRecordID;
/*      */   
/*      */   private UniString uniRecord;
/*      */   
/* 2673 */   private int uniFieldNumber = 0;
/*      */   
/* 2675 */   private int uniLockFlag = 0;
/*      */   
/* 2677 */   private int uniDictFlag = 0;
/*      */   
/* 2679 */   private int uniFileType = 0;
/*      */   
/* 2681 */   private int uniReturnCode = 0;
/*      */   
/* 2683 */   private int uniLockCount = 0;
/*      */   
/* 2685 */   private int uniReleaseStrategy = 0;
/*      */   
/* 2687 */   private int uniLockStrategy = 0;
/*      */   
/* 2689 */   private int uniBlockingStrategy = 0;
/*      */   private boolean isFileOpen = false;
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniFile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */