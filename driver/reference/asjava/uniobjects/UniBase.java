/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniLogger;
/*     */ import asjava.uniclientlibs.UniUtils;
/*     */ import asjava.unirpc.UniRPCConnection;
/*     */ import asjava.unirpc.UniRPCPacket;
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
/*     */ public abstract class UniBase
/*     */ {
/*  40 */   protected UniLogger logger = UniUtils.getLogger(getClass());
/*     */   
/*     */   public static final String INIT_FUNC_NAME = "<init>";
/*     */   public UniRPCConnection uniConnection;
/*     */   public UniRPCPacket inPacket;
/*     */   public UniRPCPacket outPacket;
/*     */   public UniSession uniParentSession;
/*     */   public int uniEncryptionType;
/*     */   public int uniStatus;
/*     */   
/*     */   UniBase() {
/*  51 */     this.uniStatus = 0;
/*  52 */     this.uniEncryptionType = 0;
/*  53 */     this.uniParentSession = null;
/*  54 */     this.inPacket = null;
/*  55 */     this.outPacket = null;
/*  56 */     this.uniConnection = null;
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
/*     */   public int status() {
/*  69 */     return this.uniStatus;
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
/*     */   public int getEncryptionType() {
/*  83 */     UniJava.uniLog("Getting UniBase::EncryptionType property is " + this.uniEncryptionType);
/*  84 */     this.logger.log(Level.FINEST, "EncryptionType = {0}", new Object[] { Integer.valueOf(this.uniEncryptionType) });
/*  85 */     this.logger.finest("Exit", new Object[0]);
/*  86 */     return this.uniEncryptionType;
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
/*     */   public void setEncryptionType(int paramInt) {
/*  98 */     UniJava.uniLog("Setting UniBase::EncryptionType property is " + paramInt);
/*  99 */     this.logger.log(Level.FINEST, "EncryptionType = {0}", new Object[] { Integer.valueOf(paramInt) });
/* 100 */     this.uniEncryptionType = paramInt;
/* 101 */     this.logger.finest("Exit", new Object[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isCommandActive() {
/* 112 */     if (this.uniParentSession != null)
/*     */     {
/* 114 */       return this.uniParentSession.isCommandActive();
/*     */     }
/*     */     
/* 117 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected byte[] encode(String paramString) {
/* 122 */     return this.uniParentSession.encode(paramString);
/*     */   }
/*     */ 
/*     */   
/*     */   protected String decode(byte[] paramArrayOfbyte) {
/* 127 */     return this.uniParentSession.decode(paramArrayOfbyte);
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniBase.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */