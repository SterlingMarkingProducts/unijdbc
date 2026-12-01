/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniContext;
/*     */ import asjava.uniclientlibs.UniDynArray;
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
/*     */ public class UniNLSlocale
/*     */   extends UniBase
/*     */ {
/*  42 */   UniContext context = null;
/*     */   private String[] clientArray;
/*     */   
/*     */   UniNLSlocale() throws UniNLSException {
/*  46 */     throw new UniNLSException(88889);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniNLSlocale(UniSession paramUniSession) {
/*  56 */     this.context = new UniContext(paramUniSession);
/*     */ 
/*     */     
/*  59 */     (new Object[2])[0] = this.context; this; this.logger.finer("Enter{0}", new Object[] { null, "<init>" });
/*  60 */     UniJava.uniLog("Enter UniNLSlocale::UniNLSlocale( UniSession aSession )");
/*     */     
/*  62 */     synchronized (this) {
/*  63 */       this.uniParentSession = paramUniSession;
/*  64 */       this.uniConnection = this.uniParentSession.connection;
/*  65 */       this.inPacket = null;
/*  66 */       this.outPacket = null;
/*     */       
/*  68 */       this.clientArray = new String[6];
/*     */     } 
/*     */     
/*  71 */     (new Object[2])[0] = this.context; this; this.logger.finer("Exit{0}", new Object[] { null, "<init>" });
/*  72 */     UniJava.uniLog("Exit UniNLSlocale::UniNLSlocale( UniSession aSession )");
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
/*     */   public UniDynArray getClientNames() {
/*  86 */     this.logger.finer("Enter{0}", new Object[] { this.context, "getClientNames" });
/*     */     
/*  88 */     synchronized (this) {
/*     */       
/*  90 */       UniDynArray uniDynArray = new UniDynArray(this.uniParentSession);
/*     */       
/*  92 */       for (byte b = 1; b <= 5; b++)
/*     */       {
/*  94 */         uniDynArray.insert(b, this.clientArray[b]);
/*     */       }
/*     */       
/*  97 */       this.logger.finer("Exit: get ClientName = {0}{1}", new Object[] { uniDynArray, this.context, "getClientNames" });
/*     */       
/*  99 */       return uniDynArray;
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
/*     */   public UniDynArray getServerNames() throws UniNLSException {
/* 114 */     this.logger.finer("Enter{0}", new Object[] { this.context, "getServerNames" });
/*     */     
/* 116 */     synchronized (this) {
/*     */       
/* 118 */       UniDynArray uniDynArray = new UniDynArray(this.uniParentSession);
/*     */       
/* 120 */       for (byte b = 1; b <= 5; b++)
/*     */       {
/* 122 */         uniDynArray.insert(b, getLocaleName(b));
/*     */       }
/*     */       
/* 125 */       this.logger.finer("Exit: get ServerName = {0}{1}", new Object[] { uniDynArray, this.context, "getServerNames" });
/*     */       
/* 127 */       UniJava.uniLog("UniNLSlocal::ServerNames() property " + uniDynArray.toString());
/* 128 */       return uniDynArray;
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
/*     */   
/*     */   public void setName(Object paramObject, int paramInt) throws UniNLSException {
/* 149 */     this.logger.finer("Enter: aName = {0}, anIndex = {1}{2}", new Object[] { paramObject, Integer.valueOf(paramInt), this.context, "setName" });
/*     */     
/* 151 */     UniJava.uniLog("Enter UniNLSlocale::setName( Object aName, int anIndex )");
/* 152 */     synchronized (this) {
/*     */       
/* 154 */       if (paramInt < 1 || paramInt > 5) {
/* 155 */         throw new UniNLSException(14022);
/*     */       }
/* 157 */       String str = paramObject.toString();
/* 158 */       this.clientArray[paramInt] = str;
/*     */ 
/*     */       
/* 161 */       checkEntryConditions();
/*     */ 
/*     */       
/*     */       try {
/* 165 */         this.outPacket.write(0, 72);
/* 166 */         this.outPacket.write(1, paramInt);
/* 167 */         this.outPacket.write(2, encode(str));
/*     */         
/* 169 */         this.uniConnection.call(this.outPacket, this.inPacket);
/*     */         
/* 171 */         int i = this.inPacket.readInteger(0);
/* 172 */         if (i != 0) {
/*     */           
/* 174 */           UniNLSException uniNLSException = new UniNLSException(i);
/* 175 */           String str1 = uniNLSException.getMessage() + " Source: " + uniNLSException.getCause() + " Method: UniNLSlocale::setName( Object aName, int anIndex )";
/*     */           
/* 177 */           UniJava.uniLog(str1);
/* 178 */           throw uniNLSException;
/*     */         } 
/*     */ 
/*     */         
/* 182 */         this.uniStatus = this.inPacket.readInteger(1);
/*     */       
/*     */       }
/* 185 */       catch (UniRPCException uniRPCException) {
/*     */         
/* 187 */         this.uniStatus = 0;
/*     */         
/* 189 */         UniJava.uniLog(uniRPCException.getMessage());
/* 190 */         throw new UniNLSException(uniRPCException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */     
/* 194 */     UniJava.uniLog("Exit UniNLSlocale::setName( Object aName, int anIndex )");
/* 195 */     this.logger.finer("Exit", new Object[] { "setName" });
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
/*     */   public void setName(Object paramObject) throws UniNLSException {
/* 213 */     this.logger.finer("Enter: aName = {0}{1}", new Object[] { paramObject, this.context, "setName" });
/*     */     
/* 215 */     synchronized (this) {
/*     */       
/* 217 */       UniDynArray uniDynArray = new UniDynArray(this.uniParentSession, paramObject.toString());
/* 218 */       if (uniDynArray.dcount() == 5) {
/*     */         
/* 220 */         for (byte b = 1; b <= 5; b++)
/*     */         {
/* 222 */           setName(uniDynArray.extract(b), b);
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 227 */         for (byte b = 1; b <= 5; b++)
/*     */         {
/* 229 */           setName(paramObject, b);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 234 */     this.logger.finer("Exit", new Object[] { "setName" });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String getLocaleName(int paramInt) throws UniNLSException {
/* 240 */     this.logger.finer("Enter: localeKey = {0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "getLocaleName" });
/*     */     
/* 242 */     String str = null;
/*     */     
/* 244 */     checkEntryConditions();
/*     */ 
/*     */     
/*     */     try {
/* 248 */       this.outPacket.write(0, 73);
/* 249 */       this.outPacket.write(1, paramInt);
/*     */       
/* 251 */       this.uniConnection.call(this.outPacket, this.inPacket);
/*     */       
/* 253 */       int i = this.inPacket.readInteger(0);
/* 254 */       if (i != 0)
/*     */       {
/* 256 */         throw new UniNLSException(i);
/*     */       }
/*     */ 
/*     */       
/* 260 */       str = decode(this.inPacket.readBytes(1));
/*     */     
/*     */     }
/* 263 */     catch (UniRPCException uniRPCException) {
/*     */ 
/*     */       
/* 266 */       throw new UniNLSException(uniRPCException.getErrorCode());
/*     */     } 
/*     */     
/* 269 */     this.logger.finer("Exit: localeName = {0}", new Object[] { str, "getLocaleName" });
/* 270 */     return str;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void checkEntryConditions() throws UniNLSException {
/* 276 */     if (isCommandActive())
/*     */     {
/* 278 */       throw new UniNLSException(30114);
/*     */     }
/*     */ 
/*     */     
/* 282 */     if (this.inPacket == null)
/*     */       
/*     */       try {
/*     */         
/* 286 */         this.outPacket = new UniRPCPacket(this.uniConnection);
/* 287 */         this.inPacket = new UniRPCPacket(this.uniConnection);
/* 288 */         this.uniStatus = 0;
/*     */       }
/* 290 */       catch (UniRPCPacketException uniRPCPacketException) {
/*     */         
/* 292 */         UniNLSException uniNLSException = new UniNLSException(uniRPCPacketException.getErrorCode());
/* 293 */         String str = uniNLSException.getMessage() + " Source: " + uniNLSException.getCause() + " Method: UniNLSLocale::checkEntryConditions()";
/* 294 */         UniJava.uniLog(str);
/* 295 */         throw uniNLSException;
/*     */       }  
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniNLSlocale.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */