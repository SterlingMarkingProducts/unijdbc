/*     */ package asjava.uniobjects;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniTransaction
/*     */   extends UniBase
/*     */ {
/*     */   private static final int UVI_TRANS_START = 1;
/*     */   private static final int UVI_TRANS_COMMIT = 2;
/*     */   private static final int UVI_TRANS_ROLLBACK = 3;
/*     */   private static final int UVI_AT_TRANSACTION = 5;
/*     */   private static final int UVI_AT_TRANSACTION_LEVEL = 11;
/*     */   
/*     */   UniTransaction() throws UniTransactionException {
/*  48 */     throw new UniTransactionException(88889);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniTransaction(UniSession paramUniSession) throws UniTransactionException {
/*  59 */     this.logger.finer("Enter", new Object[0]);
/*  60 */     UniJava.uniLog("Enter UniTransaction::UniTransaction( UniSession aSession )");
/*  61 */     synchronized (this) {
/*     */       
/*  63 */       if (paramUniSession == null) {
/*     */         
/*  65 */         UniTransactionException uniTransactionException = new UniTransactionException(39120);
/*  66 */         String str = "UniTransaction::UniTransaction( UniSession aSession ) " + uniTransactionException.getMessage();
/*  67 */         UniJava.uniLog(str);
/*  68 */         throw uniTransactionException;
/*     */       } 
/*  70 */       this.uniParentSession = paramUniSession;
/*  71 */       this.uniConnection = paramUniSession.connection;
/*     */       
/*  73 */       this.isTransActive = false;
/*     */     } 
/*  75 */     UniJava.uniLog("Exit UniTransaction::UniTransaction( UniSession aSession )");
/*  76 */     this.logger.finer("Exit", new Object[0]);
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
/*     */   public void commit() throws UniTransactionException {
/*  89 */     this.logger.finer("Enter", new Object[0]);
/*  90 */     UniJava.uniLog("Enter UniTransaction::commit()");
/*  91 */     this.uniReturnCode = serverTransaction(2);
/*  92 */     UniJava.uniLog("Exit UniTransaction::commit()");
/*  93 */     this.logger.finer("Exit", new Object[0]);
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
/*     */   public int getLevel() throws UniTransactionException {
/* 106 */     this.logger.finer("Enter", new Object[0]);
/* 107 */     UniJava.uniLog("Enter UniTransaction::getLevel()");
/* 108 */     synchronized (this) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 114 */       if (isCommandActive())
/*     */       {
/* 116 */         throw new UniTransactionException(30114);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 122 */         String str = this.uniParentSession.getValue(11);
/* 123 */         this.logger.finest("Exit: level = {0}", new Object[] { str });
/* 124 */         return Integer.parseInt(str);
/*     */       }
/* 126 */       catch (UniSessionException uniSessionException) {
/*     */         
/* 128 */         UniTransactionException uniTransactionException = new UniTransactionException(uniSessionException.getErrorCode());
/* 129 */         String str = uniTransactionException.getMessage() + " Source: " + uniTransactionException.getCause() + " Method: UniTransaction::getLevel()";
/* 130 */         UniJava.uniLog(str);
/* 131 */         throw uniTransactionException;
/*     */       }
/* 133 */       catch (Exception exception) {
/*     */         
/* 135 */         this.logger.warning("Exit: Exception occurs:{0} return level = 0", new Object[] { exception });
/* 136 */         UniJava.uniLog(exception.getMessage());
/* 137 */         return 0;
/*     */       } finally {
/* 139 */         UniJava.uniLog("Exit UniTransaction::getLevel()");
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
/*     */   public boolean isActive() throws UniTransactionException {
/* 154 */     this.logger.finer("Enter", new Object[0]);
/* 155 */     UniJava.uniLog("Enter UniTransaction::isActive()");
/*     */     
/* 157 */     synchronized (this) {
/*     */       String str;
/*     */ 
/*     */       
/* 161 */       if (isCommandActive()) {
/*     */         
/* 163 */         UniTransactionException uniTransactionException = new UniTransactionException(30114);
/* 164 */         String str1 = uniTransactionException.getMessage() + " Source: " + uniTransactionException.getCause() + " Method: UniTransaction::isActive()";
/* 165 */         UniJava.uniLog(str1);
/* 166 */         throw uniTransactionException;
/*     */       } 
/*     */       
/*     */       try {
/* 170 */         str = this.uniParentSession.getValue(5);
/*     */       }
/* 172 */       catch (UniSessionException uniSessionException) {
/*     */         
/* 174 */         UniTransactionException uniTransactionException = new UniTransactionException(uniSessionException.getErrorCode());
/* 175 */         String str1 = uniTransactionException.getMessage() + " Source: " + uniTransactionException.getCause() + " Method: UniTransaction::isActive()";
/* 176 */         UniJava.uniLog(str1);
/* 177 */         throw uniTransactionException;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 182 */       if (str.equals("") || str.equals("0")) {
/* 183 */         this.isTransActive = false;
/*     */       } else {
/* 185 */         this.isTransActive = true;
/*     */       } 
/* 187 */       this.logger.finer("Exit: isActive = {0}", new Object[] { Boolean.valueOf(this.isTransActive) });
/* 188 */       UniJava.uniLog("Exit UniTransaction::isActive()");
/* 189 */       return this.isTransActive;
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
/*     */   public void rollback() throws UniTransactionException {
/* 202 */     this.logger.finer("Enter", new Object[0]);
/* 203 */     UniJava.uniLog("Enter UniTransaction::rollback()");
/* 204 */     this.uniReturnCode = serverTransaction(3);
/* 205 */     UniJava.uniLog("Exit UniTransaction::rollback()");
/* 206 */     this.logger.finer("Exit", new Object[0]);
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
/*     */   public void begin() throws UniTransactionException {
/* 219 */     this.logger.finer("Enter", new Object[0]);
/* 220 */     UniJava.uniLog("Enter UniTransaction::Begin()");
/* 221 */     this.uniReturnCode = serverTransaction(1);
/* 222 */     UniJava.uniLog("Exit UniTransaction::Begin()");
/* 223 */     this.logger.finer("Exit", new Object[0]);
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
/*     */   private int serverTransaction(int paramInt) throws UniTransactionException {
/* 240 */     this.logger.finer("Enter: aKey = {0}", new Object[] { Integer.valueOf(paramInt) });
/*     */     
/* 242 */     UniJava.uniLog("Enter UniTransaction::serverTransaction( int aKey )");
/* 243 */     synchronized (this) {
/*     */       
/* 245 */       if (isCommandActive()) {
/*     */         
/* 247 */         UniTransactionException uniTransactionException = new UniTransactionException(30114);
/* 248 */         String str = uniTransactionException.getMessage() + " Source: " + uniTransactionException.getCause() + " Method: UniTransaction::serverTransaction( int aKey )";
/*     */         
/* 250 */         UniJava.uniLog(str);
/* 251 */         throw uniTransactionException;
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 256 */         if (this.inPacket == null || this.outPacket == null) {
/*     */           
/* 258 */           this.inPacket = new UniRPCPacket(this.uniConnection);
/* 259 */           this.outPacket = new UniRPCPacket(this.uniConnection);
/*     */         } 
/*     */         
/* 262 */         this.outPacket.write(0, 57);
/* 263 */         this.outPacket.write(1, paramInt);
/*     */         
/* 265 */         this.uniConnection.call(this.outPacket, this.inPacket);
/*     */         
/* 267 */         this.uniReturnCode = this.inPacket.readInteger(0);
/* 268 */         if (this.uniReturnCode != 0) {
/* 269 */           this.uniStatus = this.inPacket.readInteger(1);
/*     */         } else {
/* 271 */           this.uniStatus = 0;
/* 272 */         }  UniJava.uniLog("UniTransaction::serverTransaction( int aKey ) " + this.uniReturnCode);
/* 273 */         UniJava.uniLog("Exit UniTransaction::serverTransaction( int aKey )");
/* 274 */         this.logger.finer("Exit: return code = {0}", new Object[] { Integer.valueOf(this.uniReturnCode) });
/* 275 */         return this.uniReturnCode;
/*     */       }
/* 277 */       catch (UniRPCException uniRPCException) {
/*     */ 
/*     */         
/* 280 */         UniJava.uniLog(uniRPCException.getMessage());
/* 281 */         throw new UniTransactionException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isTransActive = false;
/*     */ 
/*     */ 
/*     */   
/* 294 */   private int uniReturnCode = 0;
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniTransaction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */