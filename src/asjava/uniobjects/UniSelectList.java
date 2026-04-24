/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniContext;
/*     */ import asjava.uniclientlibs.UniDataSet;
/*     */ import asjava.uniclientlibs.UniDynArray;
/*     */ import asjava.uniclientlibs.UniString;
/*     */ import asjava.unirpc.UniRPCException;
/*     */ import asjava.unirpc.UniRPCPacket;
/*     */ import asjava.unirpc.UniRPCPacketException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniSelectList
/*     */   extends UniBase
/*     */ {
/*     */   public UniSelectList() throws UniSelectListException {
/*  47 */     throw new UniSelectListException(88889);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniSelectList(UniSession paramUniSession, int paramInt) throws UniSelectListException {
/*  57 */     this.context = new UniContext(paramUniSession);
/*     */     
/*  59 */     (new Object[3])[0] = Integer.valueOf(paramInt); (new Object[3])[1] = this.context; this; this.logger.finer("Enter: aSelectListNumber = {0}{1}", new Object[] { null, null, "<init>" });
/*  60 */     UniJava.uniLog("Enter UniSelectList::UniSelectList( UniSession aSession, int aSelectListNumber )");
/*     */     
/*  62 */     synchronized (this) {
/*     */ 
/*     */       
/*  65 */       if (paramUniSession == null) {
/*     */         
/*  67 */         UniSelectListException uniSelectListException = new UniSelectListException(39120);
/*     */         
/*  69 */         String str = "UniSelectList::UniSelectList( UniSession aSession, int aSelectListNumber )" + uniSelectListException.getMessage();
/*  70 */         UniJava.uniLog(str);
/*  71 */         throw uniSelectListException;
/*     */       } 
/*     */       
/*  74 */       if (paramInt < 0 || paramInt > 10) {
/*     */         
/*  76 */         UniSelectListException uniSelectListException = new UniSelectListException("Select List Number must be between 0 and 10", 14022);
/*     */ 
/*     */         
/*  79 */         String str = "UniSelectList::UniSelectList( UniSession aSession, int aSelectListNumber )" + uniSelectListException.getMessage();
/*  80 */         UniJava.uniLog(str);
/*  81 */         throw uniSelectListException;
/*     */       } 
/*  83 */       this.uniParentSession = paramUniSession;
/*  84 */       this.uniConnection = this.uniParentSession.connection;
/*     */ 
/*     */       
/*  87 */       this.uniSelectListNumber = paramInt;
/*  88 */       this.uniEncryptionType = paramUniSession.getDefaultEncryptionType();
/*  89 */       this.bLastRecordRead = false;
/*  90 */       this.bIsSelectListActive = false;
/*     */     } 
/*     */     
/*  93 */     UniJava.uniLog("Exit UniSelectList::UniSelectList( UniSession aSession, int aSelectListNumber )");
/*  94 */     this; this.logger.finer("Exit", new Object[] { "<init>" });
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
/*     */   public void clearList() throws UniSelectListException {
/* 106 */     this.logger.finer("Enter{0}", new Object[] { this.context, "clearList" });
/* 107 */     UniJava.uniLog("Enter UniSelectList::clearList()");
/*     */     
/* 109 */     synchronized (this) {
/*     */       
/* 111 */       checkEntryConditions();
/*     */ 
/*     */       
/*     */       try {
/* 115 */         this.outPacket.write(0, 4);
/* 116 */         this.outPacket.write(1, this.uniSelectListNumber);
/*     */         
/* 118 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */ 
/*     */         
/* 121 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*     */ 
/*     */         
/* 124 */         if (this.uniReturnCode == 0)
/*     */         {
/* 126 */           this.bLastRecordRead = true;
/* 127 */           this.numberOfSelectListItems = 0;
/*     */         }
/*     */         else
/*     */         {
/* 131 */           UniSelectListException uniSelectListException = new UniSelectListException(this.uniReturnCode);
/* 132 */           String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::clearList()";
/* 133 */           UniJava.uniLog(str);
/* 134 */           throw uniSelectListException;
/*     */         }
/*     */       
/* 137 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 140 */         UniJava.uniLog(uniRPCException.getMessage());
/* 141 */         throw new UniSelectListException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 145 */     UniJava.uniLog("Exit UniSelectList::clearList()");
/* 146 */     this.logger.finer("Exit", new Object[] { "clearList" });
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
/*     */   public void formList(Object paramObject) throws UniSelectListException {
/* 158 */     this.logger.finer("Enter: aString = {0}{1}", new Object[] { paramObject, this.context, "formList" });
/* 159 */     UniJava.uniLog("Enter UniSelectList::formList( Object aString )");
/*     */     
/* 161 */     synchronized (this) {
/*     */       
/* 163 */       checkEntryConditions();
/*     */       
/* 165 */       if (paramObject.equals("")) {
/*     */         
/* 167 */         this.logger.finest("Returns from aString.equals(\"\"){0}", new Object[] { this.context, "formList" });
/* 168 */         UniJava.uniLog("UniSelectList::formList( Object aString ) Returns from aString.equals(\"\")");
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*     */       try {
/* 174 */         this.outPacket.write(0, 23);
/* 175 */         this.outPacket.write(1, this.uniSelectListNumber);
/* 176 */         if (UniString.class.isInstance(paramObject)) {
/* 177 */           this.outPacket.write(2, ((UniString)paramObject).getBytes());
/*     */         } else {
/* 179 */           this.outPacket.write(2, encode(paramObject.toString()));
/*     */         } 
/* 181 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 183 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 184 */         if (this.uniReturnCode == 0)
/*     */         {
/* 186 */           this.bLastRecordRead = false;
/*     */         }
/*     */         else
/*     */         {
/* 190 */           UniSelectListException uniSelectListException = new UniSelectListException(this.uniReturnCode);
/* 191 */           String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::formList( Object aString )";
/* 192 */           UniJava.uniLog(str);
/* 193 */           throw uniSelectListException;
/*     */         }
/*     */       
/* 196 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 199 */         UniJava.uniLog(uniRPCException.getMessage());
/* 200 */         throw new UniSelectListException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 204 */     this.logger.finer("Exit", new Object[] { "formList" });
/* 205 */     UniJava.uniLog("Exit UniSelectList::formList( Object aString )");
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
/*     */   public void formList(UniDataSet paramUniDataSet) throws UniSelectListException {
/* 218 */     this.logger.finer("Enter: aDataSet = {0}{1}", new Object[] { paramUniDataSet, this.context, "formList" });
/* 219 */     UniJava.uniLog("Enter UniSelectList::formList( UniDataSet aDataSet )");
/*     */     
/* 221 */     synchronized (this) {
/*     */       
/* 223 */       if (paramUniDataSet == null) {
/*     */         
/* 225 */         UniSelectListException uniSelectListException = new UniSelectListException(14022);
/* 226 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::formList( UniDataSet aDataSet )";
/* 227 */         UniJava.uniLog(str);
/* 228 */         throw uniSelectListException;
/*     */       } 
/*     */       
/* 231 */       UniDynArray uniDynArray = paramUniDataSet.getIDSetUniDynArray();
/* 232 */       byte[] arrayOfByte1 = { uniDynArray.getMarkByte(0) };
/* 233 */       byte[] arrayOfByte2 = { uniDynArray.getMarkByte(1) };
/* 234 */       uniDynArray.change(arrayOfByte1, arrayOfByte2);
/* 235 */       formList(uniDynArray);
/*     */     } 
/*     */     
/* 238 */     this.logger.finer("Exit", new Object[] { "formList" });
/* 239 */     UniJava.uniLog("Exit UniSelectList::formList( UniDataSet aDataSet )");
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
/*     */   public void getList(Object paramObject) throws UniSelectListException {
/* 251 */     this.logger.finer("Enter: aListName = {0}{1}", new Object[] { paramObject, this.context, "getList" });
/* 252 */     UniJava.uniLog("Enter UniSelectList::getList( Object aListName )");
/*     */     
/* 254 */     synchronized (this) {
/*     */       
/* 256 */       checkEntryConditions();
/*     */       
/* 258 */       if (paramObject.equals("")) {
/*     */         
/* 260 */         this.logger.finest("Exit: aListName is empty, do nothing.", new Object[] { "formList" });
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*     */       try {
/* 266 */         this.uniListName = paramObject.toString();
/*     */         
/* 268 */         this.outPacket.write(0, 24);
/* 269 */         this.outPacket.write(1, this.uniSelectListNumber);
/* 270 */         this.outPacket.write(2, encode(this.uniListName));
/* 271 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 273 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 274 */         if (this.uniReturnCode == 0)
/*     */         {
/* 276 */           this.bLastRecordRead = false;
/*     */         }
/*     */         else
/*     */         {
/* 280 */           UniSelectListException uniSelectListException = new UniSelectListException(this.uniReturnCode);
/* 281 */           String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::getList( Object aListName )";
/* 282 */           UniJava.uniLog(str);
/* 283 */           throw uniSelectListException;
/*     */         }
/*     */       
/* 286 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 289 */         UniJava.uniLog(uniRPCException.getMessage());
/* 290 */         throw new UniSelectListException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 294 */     this.logger.finer("Exit", new Object[] { "getList" });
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
/*     */   public boolean isLastRecordRead() {
/* 310 */     return this.bLastRecordRead;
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
/*     */   public UniString next() throws UniSelectListException {
/* 325 */     this.logger.finer("Enter{0}", new Object[] { this.context, "next" });
/* 326 */     UniJava.uniLog("Enter UniSelectList::next()");
/*     */     
/* 328 */     synchronized (this) {
/*     */       
/* 330 */       checkEntryConditions();
/*     */ 
/*     */       
/*     */       try {
/* 334 */         this.outPacket.write(0, 40);
/* 335 */         this.outPacket.write(1, this.uniSelectListNumber);
/*     */         
/* 337 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 339 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*     */         
/* 341 */         if (this.uniReturnCode == 0) {
/*     */           
/* 343 */           this.bLastRecordRead = false;
/* 344 */           UniString uniString = new UniString(this.uniParentSession, this.inPacket.readBytes(1));
/* 345 */           this.logger.finer("Exit: next = {0}", new Object[] { uniString, "next" });
/* 346 */           UniJava.uniLog("Exit UniSelectList::next() " + uniString.toString());
/* 347 */           return uniString;
/*     */         } 
/*     */ 
/*     */         
/* 351 */         if (this.uniReturnCode == 22004) {
/*     */           
/* 353 */           this.bLastRecordRead = true;
/* 354 */           this.uniReturnCode = 0;
/* 355 */           UniString uniString = new UniString(this.uniParentSession);
/*     */           
/* 357 */           this.logger.finest("Exit: return code = {0}, next = {1}", new Object[] { Integer.valueOf(this.uniReturnCode), uniString, "next" });
/* 358 */           UniJava.uniLog("Exit UniSelectList::next() " + uniString.toString());
/* 359 */           return uniString;
/*     */         } 
/*     */ 
/*     */         
/* 363 */         UniSelectListException uniSelectListException = new UniSelectListException(this.uniReturnCode);
/* 364 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::next()";
/* 365 */         UniJava.uniLog(str);
/* 366 */         throw uniSelectListException;
/*     */ 
/*     */       
/*     */       }
/* 370 */       catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 373 */         UniJava.uniLog(uniRPCException.getMessage());
/* 374 */         throw new UniSelectListException(uniRPCException.getMessage(), uniRPCException.getErrorCode());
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
/*     */   public UniDynArray readList() throws UniSelectListException {
/* 389 */     this.logger.finer("Enter{0}", new Object[] { this.context, "readList" });
/* 390 */     UniJava.uniLog("Enter UniSelectList::readList()");
/*     */     
/* 392 */     synchronized (this) {
/*     */       
/* 394 */       checkEntryConditions();
/*     */       
/* 396 */       UniDynArray uniDynArray = null;
/* 397 */       this.numberOfSelectListItems = 0;
/*     */ 
/*     */       
/*     */       try {
/* 401 */         this.outPacket.write(0, 39);
/* 402 */         this.outPacket.write(1, this.uniSelectListNumber);
/*     */         
/* 404 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/* 405 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*     */ 
/*     */         
/* 408 */         if (this.uniReturnCode == 0) {
/*     */           
/* 410 */           this.numberOfSelectListItems = this.inPacket.readInteger(1);
/* 411 */           if (this.numberOfSelectListItems > 0) {
/*     */             
/* 413 */             uniDynArray = new UniDynArray(this.uniParentSession, this.inPacket.readBytes(2));
/* 414 */             this.bLastRecordRead = false;
/*     */           }
/*     */           else {
/*     */             
/* 418 */             uniDynArray = new UniDynArray(this.uniParentSession);
/* 419 */             this.bLastRecordRead = true;
/*     */           } 
/* 421 */           this.logger.finer("Exit: returns data = {0}", new Object[] { uniDynArray, "readList" });
/* 422 */           UniJava.uniLog("UniSelectList::readList() " + uniDynArray.toString());
/* 423 */           UniJava.uniLog("Exit UniSelectList::readList()");
/* 424 */           return uniDynArray;
/*     */         } 
/*     */ 
/*     */         
/* 428 */         if (this.uniReturnCode == 22004) {
/*     */           
/* 430 */           this.bLastRecordRead = true;
/* 431 */           this.uniReturnCode = 0;
/* 432 */           uniDynArray = new UniDynArray(this.uniParentSession);
/* 433 */           this.logger.finer("Exit: , uniReturnCode == UniObjectsTokens.UVE_LRR, returns data={0}", new Object[] { uniDynArray, "readList" });
/* 434 */           UniJava.uniLog("UniSelectList::readList() uniReturnCode == UniObjectsTokens.UVE_LRR " + uniDynArray
/* 435 */               .toString());
/* 436 */           UniJava.uniLog("Exit UniSelectList::readList()");
/* 437 */           return uniDynArray;
/*     */         } 
/*     */ 
/*     */         
/* 441 */         UniSelectListException uniSelectListException = new UniSelectListException(this.uniReturnCode);
/* 442 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::readList()";
/*     */         
/* 444 */         UniJava.uniLog(str);
/* 445 */         throw uniSelectListException;
/*     */ 
/*     */       
/*     */       }
/* 449 */       catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 452 */         UniJava.uniLog(uniRPCException.getMessage());
/* 453 */         throw new UniSelectListException(uniRPCException.getErrorCode());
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
/*     */   public void saveList(Object paramObject) throws UniSelectListException {
/* 470 */     this.logger.finer("Enter: aListNameObj = {0}{1}", new Object[] { paramObject, this.context, "saveList" });
/* 471 */     UniJava.uniLog("Enter UniSelectList::saveList( Object aListNameObj )");
/*     */     
/* 473 */     synchronized (this) {
/*     */       
/* 475 */       checkEntryConditions();
/*     */       
/* 477 */       if (paramObject.equals("")) {
/*     */         
/* 479 */         this.logger.finest("Exit: aListNameObj.equals(\"\")", new Object[] { "saveList" });
/* 480 */         UniJava.uniLog("Exit UniSelectList::saveList( Object aListNameObj ) Return from aListNameObj.equals(\"\")");
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*     */       try {
/* 486 */         UniCommand uniCommand = new UniCommand(this.uniParentSession);
/* 487 */         String str = "SAVE.LIST " + paramObject + " FROM " + this.uniSelectListNumber;
/* 488 */         uniCommand.setCommand(str);
/*     */         
/* 490 */         UniJava.uniLog("Enter UniSelectList::saveList( Object aListNameObj ) " + str);
/* 491 */         this.logger.finest("saveList command = {0}{1}", new Object[] { str, this.context, "saveList" });
/* 492 */         uniCommand.exec();
/*     */ 
/*     */         
/* 495 */         if (uniCommand.status() != 0) {
/* 496 */           uniCommand.reply("");
/*     */         }
/*     */       }
/* 499 */       catch (UniCommandException uniCommandException) {
/*     */         
/* 501 */         UniSelectListException uniSelectListException = new UniSelectListException(uniCommandException.getErrorCode());
/* 502 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::saveList( Object aListNameObj )";
/*     */         
/* 504 */         UniJava.uniLog(str);
/* 505 */         throw uniSelectListException;
/*     */       } 
/*     */     } 
/*     */     
/* 509 */     this.logger.finer("Exit", new Object[] { "saveList" });
/* 510 */     UniJava.uniLog("Exit UniSelectList::saveList( Object aListNameObj )");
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
/*     */   public void select(UniFile paramUniFile) throws UniSelectListException {
/* 525 */     this.logger.finer("Enter: fileName = {0}{1}", new Object[] { paramUniFile.getFileName(), this.context, "select" });
/* 526 */     UniJava.uniLog("Enter UniSelectList::select( UniFile uniFile )");
/*     */     
/* 528 */     synchronized (this) {
/*     */       
/* 530 */       checkEntryConditions();
/*     */       
/* 532 */       if (paramUniFile == null) {
/*     */         
/* 534 */         UniSelectListException uniSelectListException = new UniSelectListException(14023);
/* 535 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::select( UniFile uniFile )";
/* 536 */         UniJava.uniLog(str);
/* 537 */         throw uniSelectListException;
/*     */       } 
/* 539 */       if (!paramUniFile.isOpen()) {
/*     */         
/* 541 */         UniSelectListException uniSelectListException = new UniSelectListException(45000, paramUniFile.getFileName());
/* 542 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::select( UniFile uniFile )";
/* 543 */         UniJava.uniLog(str);
/* 544 */         throw uniSelectListException;
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 549 */         this.outPacket.write(0, 48);
/* 550 */         this.outPacket.write(1, paramUniFile.uniFileHandle);
/* 551 */         this.outPacket.write(2, this.uniSelectListNumber);
/*     */         
/* 553 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 555 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 556 */         if (this.uniReturnCode == 0)
/*     */         {
/* 558 */           this.bLastRecordRead = false;
/*     */         }
/*     */         else
/*     */         {
/* 562 */           UniSelectListException uniSelectListException = new UniSelectListException(this.uniReturnCode);
/* 563 */           String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::select( UniFile uniFile )";
/* 564 */           UniJava.uniLog(str);
/* 565 */           throw uniSelectListException;
/*     */         }
/*     */       
/* 568 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 571 */         UniJava.uniLog(uniRPCException.getMessage());
/* 572 */         throw new UniSelectListException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 576 */     this.logger.finer("Exit", new Object[] { "select" });
/* 577 */     UniJava.uniLog("Exit UniSelectList::select( UniFile uniFile )");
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
/*     */   public void select(UniDictionary paramUniDictionary) throws UniSelectListException {
/* 592 */     this.logger.finer("Enter: filename = {0}{1}", new Object[] { paramUniDictionary.getFileName(), this.context, "select" });
/* 593 */     select(paramUniDictionary);
/* 594 */     this.logger.finer("Exit", new Object[] { "select" });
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
/*     */   public void selectAlternateKey(UniFile paramUniFile, Object paramObject) throws UniSelectListException {
/* 609 */     this.logger.finer("Enter: filename = {0} aIndexName = {1}{2}", new Object[] { paramUniFile.getFileName(), paramObject, this.context, "selectAlternateKey" });
/* 610 */     doAKSelect(paramUniFile, paramObject, -1, this.emptyString);
/* 611 */     this.logger.finer("Exit", new Object[] { "selectAlternateKey" });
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
/*     */   public void selectAlternateKey(UniDictionary paramUniDictionary, Object paramObject) throws UniSelectListException {
/* 626 */     this.logger.finer("Enter: filename = {0} aIndexName = {1}{2}", new Object[] { paramUniDictionary.getFileName(), paramObject, this.context, "selectAlternateKey" });
/* 627 */     doAKSelect(paramUniDictionary, paramObject, -1, this.emptyString);
/* 628 */     this.logger.finer("Exit", new Object[] { "selectAlternateKey" });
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
/*     */   public void selectMatchingAK(UniFile paramUniFile, Object paramObject1, Object paramObject2) throws UniSelectListException {
/* 645 */     this.logger.finer("Enter: filename = {0} aIndexName = {1}, aIndexValue = {2}{3}", new Object[] { paramUniFile.getFileName(), paramObject1, paramObject2, this.context, "selectMatchingAK" });
/* 646 */     doAKSelect(paramUniFile, paramObject1, paramObject2.toString().length(), paramObject2);
/* 647 */     this.logger.finer("Exit", new Object[] { "selectMatchingAK" });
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
/*     */   public void selectMatchingAK(UniDictionary paramUniDictionary, Object paramObject1, Object paramObject2) throws UniSelectListException {
/* 665 */     this.logger.finer("Enter: filename = {0} aIndexName = {1}, aIndexValue = {2}{3}", new Object[] { paramUniDictionary.getFileName(), paramObject1, paramObject2, this.context, "selectMatchingAK" });
/* 666 */     doAKSelect(paramUniDictionary, paramObject1, paramObject2.toString().length(), paramObject2);
/* 667 */     this.logger.finer("Exit", new Object[] { "selectMatchingAK" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void doAKSelect(UniFile paramUniFile, Object paramObject1, int paramInt, Object paramObject2) throws UniSelectListException {
/* 674 */     this.logger.finer("Enter: filename = {0} aIndexName = {1}, aIndexLen = {2} aIndexValue = {3}{4}", new Object[] { paramUniFile
/* 675 */           .getFileName(), paramObject1, Integer.valueOf(paramInt), paramObject2, this.context, "doAKSelect" });
/* 676 */     UniJava.uniLog("Enter UniSelectList::doAKSelect( UniFile uniFile,  Object aIndexNameObj, int aIndexLen, Object aIndexValueObj )");
/*     */     
/* 678 */     synchronized (this) {
/*     */       
/* 680 */       checkEntryConditions();
/* 681 */       if (paramUniFile == null) {
/*     */         
/* 683 */         UniSelectListException uniSelectListException = new UniSelectListException(14023);
/* 684 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::doAKSelect( UniFile uniFile,  Object aIndexNameObj, int aIndexLen, Object aIndexValueObj )";
/* 685 */         UniJava.uniLog(str);
/* 686 */         throw uniSelectListException;
/*     */       } 
/* 688 */       if (!paramUniFile.isOpen()) {
/*     */         
/* 690 */         UniSelectListException uniSelectListException = new UniSelectListException(45000, paramUniFile.getFileName());
/* 691 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniSelectList::doAKSelect( UniFile uniFile,  Object aIndexNameObj, int aIndexLen, Object aIndexValueObj )";
/* 692 */         UniJava.uniLog(str);
/* 693 */         throw uniSelectListException;
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 698 */         int i = 0;
/*     */         
/* 700 */         this.outPacket.write(0, 49);
/* 701 */         this.outPacket.write(1, paramUniFile.uniFileHandle);
/* 702 */         this.outPacket.write(2, this.uniSelectListNumber);
/* 703 */         this.outPacket.write(3, encode(paramObject1.toString()));
/* 704 */         this.outPacket.write(4, paramInt);
/* 705 */         this.outPacket.writeChars(5, encode(paramObject2.toString()));
/*     */         
/* 707 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */         
/* 709 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 710 */         i = this.inPacket.readInteger(1);
/* 711 */         if (i == 1) {
/* 712 */           this.bLastRecordRead = true;
/*     */         } else {
/* 714 */           this.bLastRecordRead = false;
/*     */         } 
/* 716 */       } catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 719 */         UniJava.uniLog(uniRPCException.getMessage());
/* 720 */         throw new UniSelectListException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/* 723 */     UniJava.uniLog("Exit UniSelectList::doAKSelect( UniFile uniFile,  Object aIndexNameObj, int aIndexLen, Object aIndexValueObj )");
/*     */     
/* 725 */     this.logger.finer("Exit", new Object[] { "doAKSelect" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void checkEntryConditions() throws UniSelectListException {
/* 731 */     if (isCommandActive()) {
/*     */       
/* 733 */       UniSelectListException uniSelectListException = new UniSelectListException(30114);
/* 734 */       String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniNLSMap::checkEntryConditions()";
/* 735 */       UniJava.uniLog(str);
/* 736 */       throw uniSelectListException;
/*     */     } 
/*     */ 
/*     */     
/* 740 */     if (this.inPacket == null) {
/*     */       
/*     */       try {
/*     */         
/* 744 */         this.outPacket = new UniRPCPacket(this.uniConnection);
/* 745 */         this.inPacket = new UniRPCPacket(this.uniConnection);
/* 746 */         this.uniStatus = 0;
/*     */       }
/* 748 */       catch (UniRPCPacketException uniRPCPacketException) {
/*     */         
/* 750 */         UniSelectListException uniSelectListException = new UniSelectListException(uniRPCPacketException.getErrorCode());
/* 751 */         String str = uniSelectListException.getMessage() + " Source: " + uniSelectListException.getCause() + " Method: UniNLSMap::checkEntryConditions()";
/* 752 */         UniJava.uniLog(str);
/* 753 */         throw uniSelectListException;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 760 */   private UniContext context = null;
/* 761 */   private final String emptyString = new String("");
/* 762 */   private String uniListName = new String("");
/* 763 */   private int uniSelectListNumber = -1;
/* 764 */   private int uniReturnCode = 0;
/* 765 */   private int numberOfSelectListItems = 0;
/*     */   private boolean bLastRecordRead = false;
/*     */   private boolean bIsSelectListActive = false;
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniSelectList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */