/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniUtils;
/*     */ import asjava.unirpc.UniRPCException;
/*     */ import asjava.unirpc.UniRPCPacket;
/*     */ import asjava.unirpc.UniRPCPacketException;
/*     */ import java.util.logging.Level;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniCommand
/*     */   extends UniBase
/*     */ {
/*     */   private static final boolean SHOULD_THROW = true;
/*     */   private static final boolean NO_THROW = false;
/*     */   private static final boolean CHECK_STATE = true;
/*     */   private static final boolean NO_CHECK = false;
/*     */   
/*     */   UniCommand() throws UniCommandException {
/*  49 */     throw new UniCommandException(88889);
/*     */   }
/*     */ 
/*     */   
/*     */   UniCommand(UniSession paramUniSession) throws UniCommandException {
/*  54 */     (new Object[2])[0] = UniUtils.getContextInfo(paramUniSession); this; this.logger.finer("Enter UniCommand::UniCommand( UniSession aSession ) {0}", new Object[] { null, "<init>" });
/*  55 */     UniJava.uniLog("Enter UniCommand::UniCommand( UniSession aSession )");
/*     */     
/*  57 */     synchronized (this) {
/*  58 */       if (paramUniSession == null) {
/*     */         
/*  60 */         UniCommandException uniCommandException = new UniCommandException(39120);
/*  61 */         String str = uniCommandException.getMessage() + " Source: " + uniCommandException.getCause() + " Method: UniCommand( UniSession aSession )";
/*     */         
/*  63 */         UniJava.uniLog(str);
/*  64 */         throw uniCommandException;
/*     */       } 
/*     */       
/*  67 */       this.uniParentSession = paramUniSession;
/*  68 */       this.uniConnection = this.uniParentSession.connection;
/*  69 */       this.uniStatus = 0;
/*  70 */       this.uniBlockSize = 0;
/*  71 */       this.uniEncryptionType = this.uniParentSession.getDefaultEncryptionType();
/*     */     } 
/*  73 */     (new Object[2])[0] = UniUtils.getContextInfo(paramUniSession); this; this.logger.finer("Exit UniCommand::UniCommand( UniSession aSession ) {0}", new Object[] { null, "<init>" });
/*  74 */     UniJava.uniLog("Exit UniCommand::UniCommand( UniSession aSession )");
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
/*     */   public void cancel() throws UniCommandException {
/*  92 */     this.logger.finer("Enter", new Object[] { "cancel" });
/*  93 */     this.logger.log(Level.INFO, "Cancel command={0} {1}", new Object[] { this.command, UniUtils.getContextInfo(this.uniParentSession), "cancel" });
/*  94 */     UniJava.uniLog("Enter UniCommand::cancel()");
/*  95 */     UniJava.uniLog("Command Text:" + this.command);
/*     */ 
/*     */     
/*  98 */     synchronized (this) {
/*     */       
/* 100 */       checkEntryConditions(true, false);
/*     */       
/* 102 */       if (this.uniStatus == 2 || this.uniStatus == 1 || this.uniStatus == 39212) {
/*     */         
/*     */         try {
/*     */ 
/*     */ 
/*     */           
/* 108 */           this.outPacket.write(0, 68);
/* 109 */           this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */           
/* 111 */           this.uniReturnCode = this.inPacket.readInteger(0);
/* 112 */           if (this.uniReturnCode == 0) {
/* 113 */             this.uniStatus = 0;
/*     */           } else {
/* 115 */             this.uniStatus = this.uniReturnCode;
/*     */           } 
/* 117 */         } catch (UniRPCException uniRPCException) {
/*     */           
/* 119 */           UniJava.uniLog(uniRPCException.getMessage());
/* 120 */           throw new UniCommandException(uniRPCException.getMessage(), uniRPCException.getErrorCode());
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 125 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "cancel" });
/* 126 */     UniJava.uniLog("Exit UniCommand::cancel()");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void execContinue() throws UniCommandException {
/* 132 */     this.logger.finer("Enter", new Object[] { "execContinue" });
/* 133 */     this.logger.log(Level.INFO, "continu command={0} {1}", new Object[] { this.command, UniUtils.getContextInfo(this.uniParentSession), "execContinue" });
/* 134 */     UniJava.uniLog("Enter UniCommand::continu()");
/*     */     
/* 136 */     synchronized (this) {
/*     */       
/* 138 */       this.uniStatus = doExecuteContinue(0);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 143 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "execContinue" });
/* 144 */     UniJava.uniLog("Exit UniCommand::execContinue()");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void exec() throws UniCommandException {
/* 150 */     this.cmdTimeout = UniJava.getRunningCmdTimeOut();
/* 151 */     execInternal();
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
/*     */   public void execInternal() throws UniCommandException {
/* 167 */     this.logger.finer("Enter", new Object[] { "exec" });
/* 168 */     UniJava.uniLog("Enter UniCommand::exec()");
/* 169 */     this.logger.log(Level.FINER, "exec command={0} {1}", new Object[] { this.command, UniUtils.getContextInfo(this.uniParentSession), "exec" });
/*     */     
/* 171 */     synchronized (this) {
/*     */       
/* 173 */       checkEntryConditions(true, true);
/*     */ 
/*     */       
/* 176 */       this.uniAtSystemReturnCode = 0;
/* 177 */       this.uniAtSelected = 0;
/* 178 */       this.commandOutput = null;
/*     */ 
/*     */ 
/*     */       
/* 182 */       int i = getBlockSize();
/* 183 */       if (i == 0) {
/* 184 */         i = 8192;
/*     */       }
/*     */       
/* 187 */       int j = doExecute(15, i, "");
/*     */ 
/*     */       
/* 190 */       if (getBlockSize() == 0) {
/*     */         
/* 192 */         this.logger.info("UniCommand::exec() uniBlockSize is 0 {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "exec" });
/* 193 */         UniJava.uniLog("UniCommand::exec() uniBlockSize is 0");
/* 194 */         this.uniStatus = j;
/* 195 */         while (j == 2)
/*     */         {
/* 197 */           this.logger.finest("UniCommand:exec() code == UniObjectsTokens.UVS_MORE {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "exec" });
/* 198 */           UniJava.uniLog("UniCommand:exec() code == UniObjectsTokens.UVS_MORE");
/* 199 */           j = doExecuteContinue(i);
/* 200 */           if (j == 2 || j == 0)
/* 201 */             this.commandOutput += this.nextBuffer; 
/* 202 */           this.uniStatus = j;
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 207 */         this.logger.info("UniCommand::exec() uniBlockSize is NOT 0 {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "exec" });
/* 208 */         UniJava.uniLog("UniCommand::exec() uniBlockSize is NOT 0");
/* 209 */         if (j == 2) {
/*     */           
/* 211 */           this.uniStatus = 2;
/* 212 */           j = 0;
/*     */         }
/*     */         else {
/*     */           
/* 216 */           this.uniStatus = j;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 221 */     UniJava.uniLog("Exit UniCommand::exec()");
/* 222 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "exec" });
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
/*     */   public int getServerSessionPid() throws UniCommandException {
/* 234 */     this.logger.finer("Enter", new Object[] { "getServerSessionPid" });
/* 235 */     synchronized (this) {
/*     */       
/* 237 */       checkEntryConditions(true, false);
/* 238 */       int i = doExecute(86, 0, "");
/*     */       
/* 240 */       this.logger.log(Level.FINER, "Exit: getServerSessionPid = {0}", new Object[] { Integer.valueOf(i), "getServerSessionPid" });
/*     */       
/* 242 */       return i;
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
/*     */   public int getAtSelected() {
/* 256 */     this.logger.finer("Enter", new Object[] { "getAtSelected" });
/* 257 */     UniJava.uniLog("Getting UniCommand::AtSelected property is " + this.uniAtSelected);
/* 258 */     this.logger.log(Level.FINER, "Exit: AtSelected = {0}", new Object[] { Integer.valueOf(this.uniAtSelected), "getAtSelected" });
/* 259 */     return this.uniAtSelected;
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
/*     */   public int getBlockSize() {
/* 272 */     this.logger.finer("Enter", new Object[] { "getBlockSize" });
/* 273 */     this.logger.log(Level.FINER, "Exit: BlockSize = {0}", new Object[] { Integer.valueOf(this.uniBlockSize), "getBlockSize" });
/* 274 */     UniJava.uniLog("Getting UniCommand::BlockSize property is " + this.uniBlockSize);
/*     */     
/* 276 */     return this.uniBlockSize;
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
/*     */   public String getCommand() {
/* 288 */     this.logger.finer("Enter", new Object[] { "getCommand" });
/* 289 */     this.logger.log(Level.FINER, "Exit: command = {0}", new Object[] { this.command, "getCommand" });
/* 290 */     UniJava.uniLog("Getting UniCommand::Command property is " + this.command);
/* 291 */     return this.command;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int status() {
/* 317 */     this.logger.finer("Enter", new Object[] { "status" });
/* 318 */     this.logger.log(Level.FINER, "Exit: status = {0}", new Object[] { Integer.valueOf(this.uniStatus), "status" });
/* 319 */     UniJava.uniLog("Getting UniCommand::Status property is " + this.uniStatus);
/* 320 */     return this.uniStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSystemReturnCode() {
/* 331 */     this.logger.finer("Enter", new Object[] { "getSystemReturnCode" });
/* 332 */     this.logger.log(Level.FINER, "Exit:SystemReturnCode = {0}", new Object[] { Integer.valueOf(this.uniAtSystemReturnCode), "getSystemReturnCode" });
/* 333 */     UniJava.uniLog("Getting UniCommand::SystemReturnCode property is " + this.uniAtSystemReturnCode);
/* 334 */     return this.uniAtSystemReturnCode;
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
/*     */   public void nextBlock() throws UniCommandException {
/* 353 */     this.logger.finer("Enter {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "nextBlock" });
/* 354 */     UniJava.uniLog("Enter UniCommand::nextBlock()");
/*     */     
/* 356 */     synchronized (this) {
/*     */       
/* 358 */       int i = 0;
/*     */ 
/*     */       
/* 361 */       checkEntryConditions(false, false);
/*     */       
/* 363 */       if (this.uniStatus != 2) {
/*     */ 
/*     */         
/* 366 */         UniCommandException uniCommandException = new UniCommandException(40005);
/* 367 */         String str = uniCommandException.getMessage() + " Source: " + uniCommandException.getCause() + " Method: UniCommand::nextBlock()";
/* 368 */         UniJava.uniLog(str);
/* 369 */         throw uniCommandException;
/*     */       } 
/*     */       
/* 372 */       this.uniAtSystemReturnCode = 0;
/* 373 */       this.uniAtSelected = 0;
/* 374 */       this.commandOutput = null;
/*     */       
/* 376 */       int j = getBlockSize();
/* 377 */       if (j == 0) {
/* 378 */         j = 8192;
/*     */       }
/*     */       
/* 381 */       i = doExecuteContinue(j);
/* 382 */       this.commandOutput = this.nextBuffer;
/*     */ 
/*     */       
/* 385 */       if (getBlockSize() == 0) {
/*     */         
/* 387 */         this.logger.finest("UniCommand::nextBlock() uniBlockSize is 0 {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "nextBlock" });
/* 388 */         UniJava.uniLog("UniCommand::nextBlock() uniBlockSize is 0");
/* 389 */         this.uniStatus = i;
/* 390 */         while (i == 2)
/*     */         {
/* 392 */           this.logger.finest("code == UniObjectsTokens.UVS_MORE {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "nextBlock" });
/* 393 */           UniJava.uniLog("UniCommand::nextBlock() code == UniObjectsTokens.UVS_MORE");
/* 394 */           i = doExecuteContinue(j);
/* 395 */           if (i == 2 || i == 0)
/* 396 */             this.commandOutput += this.nextBuffer; 
/* 397 */           this.uniStatus = i;
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 402 */         this.logger.finest("uniBlockSize is NOT 0 {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "nextBlock" });
/* 403 */         UniJava.uniLog("UniCommand::nextBlock() uniBlockSize is NOT 0");
/* 404 */         if (i == 2) {
/*     */           
/* 406 */           this.uniStatus = 2;
/* 407 */           i = 0;
/*     */         }
/*     */         else {
/*     */           
/* 411 */           this.uniStatus = i;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 416 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "nextBlock" });
/* 417 */     UniJava.uniLog("Exit UniCommand::nextBlock()");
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
/*     */   public void reply(String paramString) throws UniCommandException {
/* 433 */     this.logger.log(Level.FINER, "Enter: aReplyString = {0} {1}", new Object[] { paramString, UniUtils.getContextInfo(this.uniParentSession), "reply" });
/* 434 */     this.logger.log(Level.INFO, "Reply for command={0} {1}", new Object[] { this.command, UniUtils.getContextInfo(this.uniParentSession), "reply" });
/* 435 */     UniJava.uniLog("Enter UniCommand::reply( String aReplyString )");
/* 436 */     UniJava.uniLog("Reply when the Command Text: " + this.command);
/*     */     
/* 438 */     synchronized (this) {
/*     */ 
/*     */       
/* 441 */       checkEntryConditions(false, false);
/* 442 */       if (this.uniStatus != 1 && this.uniStatus != 39212) {
/*     */         
/* 444 */         UniCommandException uniCommandException = new UniCommandException(40006);
/* 445 */         String str = uniCommandException.getMessage() + " Source: " + uniCommandException.getCause() + " Method: UniCommand::reply( String aReplyString )";
/* 446 */         UniJava.uniLog(str);
/* 447 */         throw uniCommandException;
/*     */       } 
/*     */ 
/*     */       
/* 451 */       if (this.uniStatus == 39212) {
/*     */         
/* 453 */         if (paramString == null || !paramString.equals("Continue")) {
/*     */           
/* 455 */           UniCommandException uniCommandException = new UniCommandException(88890);
/* 456 */           throw uniCommandException;
/*     */         } 
/*     */         
/* 459 */         execContinue();
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 465 */       this.uniStatus = 0;
/*     */       
/* 467 */       int i = getBlockSize();
/* 468 */       int j = 0;
/*     */       
/* 470 */       if (i == 0) {
/* 471 */         i = 8192;
/*     */       }
/* 473 */       j = doInputReply(i, paramString);
/*     */ 
/*     */       
/* 476 */       if (getBlockSize() == 0) {
/*     */         
/* 478 */         this.logger.finest("uniBlockSize is 0 {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "reply" });
/* 479 */         UniJava.uniLog("UniCommand::reply( String aReplyString ) uniBlockSize is 0");
/* 480 */         this.uniStatus = j;
/* 481 */         while (j == 2) {
/*     */           
/* 483 */           this.logger.finest("code == UniObjectsTokens.UVS_MORE {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "reply" });
/* 484 */           UniJava.uniLog("UniCommand::reply( String aReplyString ) code == UniObjectsTokens.UVS_MORE");
/* 485 */           j = doExecuteContinue(i);
/* 486 */           if (j == 2 || j == 0)
/* 487 */             this.commandOutput += this.nextBuffer; 
/*     */         } 
/* 489 */         this.uniStatus = 0;
/*     */       }
/*     */       else {
/*     */         
/* 493 */         this.logger.finest("uniBlockSize is NOT 0 {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "reply" });
/* 494 */         UniJava.uniLog("UniCommand::reply( String aReplyString ) uniBlockSize is NOT 0");
/* 495 */         if (j == 2) {
/*     */           
/* 497 */           this.uniStatus = 2;
/* 498 */           j = 0;
/*     */         } 
/*     */       } 
/*     */       
/* 502 */       if (j == 1) {
/*     */         
/* 504 */         this.logger.finest("code == UniObjectsTokens.UVS_REPLY {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "reply" });
/* 505 */         UniJava.uniLog("UniCommand::reply( String aReplyString ) code == UniObjectsTokens.UVS_REPLY");
/* 506 */         this.uniStatus = 1;
/* 507 */         j = 0;
/*     */       } 
/*     */     } 
/*     */     
/* 511 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "reply" });
/* 512 */     UniJava.uniLog("Exit UniCommand::reply( String aReplyString )");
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
/*     */   public String response() {
/* 524 */     this.logger.finer("Enter {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "response" });
/* 525 */     this.logger.log(Level.FINER, "Exit: For Command = {0}, Response = {1} {2}", new Object[] { this.command, this.commandOutput, UniUtils.getContextInfo(this.uniParentSession), "response" });
/* 526 */     UniJava.uniLog("Getting Response when Command Text: " + this.command);
/* 527 */     return this.commandOutput;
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
/*     */   public void setBlockSize(int paramInt) {
/* 541 */     this.logger.log(Level.FINER, "Enter: aBlockSize = {0} {1}", new Object[] { Integer.valueOf(paramInt), UniUtils.getContextInfo(this.uniParentSession), "setBlockSize" });
/*     */     
/* 543 */     UniJava.uniLog("Setting UniCommand::BlockSize property is " + paramInt);
/* 544 */     synchronized (this) {
/* 545 */       if (paramInt < 0) {
/* 546 */         paramInt = 0;
/*     */       }
/* 548 */       this.uniBlockSize = paramInt;
/*     */     } 
/*     */     
/* 551 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "setBlockSize" });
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
/*     */   public void setCommand(String paramString) {
/* 564 */     this.logger.log(Level.FINER, "Enter: aCommand = {0} {1}", new Object[] { paramString, UniUtils.getContextInfo(this.uniParentSession) });
/* 565 */     UniJava.uniLog("Setting UniCommand::Command property is " + paramString);
/* 566 */     this.command = paramString;
/* 567 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession) });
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
/*     */   private int doExecute(int paramInt1, int paramInt2, String paramString) throws UniCommandException {
/* 582 */     this.logger.log(Level.FINER, "Enter: serverCommand = {0}, internalReadSize = {1}, inputReply = {2} {3}", new Object[] { Integer.valueOf(paramInt1), Integer.valueOf(paramInt2), paramString, UniUtils.getContextInfo(this.uniParentSession), "doExecute" });
/* 583 */     UniJava.uniLog("Command Text: " + this.command);
/* 584 */     this.logger.info("Command text:{0}", new Object[] { this.command, "doExecute" });
/* 585 */     int i = 0;
/*     */ 
/*     */     
/* 588 */     if (this.cmdTimeout > 0) {
/* 589 */       this.command += new String(new byte[] { 44, 44, 64 }) + this.cmdTimeout;
/*     */     }
/*     */     try {
/*     */       String str1, str2, str3;
/* 593 */       this.logger.log(Level.FINEST, "Command Text = {0} {1}", new Object[] { this.command, UniUtils.getContextInfo(this.uniParentSession), "doExecute" });
/* 594 */       this.outPacket.write(0, paramInt1);
/* 595 */       switch (paramInt1) {
/*     */         
/*     */         case 15:
/* 598 */           this.outPacket.write(1, paramInt2);
/* 599 */           this.outPacket.write(2, encode(this.command));
/* 600 */           this.commandOutput = null;
/*     */           break;
/*     */         case 66:
/* 603 */           this.outPacket.write(1, paramInt2);
/* 604 */           this.nextBuffer = null;
/*     */           break;
/*     */         case 67:
/* 607 */           this.commandOutput = null;
/* 608 */           str1 = paramString + "\n";
/* 609 */           this.outPacket.write(1, encode(str1));
/* 610 */           this.outPacket.write(2, paramInt2);
/*     */           break;
/*     */         
/*     */         case 86:
/*     */           break;
/*     */         default:
/* 616 */           uniCommandException = new UniCommandException("Illegal doExecute() serverCommand", 14022);
/* 617 */           str3 = uniCommandException.getMessage() + " Source: " + uniCommandException.getCause() + " Method: UniCommand::doExecute( int serverCommand, int internalReadSize, String inputReply )";
/* 618 */           UniJava.uniLog(str3);
/* 619 */           throw uniCommandException;
/*     */       } 
/*     */ 
/*     */       
/* 623 */       this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */       
/* 625 */       int j = this.inPacket.readInteger(0);
/* 626 */       UniCommandException uniCommandException = null;
/* 627 */       switch (j) {
/*     */         
/*     */         case 1:
/* 630 */           str2 = this.uniParentSession.decode(this.inPacket.readBytes(1), true);
/* 631 */           this.uniConnection.readPacketSpoofProxy(this.inPacket);
/* 632 */           this.uniAtSystemReturnCode = this.inPacket.readInteger(1);
/* 633 */           this.uniAtSelected = this.inPacket.readInteger(2);
/*     */           break;
/*     */         case 22002:
/* 636 */           str2 = this.uniParentSession.decode(this.inPacket.readBytes(1));
/* 637 */           i = 2;
/*     */           break;
/*     */         case 39119:
/* 640 */           str2 = this.uniParentSession.decode(this.inPacket.readBytes(1));
/* 641 */           i = 1;
/*     */           break;
/*     */         default:
/* 644 */           i = j;
/*     */           break;
/*     */       } 
/* 647 */       if (paramInt1 == 66) {
/* 648 */         this.nextBuffer = str2;
/*     */       } else {
/* 650 */         this.commandOutput = str2;
/*     */       } 
/* 652 */       return i;
/*     */     }
/* 654 */     catch (UniRPCException uniRPCException) {
/*     */ 
/*     */ 
/*     */       
/* 658 */       UniJava.uniLog(uniRPCException.getMessage());
/* 659 */       throw new UniCommandException(uniRPCException.getMessage(), uniRPCException.getErrorCode());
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
/*     */   private int doExecuteContinue(int paramInt) throws UniCommandException {
/* 674 */     return doExecute(66, paramInt, "");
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
/*     */   private int doInputReply(int paramInt, String paramString) throws UniCommandException {
/* 688 */     return doExecute(67, paramInt, paramString);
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
/*     */   private void checkEntryConditions(boolean paramBoolean1, boolean paramBoolean2) throws UniCommandException {
/* 705 */     if (paramBoolean1)
/*     */     {
/* 707 */       if (isCommandActive())
/*     */       {
/* 709 */         if (paramBoolean2) {
/*     */           
/* 711 */           UniCommandException uniCommandException = new UniCommandException(30114);
/* 712 */           String str = uniCommandException.getMessage() + " Source: " + uniCommandException.getCause() + "Method: UniCommand::checkEntryConditions()";
/* 713 */           UniJava.uniLog(str);
/* 714 */           throw uniCommandException;
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */     
/* 720 */     if (this.inPacket == null) {
/*     */       
/*     */       try {
/*     */         
/* 724 */         this.outPacket = new UniRPCPacket(this.uniConnection);
/* 725 */         this.inPacket = new UniRPCPacket(this.uniConnection);
/* 726 */         this.uniStatus = 0;
/*     */       }
/* 728 */       catch (UniRPCPacketException uniRPCPacketException) {
/*     */         
/* 730 */         UniCommandException uniCommandException = new UniCommandException(uniRPCPacketException.getErrorCode());
/* 731 */         String str = uniCommandException.getMessage() + " Source: " + uniCommandException.getCause() + "Method: UniCommand::checkEntryConditions()";
/* 732 */         UniJava.uniLog(str);
/* 733 */         throw uniCommandException;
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
/* 744 */   private String command = null;
/* 745 */   private String commandOutput = null;
/* 746 */   private String nextBuffer = null;
/*     */   
/* 748 */   private int uniReturnCode = 0;
/* 749 */   private int uniBlockSize = 0;
/* 750 */   private int uniAtSystemReturnCode = 0;
/* 751 */   private int uniAtSelected = 0;
/*     */ 
/*     */   
/* 754 */   private int cmdTimeout = -1;
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */