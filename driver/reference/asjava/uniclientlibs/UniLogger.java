/*     */ package asjava.uniclientlibs;
/*     */ 
/*     */ import asjava.uniobjects.UniJava;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.util.logging.ConsoleHandler;
/*     */ import java.util.logging.FileHandler;
/*     */ import java.util.logging.Handler;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniLogger
/*     */ {
/*  20 */   private static String logFilePattern = "uojlog_%u.log";
/*  21 */   private static FileHandler fileHandler = null;
/*  22 */   private static UOJFormatter uojFormatter = new UOJFormatter();
/*  23 */   private static String gLogfilepath = "";
/*     */ 
/*     */   
/*  26 */   private static String logFilePathDef = ".";
/*  27 */   private static int logRotationCountDef = 10;
/*  28 */   private static int logFileSizeLimitInKBDef = 50000;
/*  29 */   private static Level logDebugLevelDef = Level.WARNING;
/*     */   
/*  31 */   Logger logger = null;
/*  32 */   String className = null;
/*     */ 
/*     */   
/*     */   public static void setLoggerLevel(Level paramLevel) {
/*  36 */     if (fileHandler != null) {
/*  37 */       fileHandler.setLevel(paramLevel);
/*     */     }
/*     */   }
/*     */   
/*     */   public UniLogger(Class paramClass) {
/*  42 */     this.logger = Logger.getLogger(paramClass.getName());
/*  43 */     this.className = paramClass.getName();
/*     */     
/*  45 */     for (Handler handler : this.logger.getHandlers()) {
/*  46 */       this.logger.removeHandler(handler);
/*     */     }
/*  48 */     Level level = UniJava.getLogDebugLevel();
/*  49 */     if (level == null) {
/*  50 */       level = logDebugLevelDef;
/*     */     }
/*  52 */     String str = UniJava.getLogFilePath();
/*  53 */     if (str == null || str.toLowerCase().equals("console")) {
/*     */       
/*  55 */       ConsoleHandler consoleHandler = new ConsoleHandler();
/*  56 */       consoleHandler.setLevel(level);
/*  57 */       consoleHandler.setFormatter(uojFormatter);
/*     */       
/*  59 */       this.logger.addHandler(consoleHandler);
/*  60 */       this.logger.setUseParentHandlers(false);
/*  61 */       this.logger.setLevel(level);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  66 */       if (str == null) {
/*  67 */         str = logFilePathDef;
/*     */       }
/*  69 */       int i = UniJava.getLogFileSizeLimitInKB();
/*  70 */       if (i <= 0) {
/*  71 */         i = logFileSizeLimitInKBDef;
/*     */       }
/*  73 */       int j = UniJava.getLogRotationCount();
/*  74 */       if (j <= 0) {
/*  75 */         j = logRotationCountDef;
/*     */       }
/*  77 */       String str1 = str + File.separator + logFilePattern;
/*     */ 
/*     */       
/*     */       try {
/*  81 */         if (fileHandler == null || !str1.equals(gLogfilepath)) {
/*     */           
/*  83 */           gLogfilepath = str1;
/*  84 */           fileHandler = new FileHandler(str1, i * 1024, j, true);
/*  85 */           fileHandler.setLevel(level);
/*  86 */           fileHandler.setFormatter(uojFormatter);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  97 */         this.logger.addHandler(fileHandler);
/*  98 */         this.logger.setUseParentHandlers(false);
/*  99 */         this.logger.setLevel(level);
/* 100 */       } catch (SecurityException securityException) {
/*     */         
/* 102 */         securityException.printStackTrace();
/* 103 */       } catch (IOException iOException) {
/*     */         
/* 105 */         iOException.printStackTrace();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finer(String paramString, Object... paramVarArgs) {
/* 142 */     log(Level.FINER, 3, paramString, paramVarArgs);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finest(String paramString, Object... paramVarArgs) {
/* 149 */     log(Level.FINEST, 3, paramString, paramVarArgs);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void info(String paramString, Object... paramVarArgs) {
/* 155 */     log(Level.INFO, 3, paramString, paramVarArgs);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void warning(String paramString, Object... paramVarArgs) {
/* 161 */     log(Level.WARNING, 3, paramString, paramVarArgs);
/*     */   }
/*     */ 
/*     */   
/*     */   public void log(Level paramLevel, String paramString, Object... paramVarArgs) {
/* 166 */     log(paramLevel, 3, paramString, paramVarArgs);
/*     */   }
/*     */ 
/*     */   
/*     */   private void log(Level paramLevel, int paramInt, String paramString, Object... paramVarArgs) {
/* 171 */     if (this.logger.isLoggable(paramLevel)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 177 */       String str = (paramVarArgs.length > 1) ? paramVarArgs[paramVarArgs.length - 1].toString() : "";
/* 178 */       this.logger.logp(paramLevel, this.className, str, paramString, paramVarArgs);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLoggable(Level paramLevel) {
/* 184 */     return this.logger.isLoggable(paramLevel);
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniLogger.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */