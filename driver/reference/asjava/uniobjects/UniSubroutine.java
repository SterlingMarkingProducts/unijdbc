/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniDynArray;
/*     */ import asjava.uniclientlibs.UniString;
/*     */ import asjava.uniclientlibs.UniUtils;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniSubroutine
/*     */   extends UniBase
/*     */ {
/*     */   private static final int UVSUB_INIT_SEND_ARGS = 3;
/*     */   private static final int UVSUB_INIT_RETURN_ARGS = 1;
/*     */   private static final int UVSUB_MAX_ARGS = 1024;
/*     */   private UniString[] uniInputArgArray;
/*     */   private UniString[] uniOutputArgArray;
/*     */   private String uniRoutineName;
/*     */   private int uniReturnCode;
/*     */   private int uniNumArgs;
/*     */   
/*     */   UniSubroutine() throws UniSubroutineException {
/*  47 */     throw new UniSubroutineException(88889);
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
/*     */   UniSubroutine(UniSession paramUniSession, Object paramObject, int paramInt) throws UniSubroutineException {
/*  62 */     (new Object[4])[0] = paramObject; (new Object[4])[1] = Integer.valueOf(paramInt); (new Object[4])[2] = UniUtils.getContextInfo(this.uniParentSession); this; this.logger.finer("Enter: aSubName = {0}, aNumArgs = {1} {2}", new Object[] { null, null, null, "<init>" });
/*     */     
/*  64 */     UniJava.uniLog("Enter UniSubroutine::UniSubroutine( UniSession aSession, Object aSubName, int aNumArgs )");
/*  65 */     synchronized (this) {
/*     */       
/*  67 */       if (paramInt < 0) paramInt = 1; 
/*  68 */       if (paramInt > 1024) paramInt = 1024; 
/*  69 */       if (paramUniSession == null) {
/*     */         
/*  71 */         UniSubroutineException uniSubroutineException = new UniSubroutineException(39120);
/*     */         
/*  73 */         String str = "UniSubroutine::UniSubroutine( UniSession aSession, Object aSubName, int aNumArgs ) " + uniSubroutineException.getMessage();
/*  74 */         UniJava.uniLog(str);
/*  75 */         throw uniSubroutineException;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  80 */       this.uniParentSession = paramUniSession;
/*  81 */       this.uniConnection = paramUniSession.connection;
/*     */ 
/*     */       
/*  84 */       setRoutineName(paramObject);
/*  85 */       this.uniNumArgs = paramInt;
/*     */ 
/*     */       
/*  88 */       this.uniInputArgArray = new UniString[this.uniNumArgs];
/*  89 */       this.uniOutputArgArray = new UniString[this.uniNumArgs];
/*     */ 
/*     */       
/*  92 */       for (byte b = 0; b < this.uniNumArgs; b++) {
/*     */         
/*  94 */         this.uniInputArgArray[b] = new UniString(paramUniSession);
/*  95 */         this.uniOutputArgArray[b] = new UniString(paramUniSession);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 102 */       this.uniReturnCode = 0;
/*     */ 
/*     */       
/* 105 */       this.uniEncryptionType = this.uniParentSession.getDefaultEncryptionType();
/* 106 */       UniJava.uniLog("Exit UniSubroutine::UniSubroutine( UniSession aSession, Object aSubName, int aNumArgs )");
/*     */     } 
/*     */     
/* 109 */     (new Object[2])[0] = UniUtils.getContextInfo(this.uniParentSession); this; this.logger.finer("Exit {0}", new Object[] { null, "<init>" });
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
/*     */   public void call() throws UniSubroutineException {
/* 122 */     this.logger.finer("Enter", new Object[] { "call" });
/* 123 */     UniJava.uniLog("Enter UniSubroutine::call()");
/* 124 */     UniJava.uniLog("Subroutine Name:" + this.uniRoutineName + " Arg Count: " + this.uniNumArgs);
/*     */     
/* 126 */     synchronized (this) {
/* 127 */       this.logger.finest("Call subroutine Name:{0}, arg count:{1} {2}", new Object[] { this.uniRoutineName, Integer.valueOf(this.uniNumArgs), UniUtils.getContextInfo(this.uniParentSession), "call" });
/*     */       
/* 129 */       if (isCommandActive()) {
/*     */         
/* 131 */         UniSubroutineException uniSubroutineException = new UniSubroutineException(30114);
/* 132 */         String str = uniSubroutineException.getMessage() + " Source: " + uniSubroutineException.getCause() + " Method: UniSubroutine::call()";
/* 133 */         UniJava.uniLog(str);
/* 134 */         throw uniSubroutineException;
/*     */       } 
/*     */ 
/*     */       
/* 138 */       if (this.uniRoutineName == null || this.uniRoutineName.equals("")) {
/*     */         
/* 140 */         UniSubroutineException uniSubroutineException = new UniSubroutineException(30105);
/* 141 */         String str = uniSubroutineException.getMessage() + " Source: " + uniSubroutineException.getCause() + " Method: UniSubroutine::call()";
/* 142 */         UniJava.uniLog(str);
/* 143 */         throw uniSubroutineException;
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 148 */         byte b1 = 3;
/*     */         
/* 150 */         if (this.inPacket == null || this.outPacket == null) {
/*     */           
/* 152 */           this.inPacket = new UniRPCPacket(this.uniConnection);
/* 153 */           this.outPacket = new UniRPCPacket(this.uniConnection);
/*     */         } 
/*     */ 
/*     */         
/* 157 */         this.outPacket.write(0, 52);
/* 158 */         this.outPacket.write(1, this.uniNumArgs);
/* 159 */         this.outPacket.write(2, encode(this.uniRoutineName));
/*     */         
/*     */         byte b2;
/* 162 */         for (b2 = 0; b2 < this.uniNumArgs; b2++) {
/*     */           
/* 164 */           this.logger.finest("Arg{0} = {1} {2}\n", new Object[] { Integer.valueOf(b2), this.uniInputArgArray[b2], UniUtils.getContextInfo(this.uniParentSession), "call" });
/* 165 */           this.outPacket.write(b1, this.uniInputArgArray[b2].getBytes());
/* 166 */           b1++;
/*     */         } 
/*     */         
/* 169 */         this.uniConnection.call(this.outPacket, this.inPacket, (byte)this.uniEncryptionType);
/*     */ 
/*     */         
/* 172 */         this.uniReturnCode = this.inPacket.readInteger(0);
/*     */ 
/*     */         
/* 175 */         if (this.uniReturnCode != 0) {
/*     */           
/* 177 */           UniSubroutineException uniSubroutineException = new UniSubroutineException(this.uniReturnCode);
/* 178 */           String str = uniSubroutineException.getMessage() + " Source: " + uniSubroutineException.getCause() + " Method: UniSubroutine::call()";
/* 179 */           UniJava.uniLog(str);
/* 180 */           throw uniSubroutineException;
/*     */         } 
/*     */ 
/*     */         
/* 184 */         b1 = 1;
/* 185 */         for (b2 = 0; b2 < this.uniNumArgs; b2++)
/*     */         {
/* 187 */           this.uniOutputArgArray[b2].setValue(this.inPacket.readBytes(b1));
/* 188 */           this.logger.finest("Output{0} = {1} {2}\n", new Object[] { Integer.valueOf(b2), this.uniOutputArgArray[b2], UniUtils.getContextInfo(this.uniParentSession), "call" });
/* 189 */           b1++;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 194 */       catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 197 */         UniJava.uniLog(uniRPCException.getMessage());
/* 198 */         throw new UniSubroutineException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 202 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "call" });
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
/*     */   public String getArg(int paramInt) throws UniSubroutineException {
/* 217 */     this.logger.finer("Enter: aArgNum = {0} {1}", new Object[] { Integer.valueOf(paramInt), UniUtils.getContextInfo(this.uniParentSession), "getArg" });
/*     */     
/* 219 */     if (paramInt < 0 || paramInt >= this.uniNumArgs)
/*     */     {
/* 221 */       throw new UniSubroutineException(40003);
/*     */     }
/*     */     
/* 224 */     this.logger.finer("Exit: get value = {0} {1}", new Object[] { this.uniOutputArgArray[paramInt], UniUtils.getContextInfo(this.uniParentSession), "getArg" });
/* 225 */     return this.uniOutputArgArray[paramInt].toString();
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
/*     */   public UniDynArray getArgDynArray(int paramInt) throws UniSubroutineException {
/* 240 */     this.logger.finer("Enter: aArgNum = {0} {1}", new Object[] { Integer.valueOf(paramInt), UniUtils.getContextInfo(this.uniParentSession), "getArgDynArray" });
/* 241 */     UniJava.uniLog("Enter UniSubroutine::getArgDynArray( int aArgNum )");
/*     */     
/* 243 */     if (paramInt < 0 || paramInt >= this.uniNumArgs) {
/*     */       
/* 245 */       UniSubroutineException uniSubroutineException = new UniSubroutineException(40003);
/* 246 */       String str = uniSubroutineException.getMessage() + " Source: " + uniSubroutineException.getCause() + " Method: UniSubroutine::getArgDynArray( int aArgNum )";
/* 247 */       UniJava.uniLog(str);
/* 248 */       throw uniSubroutineException;
/*     */     } 
/* 250 */     this.logger.finer("Exit: get value = {0} {1}", new Object[] { this.uniOutputArgArray[paramInt], UniUtils.getContextInfo(this.uniParentSession), "getArgDynArray" });
/* 251 */     UniJava.uniLog("Exit UniSubroutine::getArgDynArray( int aArgNum )");
/* 252 */     return new UniDynArray(this.uniOutputArgArray[paramInt]);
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
/*     */   public int getNumArgs() {
/* 264 */     return this.uniNumArgs;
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
/*     */   public String getRoutineName() {
/* 276 */     return this.uniRoutineName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetArgs() {
/* 286 */     this.logger.finer("Enter {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "resetArgs" });
/* 287 */     UniJava.uniLog("Enter UniSubroutine::resetArgs()");
/* 288 */     synchronized (this) {
/* 289 */       for (byte b = 0; b < this.uniNumArgs; b++)
/*     */       {
/* 291 */         this.uniOutputArgArray[b].setValue(this.uniInputArgArray[b]);
/*     */       }
/*     */     } 
/* 294 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "resetArgs" });
/* 295 */     UniJava.uniLog("Exit UniSubroutine::resetArgs()");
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
/*     */   public void setArg(int paramInt, Object paramObject) throws UniSubroutineException {
/* 309 */     this.logger.finer("Enter: aArgNum = {0} aArgVal = {1} {2}", new Object[] { Integer.valueOf(paramInt), paramObject, UniUtils.getContextInfo(this.uniParentSession), "setArg" });
/* 310 */     UniJava.uniLog("Enter UniSubroutine::setArg( int aArgNum, Object aArgVal )");
/* 311 */     synchronized (this) {
/* 312 */       if (paramInt < 0 || paramInt >= this.uniNumArgs) {
/*     */         
/* 314 */         UniSubroutineException uniSubroutineException = new UniSubroutineException(40003);
/* 315 */         String str = uniSubroutineException.getMessage() + " Source: " + uniSubroutineException.getCause() + " Method: UniSubroutine::setArg( int aArgNum, Object aArgVal )";
/*     */         
/* 317 */         UniJava.uniLog(str);
/* 318 */         throw uniSubroutineException;
/*     */       } 
/*     */       
/* 321 */       if (paramObject instanceof UniString) {
/*     */         
/* 323 */         this.uniInputArgArray[paramInt].setValue(paramObject);
/* 324 */         this.uniOutputArgArray[paramInt].setValue(paramObject);
/*     */       } else {
/* 326 */         this.uniInputArgArray[paramInt].setValue(paramObject.toString());
/* 327 */         this.uniOutputArgArray[paramInt].setValue(paramObject.toString());
/*     */       } 
/*     */     } 
/* 330 */     UniJava.uniLog("Exit UniSubroutine::setArg( int aArgNum, Object aArgVal )");
/* 331 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "setArg" });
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
/*     */   public void setNumArgs(int paramInt) throws UniSubroutineException {
/* 344 */     this.logger.finer("Enter: aNumArgs = {0} {1}", new Object[] { Integer.valueOf(paramInt), UniUtils.getContextInfo(this.uniParentSession), "setNumArgs" });
/* 345 */     if (paramInt < 0 || paramInt > 1024)
/*     */     {
/* 347 */       throw new UniSubroutineException(40003);
/*     */     }
/*     */     
/* 350 */     this.uniNumArgs = paramInt;
/* 351 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "setNumArgs" });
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
/*     */   public void setRoutineName(Object paramObject) {
/* 363 */     this.logger.finer("Enter: aRoutineName = {0} {1}", new Object[] { paramObject, UniUtils.getContextInfo(this.uniParentSession), "setRoutineName" });
/* 364 */     this.uniRoutineName = paramObject.toString();
/* 365 */     this.logger.finer("Exit {0}", new Object[] { UniUtils.getContextInfo(this.uniParentSession), "setRoutineName" });
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniSubroutine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */