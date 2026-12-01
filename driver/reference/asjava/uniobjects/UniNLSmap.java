/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniContext;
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
/*     */ public class UniNLSmap
/*     */   extends UniBase
/*     */ {
/*     */   UniNLSmap() throws UniNLSException {
/*  42 */     throw new UniNLSException(88889);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniNLSmap(UniSession paramUniSession) {
/*  53 */     this.context = new UniContext(paramUniSession);
/*     */ 
/*     */     
/*  56 */     (new Object[2])[0] = this.context; this; this.logger.finer("Enter{0}", new Object[] { null, "<init>" });
/*  57 */     UniJava.uniLog("Enter UniNLSmap::UniNLSmap(UniSession aSession)");
/*     */     
/*  59 */     synchronized (this) {
/*  60 */       this.uniParentSession = paramUniSession;
/*  61 */       this.uniConnection = this.uniParentSession.connection;
/*  62 */       this.nlsMarkChars = new String[6];
/*  63 */       this.nlsMarkBytes = new byte[6];
/*  64 */       this.inPacket = null;
/*  65 */       this.outPacket = null;
/*  66 */       this.clientName = null;
/*     */     } 
/*     */     
/*  69 */     UniJava.uniLog("Exit UniNLSmap::UniNLSmap(UniSession aSession)");
/*  70 */     this; this.logger.finer("Exit", new Object[] { "<init>" });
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
/*     */   public void setName(Object paramObject) throws UniNLSException {
/*  86 */     this.logger.finer("Enter: aName = {0}{1}", new Object[] { paramObject, this.context, "setName" });
/*     */     
/*  88 */     synchronized (this) {
/*     */       
/*  90 */       String str = paramObject.toString();
/*  91 */       this.clientName = str;
/*     */ 
/*     */       
/*  94 */       checkEntryConditions();
/*     */       
/*     */       try {
/*  97 */         this.outPacket.write(0, 70);
/*  98 */         this.outPacket.write(1, encode(str));
/*     */         
/* 100 */         this.uniConnection.call(this.outPacket, this.inPacket);
/* 101 */         int i = this.inPacket.readInteger(0);
/* 102 */         if (i != 0) {
/* 103 */           UniNLSException uniNLSException = new UniNLSException(i);
/* 104 */           String str1 = uniNLSException.getMessage() + " Source: " + uniNLSException.getCause() + " Method: setName(Object aName)";
/* 105 */           UniJava.uniLog(str1);
/* 106 */           throw uniNLSException;
/*     */         } 
/*     */         
/* 109 */         this.uniStatus = this.inPacket.readInteger(1);
/*     */         
/*     */         byte b;
/* 112 */         for (b = 0; b < 6; b++) {
/* 113 */           this.nlsMarkChars[6 - b - 1] = this.uniParentSession
/* 114 */             .decode(this.inPacket.readBytes(2 + b));
/*     */         }
/*     */         
/* 117 */         for (b = 0; b < 6; b++) {
/* 118 */           this.nlsMarkBytes[6 - b - 1] = this.inPacket
/* 119 */             .readBytes(2 + b)[0];
/*     */         }
/*     */ 
/*     */         
/* 123 */         if (this.nlsMarkBytes[0] == -1 && this.nlsMarkBytes[1] == -1) {
/*     */           
/* 125 */           for (b = 0; b < 5; b++)
/* 126 */             this.nlsMarkBytes[b] = (byte)(255 - b); 
/* 127 */           this.nlsMarkBytes[b] = Byte.MIN_VALUE;
/*     */         } 
/*     */ 
/*     */         
/* 131 */         this.uniParentSession.setMarks(this.nlsMarkChars);
/* 132 */         this.uniParentSession.setByteMarks(this.nlsMarkBytes);
/*     */       
/*     */       }
/* 135 */       catch (UniRPCException uniRPCException) {
/*     */         
/* 137 */         UniJava.uniLog(uniRPCException.getMessage());
/* 138 */         throw new UniNLSException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     this.logger.finer("Exit", new Object[] { "setName" });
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
/*     */   public String getClientNames() {
/* 156 */     this.logger.finer("Enter{0}", new Object[] { this.context, "getClientNames" });
/* 157 */     this.logger.finer("Exit: get clientName = {0}", new Object[] { this.clientName, "getClientNames" });
/* 158 */     UniJava.uniLog("UniNLSMap::ClientNames property " + this.clientName);
/* 159 */     return this.clientName;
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
/*     */   public String getServerNames() throws UniNLSException {
/* 175 */     this.logger.finer("Enter{0}", new Object[] { this.context, "getServerNames" });
/*     */     
/* 177 */     synchronized (this) {
/*     */ 
/*     */       
/* 180 */       checkEntryConditions();
/*     */       
/*     */       try {
/* 183 */         this.outPacket.write(0, 71);
/*     */         
/* 185 */         this.uniConnection.call(this.outPacket, this.inPacket);
/* 186 */         int i = this.inPacket.readInteger(0);
/* 187 */         if (i != 0) {
/* 188 */           UniNLSException uniNLSException = new UniNLSException(i);
/* 189 */           String str1 = uniNLSException.getMessage() + " Source: " + uniNLSException.getCause() + " Method: UniNLSmap::getServerNames()";
/* 190 */           UniJava.uniLog(str1);
/* 191 */           throw uniNLSException;
/*     */         } 
/* 193 */         String str = this.uniParentSession.decode(this.inPacket.readBytes(1));
/* 194 */         UniJava.uniLog("UniNLSmap::ServerNames property" + str);
/*     */         
/* 196 */         this.logger.finer("Exit: ServerNames = {0}", new Object[] { str, "getServerNames" });
/* 197 */         return str;
/*     */       }
/* 199 */       catch (UniRPCException uniRPCException) {
/*     */         
/* 201 */         UniJava.uniLog(uniRPCException.getMessage());
/* 202 */         throw new UniNLSException(uniRPCException.getErrorCode());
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
/*     */   public String getMarkCharacter(int paramInt) throws UniNLSException {
/* 217 */     this.logger.finer("Enter: aTokenVal = {0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "getMarkCharacter" });
/*     */     
/* 219 */     synchronized (this) {
/*     */ 
/*     */       
/* 222 */       if (paramInt < 0 || paramInt > 6)
/*     */       {
/* 224 */         throw new UniNLSException(14022);
/*     */       }
/*     */       
/* 227 */       this.logger.finer("Exit: get ValueMark = {0}", new Object[] { this.nlsMarkChars[paramInt], "getMarkCharacter" });
/*     */       
/* 229 */       return this.nlsMarkChars[paramInt];
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void checkEntryConditions() throws UniNLSException {
/* 235 */     if (isCommandActive()) {
/* 236 */       UniNLSException uniNLSException = new UniNLSException(30114);
/* 237 */       String str = uniNLSException.getMessage() + " Source: " + uniNLSException.getCause() + " Method: UniNLSMap::checkEntryConditions()";
/* 238 */       UniJava.uniLog(str);
/* 239 */       throw uniNLSException;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 244 */     if (this.inPacket == null) {
/*     */       try {
/* 246 */         this.outPacket = new UniRPCPacket(this.uniConnection);
/* 247 */         this.inPacket = new UniRPCPacket(this.uniConnection);
/* 248 */         this.uniStatus = 0;
/* 249 */       } catch (UniRPCPacketException uniRPCPacketException) {
/* 250 */         UniNLSException uniNLSException = new UniNLSException(uniRPCPacketException.getErrorCode());
/* 251 */         String str = uniNLSException.getMessage() + " Source: " + uniNLSException.getCause() + " Method: UniNLSMap::checkEntryConditions()";
/* 252 */         UniJava.uniLog(str);
/* 253 */         throw uniNLSException;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/* 258 */   private UniContext context = null;
/*     */   private String[] nlsMarkChars;
/*     */   private byte[] nlsMarkBytes;
/*     */   private String clientName;
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniNLSmap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */