/*     */ package asjava.unirpc;
/*     */ 
/*     */ import asjava.uniclientlibs.UniLogger;
/*     */ import asjava.uniclientlibs.UniUtils;
/*     */ import java.io.PrintStream;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.Writer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniRPC
/*     */ {
/*  42 */   public static final String clientEncoding = System.getProperty("clientencoding");
/*     */   
/*  44 */   protected UniLogger logger = UniUtils.getLogger(UniRPC.class);
/*     */   protected static final int UNIRPC_VERSION = 2;
/*     */   protected static final int UNIRPC_VERSION_LOWEST = 1;
/*     */   protected int currentVersion;
/*     */   protected int currentVersionProxy;
/*     */   protected int debugLevel;
/*     */   protected PrintWriter debugWriter;
/*     */   
/*     */   public UniRPC() {
/*  53 */     this.debugLevel = 0;
/*  54 */     this.debugWriter = null;
/*  55 */     this.currentVersion = 1;
/*  56 */     this.currentVersionProxy = 1;
/*  57 */     if (System.out != null) {
/*     */       
/*  59 */       this.debugWriter = new PrintWriter(System.out, true);
/*     */     }
/*     */     else {
/*     */       
/*  63 */       this.debugWriter = null;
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
/*     */   public int getDebugLevel() {
/*  76 */     return this.debugLevel;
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
/*     */   public PrintWriter getDebugWriter() {
/*  90 */     return this.debugWriter;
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
/*     */   public int getVersion() {
/* 102 */     this.logger.finer("Enter", new Object[] { "getVersion" });
/* 103 */     this.logger.finer("Exit: version = {0}", new Object[] { Integer.valueOf(2), "getVersion" });
/* 104 */     return 2;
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
/*     */   public int getVersionCurrent() {
/* 116 */     this.logger.finer("Enter", new Object[] { "getVersionCurrent" });
/* 117 */     this.logger.finer("Exit: current version = {0}", new Object[] { Integer.valueOf(this.currentVersion), "getVersionCurrent" });
/* 118 */     return this.currentVersion;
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
/*     */   public int getVersionCurrentProxy() {
/* 130 */     this.logger.finer("Enter", new Object[] { "getVersionCurrentProxy" });
/* 131 */     this.logger.finer("Exit: current proxy RPC version = {0}", new Object[] { Integer.valueOf(this.currentVersionProxy), "getVersionCurrentProxy" });
/* 132 */     return this.currentVersionProxy;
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
/*     */   public int getVersionLowest() {
/* 144 */     this.logger.finer("Enter", new Object[] { "getVersionLowest" });
/* 145 */     this.logger.finer("Exit: lowest UNIRPC version = {0}", new Object[] { Integer.valueOf(1), "getVersionLowest" });
/* 146 */     return 1;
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
/*     */   public boolean isCompressionSupported() {
/* 159 */     this.logger.finer("Enter", new Object[] { "isCompressionSupported" });
/* 160 */     this.logger.finer("Exit: compression is not supported.", new Object[] { "isCompressionSupported" });
/*     */     
/* 162 */     return false;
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
/*     */   public boolean isEncryptionSupported() {
/* 175 */     this.logger.finer("Enter", new Object[] { "isEncryptionSupported" });
/* 176 */     if (this.currentVersion > 1) {
/*     */       
/* 178 */       this.logger.finer("Exit: encryption is supported.", new Object[] { "isEncryptionSupported" });
/* 179 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 183 */     this.logger.finer("Exit: encryption is not supported.", new Object[] { "isEncryptionSupported" });
/* 184 */     return false;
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
/*     */   public void setDebugLevel(int paramInt) {
/* 197 */     this.debugLevel = paramInt;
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
/*     */   public void setDebugWriter(PrintStream paramPrintStream) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDebugWriter(Writer paramWriter) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVersionCurrent(int paramInt) {
/* 234 */     this.logger.finer("Enter: aVersion = {0}", new Object[] { Integer.valueOf(paramInt), "setVersionCurrent" });
/* 235 */     this.currentVersion = paramInt;
/* 236 */     this.logger.finer("Exit", new Object[] { "setVersionCurrent" });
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
/*     */   public void setVersionCurrentProxy(int paramInt) {
/* 248 */     this.logger.finer("Enter: aVersion = {0}", new Object[] { Integer.valueOf(paramInt), "setVersionCurrentProxy" });
/* 249 */     this.currentVersionProxy = paramInt;
/* 250 */     this.logger.finer("Exit", new Object[] { "setVersionCurrentProxy" });
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\unirpc\UniRPC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */