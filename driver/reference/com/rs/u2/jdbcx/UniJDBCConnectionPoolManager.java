/*     */ package com.rs.u2.jdbcx;
/*     */ 
/*     */ import com.rs.u2.jdbc.UniJDBCMsgFactory;
/*     */ import com.rs.u2.jdbc.UniJDBCTrace;
/*     */ import java.lang.reflect.Method;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.LinkedList;
/*     */ import java.util.NoSuchElementException;
/*     */ import javax.naming.InitialContext;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCConnectionPoolManager
/*     */ {
/*     */   private UniJDBCConnectionPoolDataSource cpds;
/*  66 */   private UniJDBCConnectionEventListener connectionListener = null;
/*     */   
/*  68 */   private UniJDBCTrace cpmTrace = null;
/*  69 */   private UniJDBCMsgFactory mMsgFactory = null;
/*  70 */   private String cpdsName = null;
/*     */   
/*  72 */   private Pool pool = new Pool(this);
/*  73 */   private PoolServiceThread poolService = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  80 */   private long serviceInterval = 100L;
/*  81 */   private long ageLimit = -1L;
/*  82 */   private long minAgeLimit = -1L;
/*  83 */   private int initialPoolSize = 0;
/*  84 */   private int maxConnections = -1;
/*  85 */   private int maxPoolSize = 50;
/*  86 */   private int minPoolSize = 0;
/*     */ 
/*     */   
/*     */   private String DSuser;
/*     */ 
/*     */   
/*     */   private String DSpassword;
/*     */   
/*     */   private boolean isDirectConnect = false;
/*     */ 
/*     */   
/*     */   public UniJDBCConnectionPoolManager(String paramString) throws SQLException {
/*  98 */     this.cpdsName = paramString;
/*  99 */     InitialContext initialContext = null;
/* 100 */     this.cpds = null;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 105 */       initialContext = new InitialContext();
/* 106 */       this.cpds = (UniJDBCConnectionPoolDataSource)initialContext.lookup(this.cpdsName);
/*     */ 
/*     */       
/* 109 */       this.cpmTrace = getCPMTrace();
/*     */       
/* 111 */       this.mMsgFactory = this.cpds.getMsgFactory();
/*     */     
/*     */     }
/* 114 */     catch (Exception exception) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 120 */       throw this.mMsgFactory.createException(951101, new Object[] { exception.toString() });
/*     */     } 
/*     */     
/* 123 */     getNcheckProperties();
/*     */ 
/*     */     
/* 126 */     this.connectionListener = new UniJDBCConnectionEventListener();
/* 127 */     this.connectionListener.setParent(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 137 */     Method method = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 145 */     this.isDirectConnect = this.cpds.checkIsDirect();
/*     */     
/* 147 */     if (this.isDirectConnect) {
/*     */       
/* 149 */       if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1) {
/* 150 */         this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: cpdds MinAge " + this.cpds
/*     */             
/* 152 */             .getUniJDBCCPMMinAgeLimit());
/*     */       }
/* 154 */       if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1) {
/* 155 */         this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: cpds age " + this.cpds
/* 156 */             .getUniJDBCCPMAgeLimit());
/*     */       }
/*     */     } 
/*     */     
/*     */     try {
/* 161 */       Class<?> clazz = Class.forName("java.lang.Runtime");
/* 162 */       Class[] arrayOfClass = new Class[1];
/* 163 */       arrayOfClass[0] = Class.forName("java.lang.Thread");
/*     */ 
/*     */       
/* 166 */       method = clazz.getMethod("addShutdownHook", arrayOfClass);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 171 */       Object[] arrayOfObject = new Object[1];
/* 172 */       arrayOfObject[0] = new PoolShutdownThread(this);
/*     */       
/* 174 */       method.invoke(Runtime.getRuntime(), arrayOfObject);
/*     */     }
/* 176 */     catch (NoSuchMethodException noSuchMethodException) {
/*     */ 
/*     */       
/* 179 */       if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1) {
/* 180 */         this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: NO shutdownThread() registered");
/*     */ 
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 186 */     catch (Exception exception) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 193 */       throw this.mMsgFactory.createException(951101, new Object[] { exception.toString() });
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 201 */     if (this.minPoolSize > 0 || this.ageLimit > 0L)
/*     */     {
/*     */       
/* 204 */       this.poolService = new PoolServiceThread(this, this.ageLimit);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCConnectionPoolManager(UniJDBCConnectionPoolDataSource paramUniJDBCConnectionPoolDataSource) throws SQLException {
/* 212 */     this.cpds = null;
/*     */ 
/*     */     
/*     */     try {
/* 216 */       this.cpds = paramUniJDBCConnectionPoolDataSource;
/*     */       
/* 218 */       this.cpmTrace = getCPMTrace();
/* 219 */       this.mMsgFactory = this.cpds.getMsgFactory();
/* 220 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 227 */       throw this.mMsgFactory.createException(951101, new Object[] { exception
/* 228 */             .toString() });
/*     */     } 
/* 230 */     getNcheckProperties();
/*     */     
/* 232 */     this.connectionListener = new UniJDBCConnectionEventListener();
/* 233 */     this.connectionListener.setParent(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     Method method = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 247 */     this.isDirectConnect = this.cpds.checkIsDirect();
/* 248 */     if (this.isDirectConnect) {
/* 249 */       if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1)
/*     */       {
/* 251 */         this.cpmTrace
/* 252 */           .writeTrace("UniJDBCConnectionPoolManager: cpdds MinAge " + this.cpds
/* 253 */             .getUniJDBCCPMMinAgeLimit()); } 
/* 254 */       if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1)
/*     */       {
/* 256 */         this.cpmTrace
/* 257 */           .writeTrace("UniJDBCConnectionPoolManager: cpds age " + this.cpds
/* 258 */             .getUniJDBCCPMAgeLimit()); } 
/*     */     } 
/*     */     try {
/* 261 */       Class<?> clazz = Class.forName("java.lang.Runtime");
/* 262 */       Class[] arrayOfClass = new Class[1];
/* 263 */       arrayOfClass[0] = Class.forName("java.lang.Thread");
/*     */       
/* 265 */       method = clazz.getMethod("addShutdownHook", arrayOfClass);
/*     */ 
/*     */       
/* 268 */       Object[] arrayOfObject = new Object[1];
/* 269 */       arrayOfObject[0] = new PoolShutdownThread(this);
/* 270 */       method.invoke(Runtime.getRuntime(), arrayOfObject);
/* 271 */     } catch (NoSuchMethodException noSuchMethodException) {
/*     */       
/* 273 */       if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1)
/*     */       {
/* 275 */         this.cpmTrace
/* 276 */           .writeTrace("UniJDBCConnectionPoolManager: NO shutdownThread() registered");
/*     */       }
/*     */     }
/* 279 */     catch (Exception exception) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 287 */       throw this.mMsgFactory.createException(951101, new Object[] { exception
/*     */             
/* 289 */             .toString() });
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 295 */     if (this.minPoolSize > 0 || this.ageLimit > 0L)
/*     */     {
/* 297 */       this.poolService = new PoolServiceThread(this, this.ageLimit);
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
/*     */   private void getNcheckProperties() throws SQLException {
/* 313 */     this.DSuser = this.cpds.getUser();
/* 314 */     this.DSpassword = this.cpds.getPassword();
/*     */     
/* 316 */     this.maxConnections = this.cpds.getUniJDBCCPMMaxConnections();
/* 317 */     this.initialPoolSize = this.cpds.getUniJDBCCPMInitPoolSize();
/* 318 */     this.maxPoolSize = this.cpds.getUniJDBCCPMMaxPoolSize();
/* 319 */     this.minPoolSize = this.cpds.getUniJDBCCPMMinPoolSize();
/* 320 */     this.minAgeLimit = this.cpds.getUniJDBCCPMMinAgeLimit();
/* 321 */     this.ageLimit = this.cpds.getUniJDBCCPMAgeLimit();
/* 322 */     this.serviceInterval = this.cpds.getUniJDBCCPMServiceInterval();
/* 323 */     boolean bool = this.cpds.getSSL();
/* 324 */     int i = this.cpds.getUniJDBCCPMPCRefreshMode();
/*     */     
/* 326 */     if (this.ageLimit > 0L)
/* 327 */       this.ageLimit *= 1000L; 
/* 328 */     if (this.minAgeLimit > 0L) {
/* 329 */       this.minAgeLimit *= 1000L;
/*     */     }
/*     */     
/* 332 */     if (this.maxConnections < -1 || this.maxPoolSize < -1 || this.minPoolSize < 0 || this.initialPoolSize < 0 || this.ageLimit < -1L || this.minAgeLimit < -1L || this.serviceInterval < 0L || (this.maxPoolSize != -1 && this.maxPoolSize < this.minPoolSize) || (this.maxConnections != -1 && this.maxConnections < this.initialPoolSize) || (this.maxConnections != -1 && this.maxConnections < this.initialPoolSize) || (bool == true && (i == 2 || i == 10)))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 348 */       throw this.mMsgFactory.createException(951102);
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
/*     */   private UniJDBCTrace getCPMTrace() {
/*     */     try {
/* 363 */       String str = this.cpds.getTraceFile();
/* 364 */       int i = this.cpds.getTraceLevel();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 370 */       UniJDBCTrace uniJDBCTrace = new UniJDBCTrace();
/* 371 */       uniJDBCTrace.setLevel(i);
/* 372 */       uniJDBCTrace.setTraceFile(str);
/*     */       
/* 374 */       return uniJDBCTrace;
/*     */     }
/* 376 */     catch (Exception exception) {
/*     */       
/* 378 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Connection getConnection() throws SQLException {
/* 387 */     if (this.DSuser == null || this.DSpassword == null)
/*     */     {
/*     */ 
/*     */       
/* 391 */       throw this.mMsgFactory.createException(951033); } 
/* 392 */     return getConnection(this.DSuser, this.DSpassword);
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
/*     */   public Connection getConnection(String paramString1, String paramString2) throws SQLException {
/*     */     UniJDBCPooledConnection uniJDBCPooledConnection;
/* 408 */     this.cpds.checkUserAndPasswd(paramString1, paramString2);
/*     */     
/*     */     while (true) {
/* 411 */       boolean bool = true;
/* 412 */       while ((uniJDBCPooledConnection = this.pool.remove()) == null) {
/*     */         try {
/* 414 */           uniJDBCPooledConnection = (UniJDBCPooledConnection)this.cpds.getPooledConnection(paramString1, paramString2, this.connectionListener);
/*     */           
/* 416 */           bool = false;
/* 417 */         } catch (SQLException sQLException) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 426 */           if (sQLException.getErrorCode() == 951100) {
/*     */             try {
/* 428 */               if (this.cpds.getRefreshConnectionCount() == 0) {
/* 429 */                 Thread.currentThread(); Thread.sleep(this.serviceInterval * 10L);
/*     */               }
/*     */               else {
/*     */                 
/* 433 */                 Thread.currentThread(); Thread.sleep(this.serviceInterval);
/*     */               } 
/* 435 */             } catch (InterruptedException interruptedException) {}
/*     */             
/* 437 */             uniJDBCPooledConnection = this.pool.remove();
/*     */           } 
/*     */           
/* 440 */           if (uniJDBCPooledConnection == null && this.cpds.getRefreshConnectionCount() == 0)
/*     */           {
/* 442 */             throw sQLException; } 
/*     */         } 
/* 444 */         if (uniJDBCPooledConnection != null) {
/*     */           break;
/*     */         }
/*     */       } 
/* 448 */       if (this.poolService != null) {
/* 449 */         notifyPoolService();
/*     */       }
/* 451 */       if (bool == true && !uniJDBCPooledConnection.IsSocketAlive()) {
/* 452 */         uniJDBCPooledConnection = null;
/*     */ 
/*     */         
/* 455 */         synchronized (this.cpds) {
/* 456 */           this.cpds.incConnectionCount(-1);
/*     */         }  continue;
/*     */       }  break;
/*     */     } 
/* 460 */     Connection connection = uniJDBCPooledConnection.getConnection();
/* 461 */     if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1)
/*     */     {
/* 463 */       this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: getConnection() exited"); } 
/* 464 */     return connection;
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
/*     */   void recycleConnection(UniJDBCPooledConnection paramUniJDBCPooledConnection, int paramInt) {
/* 482 */     if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1)
/* 483 */       this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: recycleConnection() called"); 
/* 484 */     if (paramInt > 0 || this.pool.add(paramUniJDBCPooledConnection)) {
/*     */       
/* 486 */       if (this.cpmTrace != null && this.cpmTrace.mLevel >= 1) {
/* 487 */         this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: pool full, hardclose");
/*     */       }
/*     */       try {
/* 490 */         paramUniJDBCPooledConnection.close();
/*     */       
/*     */       }
/* 493 */       catch (SQLException sQLException) {}
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 498 */     if (this.poolService != null) {
/* 499 */       notifyPoolService();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void startPoolService() throws SQLException {
/* 508 */     if (this.initialPoolSize > 0)
/*     */     {
/*     */       
/* 511 */       this.pool.fillThePool(this.initialPoolSize, 0L);
/*     */     }
/*     */     
/* 514 */     if (this.poolService != null)
/*     */     {
/* 516 */       this.poolService.start();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void notifyPoolService() {
/* 525 */     if (this.pool.roughCount() < this.minPoolSize)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 535 */       if (this.poolService.isAlive()) {
/*     */         
/* 537 */         if (!this.pool.fillingInProgress)
/*     */         {
/* 539 */           this.poolService.interrupt();
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 544 */         synchronized (this) {
/*     */           
/* 546 */           if (!this.poolService.isAlive()) {
/*     */             
/* 548 */             this.poolService = new PoolServiceThread(this, this.ageLimit);
/* 549 */             this.poolService.start();
/* 550 */             this.pool.fillingInProgress = false;
/*     */           } 
/* 552 */           this.poolService.interrupt();
/*     */         } 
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
/*     */   protected int getFreeCount() {
/* 565 */     return this.pool.roughCount();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected UniJDBCConnectionPoolDataSource getCPDS() {
/* 572 */     return this.cpds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class PoolServiceThread
/*     */     extends Thread
/*     */   {
/*     */     private UniJDBCConnectionPoolManager cpm;
/*     */ 
/*     */ 
/*     */     
/*     */     private long sleepTime;
/*     */ 
/*     */ 
/*     */     
/*     */     PoolServiceThread(UniJDBCConnectionPoolManager param1UniJDBCConnectionPoolManager1, long param1Long) {
/* 590 */       this.cpm = param1UniJDBCConnectionPoolManager1;
/* 591 */       if (param1Long > 0L) {
/* 592 */         this.sleepTime = param1Long;
/*     */       } else {
/* 594 */         this.sleepTime = Long.MAX_VALUE;
/*     */       } 
/* 596 */       setName("CPMservice");
/*     */       
/* 598 */       if (param1UniJDBCConnectionPoolManager1.isDirectConnect) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 603 */       setDaemon(true);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void run() {
/*     */       while (true) {
/*     */         try {
/* 612 */           sleep(this.sleepTime);
/*     */ 
/*     */ 
/*     */           
/* 616 */           UniJDBCConnectionPoolManager.this.pool.skimThePool(System.currentTimeMillis());
/*     */           
/* 618 */           if (this.cpm.isDirectConnect && UniJDBCConnectionPoolManager.this.pool.roughCount() == 0)
/*     */           {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 625 */             synchronized (UniJDBCConnectionPoolManager.this.cpds) {
/*     */               
/* 627 */               if (UniJDBCConnectionPoolManager.this.cpds.getConnectionCount() == 0) {
/*     */                 
/* 629 */                 if (this.cpm.cpmTrace != null && UniJDBCConnectionPoolManager.this.cpmTrace.mLevel >= 1) {
/* 630 */                   this.cpm.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: PoolServiceThread exits");
/*     */                 }
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           }
/* 640 */         } catch (InterruptedException interruptedException) {
/*     */ 
/*     */           
/*     */           try {
/* 644 */             UniJDBCConnectionPoolManager.this.pool.fillThePool(UniJDBCConnectionPoolManager.this.minPoolSize, UniJDBCConnectionPoolManager.this.serviceInterval);
/*     */           }
/* 646 */           catch (SQLException sQLException) {}
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class Pool
/*     */   {
/*     */     private UniJDBCConnectionPoolManager cpm;
/*     */ 
/*     */ 
/*     */     
/*     */     private LinkedList poolList;
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean fillingInProgress = false;
/*     */ 
/*     */     
/*     */     private boolean shutdownFlag = false;
/*     */ 
/*     */ 
/*     */     
/*     */     Pool(UniJDBCConnectionPoolManager param1UniJDBCConnectionPoolManager1) {
/* 673 */       this.cpm = param1UniJDBCConnectionPoolManager1;
/* 674 */       this.poolList = new LinkedList();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     synchronized boolean add(UniJDBCPooledConnection param1UniJDBCPooledConnection) {
/* 685 */       if ((UniJDBCConnectionPoolManager.this.maxPoolSize > -1 && this.poolList.size() >= UniJDBCConnectionPoolManager.this.maxPoolSize) || this.shutdownFlag)
/*     */       {
/*     */         
/* 688 */         return true;
/*     */       }
/*     */       
/* 691 */       param1UniJDBCPooledConnection.setTimeInPool();
/* 692 */       this.poolList.addLast(param1UniJDBCPooledConnection);
/* 693 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     synchronized UniJDBCPooledConnection remove() throws SQLException {
/*     */       UniJDBCPooledConnection uniJDBCPooledConnection;
/* 705 */       if (this.shutdownFlag)
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 711 */         throw UniJDBCConnectionPoolManager.this.mMsgFactory.createException(951101, new Object[] { "shutdown in progress" });
/*     */       }
/*     */       
/*     */       try {
/* 715 */         uniJDBCPooledConnection = this.poolList.removeLast();
/*     */       }
/* 717 */       catch (NoSuchElementException noSuchElementException) {
/*     */         
/* 719 */         uniJDBCPooledConnection = null;
/*     */       } 
/* 721 */       return uniJDBCPooledConnection;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int roughCount() {
/* 730 */       return this.poolList.size();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void fillThePool(int param1Int, long param1Long) throws SQLException {
/* 737 */       this.fillingInProgress = true;
/* 738 */       byte b = 0;
/*     */       
/* 740 */       while (roughCount() < param1Int) {
/*     */         
/*     */         try {
/* 743 */           UniJDBCPooledConnection uniJDBCPooledConnection = (UniJDBCPooledConnection)UniJDBCConnectionPoolManager.this.cpds.getPooledConnection(UniJDBCConnectionPoolManager.this
/* 744 */               .DSuser, UniJDBCConnectionPoolManager.this.DSpassword, UniJDBCConnectionPoolManager.this.connectionListener);
/*     */           
/* 746 */           if (add(uniJDBCPooledConnection)) {
/*     */ 
/*     */             
/* 749 */             if (UniJDBCConnectionPoolManager.this.cpmTrace != null && UniJDBCConnectionPoolManager.this.cpmTrace.mLevel >= 1)
/* 750 */               UniJDBCConnectionPoolManager.this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: fillThePool(), full, hardclose"); 
/* 751 */             uniJDBCPooledConnection.close();
/*     */             break;
/*     */           } 
/* 754 */           b++;
/*     */ 
/*     */           
/* 757 */           if (param1Long > 0L) {
/* 758 */             Thread.currentThread(); Thread.sleep(param1Long);
/*     */           } 
/* 760 */         } catch (InterruptedException interruptedException) {
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 765 */         catch (SQLException sQLException) {
/*     */           
/*     */           break;
/*     */         }
/* 769 */         catch (Exception exception) {
/*     */           break;
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 776 */       this.fillingInProgress = false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void skimThePool(long param1Long) {
/* 786 */       if (UniJDBCConnectionPoolManager.this.ageLimit < 0L) {
/*     */         return;
/*     */       }
/* 789 */       for (int i = Integer.MAX_VALUE; i-- > 0 && !this.shutdownFlag; ) {
/*     */         UniJDBCPooledConnection uniJDBCPooledConnection;
/*     */         
/*     */         try {
/* 793 */           synchronized (this.poolList)
/*     */           {
/* 795 */             uniJDBCPooledConnection = this.poolList.removeFirst();
/*     */           }
/*     */         
/* 798 */         } catch (NoSuchElementException noSuchElementException) {
/*     */           break;
/*     */         } 
/*     */ 
/*     */         
/* 803 */         long l = param1Long - uniJDBCPooledConnection.timeInPool;
/*     */         
/* 805 */         if ((l < UniJDBCConnectionPoolManager.this.ageLimit || ((UniJDBCConnectionPoolManager.this
/*     */           
/* 807 */           .minAgeLimit == -1L || l < UniJDBCConnectionPoolManager.this.minAgeLimit + UniJDBCConnectionPoolManager.this.ageLimit) && this.poolList
/* 808 */           .size() < UniJDBCConnectionPoolManager.this.minPoolSize)) && !this.shutdownFlag) {
/*     */ 
/*     */           
/* 811 */           synchronized (this.poolList) {
/*     */             
/* 813 */             this.poolList.addFirst(uniJDBCPooledConnection);
/*     */           } 
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 819 */         if (UniJDBCConnectionPoolManager.this.cpmTrace != null && UniJDBCConnectionPoolManager.this.cpmTrace.mLevel >= 1) {
/* 820 */           UniJDBCConnectionPoolManager.this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: skimThePool(), conn expired, hardclose");
/*     */         }
/*     */         
/*     */         try {
/* 824 */           uniJDBCPooledConnection.close();
/*     */         }
/* 826 */         catch (SQLException sQLException) {}
/*     */ 
/*     */ 
/*     */         
/* 830 */         Thread.currentThread(); Thread.yield();
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected void flushThePool() {
/* 846 */       this.shutdownFlag = true;
/*     */ 
/*     */       
/* 849 */       synchronized (this.poolList) {
/*     */         
/*     */         while (true) {
/*     */ 
/*     */           
/*     */           try {
/*     */             
/*     */             while (true) {
/*     */               
/* 858 */               UniJDBCPooledConnection uniJDBCPooledConnection = this.poolList.removeFirst();
/* 859 */               uniJDBCPooledConnection.close();
/*     */             } 
/* 861 */           } catch (NoSuchElementException noSuchElementException) {
/*     */             
/*     */             break;
/*     */           }
/* 865 */           catch (Exception exception) {}
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class PoolShutdownThread
/*     */     extends Thread
/*     */   {
/*     */     private UniJDBCConnectionPoolManager cpm;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     PoolShutdownThread(UniJDBCConnectionPoolManager param1UniJDBCConnectionPoolManager1) {
/* 885 */       this.cpm = param1UniJDBCConnectionPoolManager1;
/*     */     }
/*     */ 
/*     */     
/*     */     public void run() {
/* 890 */       if (UniJDBCConnectionPoolManager.this.cpmTrace != null && UniJDBCConnectionPoolManager.this.cpmTrace.mLevel >= 1) {
/* 891 */         UniJDBCConnectionPoolManager.this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: Pool shutdown...");
/*     */       }
/* 893 */       this.cpm.pool.flushThePool();
/*     */       
/* 895 */       if (UniJDBCConnectionPoolManager.this.cpmTrace != null && UniJDBCConnectionPoolManager.this.cpmTrace.mLevel >= 1)
/* 896 */         UniJDBCConnectionPoolManager.this.cpmTrace.writeTrace("UniJDBCConnectionPoolManager: Pool shutdown completed"); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCConnectionPoolManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */