/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniContext;
/*     */ import asjava.unirpc.UniRPCConnection;
/*     */ import asjava.unirpc.UniRPCConnectionException;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class UniPool
/*     */   extends UniBase
/*     */ {
/*     */   private String service;
/*     */   private String userid;
/*     */   private String password;
/*     */   private String server;
/*     */   private String account;
/*     */   private int sslmode;
/*     */   private int hostport;
/*     */   private int minPoolSize;
/*     */   private int maxPoolSize;
/*     */   private int timeout;
/*     */   private LinkedList<Object> availableConnections;
/*     */   private HashMap busyConnections;
/*     */   private int retryNewInTimes;
/*     */   private final int defaultRetryNewInTimes = 10;
/*     */   private int nextRetryNewInTimes;
/*     */   private UniContext context;
/*     */   
/*     */   protected UniPool(String paramString1, int paramInt1, String paramString2, String paramString3, String paramString4, String paramString5, int paramInt2, int paramInt3, int paramInt4, int paramInt5) throws UniSessionException {
/* 747 */     this.service = "";
/* 748 */     this.userid = "";
/* 749 */     this.password = "";
/* 750 */     this.server = "";
/* 751 */     this.account = "";
/* 752 */     this.sslmode = 0;
/* 753 */     this.hostport = 31438;
/* 754 */     this.minPoolSize = 0;
/* 755 */     this.maxPoolSize = 0;
/* 756 */     this.timeout = 300;
/* 757 */     this.availableConnections = null;
/* 758 */     this.busyConnections = null;
/* 759 */     this.retryNewInTimes = 0;
/* 760 */     this.defaultRetryNewInTimes = 10;
/* 761 */     this.nextRetryNewInTimes = 10;
/*     */     
/* 763 */     this.context = null;
/*     */     this.context = new UniContext(paramString1, paramString4, paramString2);
/*     */     synchronized (this) {
/*     */       this.userid = paramString2;
/*     */       this.password = paramString3;
/*     */       this.server = paramString1;
/*     */       this.account = paramString4;
/*     */       this.service = paramString5;
/*     */       this.sslmode = paramInt2;
/*     */       this.hostport = paramInt1;
/*     */       this.minPoolSize = paramInt3;
/*     */       this.maxPoolSize = paramInt4;
/*     */       this.timeout = paramInt5;
/*     */       if (this.availableConnections == null && this.busyConnections == null) {
/*     */         if (this.minPoolSize > this.maxPoolSize)
/*     */           this.minPoolSize = this.maxPoolSize; 
/*     */         this.availableConnections = new LinkedList();
/*     */         this.busyConnections = new HashMap<>();
/*     */         byte b = 0;
/*     */         try {
/*     */           for (b = 0; b < this.minPoolSize; b++)
/*     */             this.availableConnections.add(0, makeNewConnection(this.sslmode)); 
/*     */         } catch (UniSessionException uniSessionException) {
/*     */           int i = this.availableConnections.size();
/*     */           for (byte b1 = 0; b1 < i; b1++) {
/*     */             UniSession uniSession = (UniSession)this.availableConnections.get(b1);
/*     */             uniSession.disconnectServer();
/*     */             this.logger.finer("us.disconnectServer is called due to exception{0}", new Object[] { this.context, "<init>" });
/*     */             UniJava.uniLog("In UniPool()::UniPool()us.disconnectServer is called due to exception");
/*     */           } 
/*     */           if (b > 0 && b < this.minPoolSize) {
/*     */             UniJava.uniLog("In UniPool()::UniPool()may be m_MinPoolSize > license limit");
/*     */             throw new UniSessionException(82004);
/*     */           } 
/*     */           throw uniSessionException;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "<init>" });
/*     */   }
/*     */   
/*     */   protected UniSession findSession(long paramLong, int paramInt) throws UniSessionException {
/*     */     this.logger.finer("Enter: sessionTimeout = {0}, sslmode = {1}{2}", new Object[] { Long.valueOf(paramLong), Integer.valueOf(paramInt), this.context, "findSession" });
/*     */     UniJava.uniLog("Enter UniPool::findSession()");
/*     */     synchronized (this) {
/*     */       int i = this.availableConnections.size();
/*     */       int j = this.busyConnections.size();
/*     */       this.logger.finest("sizeAvailableConnections = {0}, sizeBusyConnections = {1}{2}", new Object[] { Integer.valueOf(i), Integer.valueOf(j), this.context, "findSession" });
/*     */       UniJava.uniLog("In UniPool::findSession() sizeAvailableConnections:" + i + " sizeBusyConnections:" + j);
/*     */       if (i != 0) {
/*     */         int k = i - 1;
/*     */         UniSession uniSession = (UniSession)this.availableConnections.removeLast();
/*     */         if (uniSession.connection.isServerAlive()) {
/*     */           this.busyConnections.put(uniSession.connection, uniSession.connection);
/*     */           UniJava.uniLog("In UniPool::findSession() Found Session as sizeAvailableConnections != 0 and session is alive");
/*     */           this.logger.finest("Found Session as sizeAvailableConnections != 0 and session is alive{0}", new Object[] { this.context, "findSession" });
/*     */           return uniSession;
/*     */         } 
/*     */         this.logger.finest("Could not found Session. May be  Session is NOT alive{0}", new Object[] { this.context, "findSession" });
/*     */         UniJava.uniLog("In UniPool::findSession() Could not found Session. May be  Session is NOT alive");
/*     */         closeServerConnection(uniSession);
/*     */         notifyAll();
/*     */         return findSession(paramLong, paramInt);
/*     */       } 
/*     */       this.logger.finest("availabe connections is out. Try to create a new one. totalConnections = {0}, maxPoolSize = {1}{2}", new Object[] { Integer.valueOf(totalConnections()), Integer.valueOf(this.maxPoolSize), this.context, "findSession" });
/*     */       if (totalConnections() < this.maxPoolSize)
/*     */         if (this.retryNewInTimes == 0) {
/*     */           this.logger.finest("RetryTimes is out, begin to create a new one{0}", new Object[] { this.context, "findSession" });
/*     */           while (true) {
/*     */             try {
/*     */               UniSession uniSession = makeNewConnection(paramInt);
/*     */               this.busyConnections.put(uniSession.connection, uniSession.connection);
/*     */               this.nextRetryNewInTimes = 10;
/*     */               this.retryNewInTimes = 0;
/*     */               this.logger.finer("Exit: a new connection is created.{0}", new Object[] { this.context, "findSession" });
/*     */               UniJava.uniLog("In UniPool::findSession() Created new Session as totalConnections() < maxPoolSize");
/*     */               return uniSession;
/*     */             } catch (UniSessionException uniSessionException) {
/*     */               this.logger.warning("Fail to create a new session:{0}{1}", new Object[] { uniSessionException, this.context, "findSession" });
/*     */               this.retryNewInTimes = this.nextRetryNewInTimes;
/*     */               this.nextRetryNewInTimes *= 2;
/*     */               this.logger.finest("Update retryTimes: retryNewInTimes = {0}, nextRetryNewInTimes = {1}{2}", new Object[] { Integer.valueOf(this.retryNewInTimes), Integer.valueOf(this.nextRetryNewInTimes), this.context, "findSession" });
/*     */               if (totalConnections() == 0)
/*     */                 try {
/*     */                   Thread.sleep(1000L);
/*     */                 } catch (InterruptedException interruptedException) {} 
/*     */               if (totalConnections() != 0)
/*     */                 break; 
/*     */             } 
/*     */           } 
/*     */         } else {
/*     */           this.retryNewInTimes--;
/*     */           this.logger.finest("Decrease the retry times before to create a new session. new retryNewInTimes = {0}{1}", new Object[] { Integer.valueOf(this.retryNewInTimes), this.context, "findSession" });
/*     */         }  
/*     */       long l = 0L;
/*     */       try {
/*     */         long l1 = (new Date()).getTime();
/*     */         UniJava.uniLog("In UniPool::findSession() - we are in wait");
/*     */         this.logger.finest("we are in wait{0}", new Object[] { this.context, "findSession" });
/*     */         wait(paramLong);
/*     */         long l2 = (new Date()).getTime();
/*     */         l = l2 - l1;
/*     */         UniJava.uniLog("In UniPool::findSession() sessionTimeout:" + paramLong + " lStartTime:" + l1 + " lEndTime:" + l2);
/*     */         this.logger.finest("sessionTimeout = {0}, lStartTime = {1}, lEndTime = {2}, lDiffTime = {3}{4}", new Object[] { Long.valueOf(paramLong), Long.valueOf(l1), Long.valueOf(l2), Long.valueOf(l), this.context, "findSession" });
/*     */         if (l >= paramLong)
/*     */           throw new UniSessionException(82001); 
/*     */       } catch (InterruptedException interruptedException) {
/*     */         throw new UniSessionException(82001);
/*     */       } 
/*     */       this.logger.finest("we got notify{0}", new Object[] { this.context, "findSession" });
/*     */       UniJava.uniLog("In UniPool::findSession() - we got notify");
/*     */       return findSession(paramLong - l, paramInt);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void free(UniSession paramUniSession) throws UniSessionException {
/*     */     this.logger.finer("Enter{0}", new Object[] { this.context, "free" });
/*     */     UniJava.uniLog("Enter UniPool::free()");
/*     */     synchronized (this) {
/*     */       if (this.availableConnections.contains(paramUniSession)) {
/*     */         this.logger.finest("This session is in avaiable connections, do nothing.{0}", new Object[] { this.context, "free" });
/*     */         return;
/*     */       } 
/*     */       if (!paramUniSession.isActive()) {
/*     */         this.logger.finest("It's a closed session, do nothing{0}", new Object[] { this.context, "free" });
/*     */         return;
/*     */       } 
/*     */       if (paramUniSession.isActive() && paramUniSession.getRPCError()) {
/*     */         this.logger.finest("The session has rpc error, close server connection and return.{0}", new Object[] { this.context, "free" });
/*     */         closeServerConnection(paramUniSession);
/*     */         return;
/*     */       } 
/*     */       if (paramUniSession.uniCommand != null) {
/*     */         int i = paramUniSession.uniCommand.status();
/*     */         if (i == 1 || i == 2)
/*     */           throw new UniSessionException(30114); 
/*     */       } 
/*     */       if (paramUniSession.uniTransaction != null) {
/*     */         boolean bool = false;
/*     */         try {
/*     */           bool = paramUniSession.uniTransaction.isActive();
/*     */         } catch (UniTransactionException uniTransactionException) {
/*     */           throw new UniSessionException(30114);
/*     */         } 
/*     */         if (bool)
/*     */           throw new UniSessionException(30114); 
/*     */       } 
/*     */       this.busyConnections.remove(paramUniSession.connection);
/*     */       paramUniSession.setFreedTime(new Date());
/*     */       UniSession uniSession = (UniSession)paramUniSession.clonePooled();
/*     */       paramUniSession.initDefaultValues();
/*     */       paramUniSession.connection = null;
/*     */       this.availableConnections.add(0, uniSession);
/*     */       notifyAll();
/*     */     } 
/*     */     UniJava.uniLog("Exit UniPool::free()");
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "free" });
/*     */   }
/*     */   
/*     */   protected void closeIdleConnections() throws UniSessionException {
/*     */     this.logger.finer("Enter{0}", new Object[] { this.context, "closeIdleConnections" });
/*     */     UniJava.uniLog("Enter UniPool::closeIdleConnections()");
/*     */     this.logger.finest("Begin to close idle connections for pool:\nserver = {0}\nuserid = {1}\naccount = {2}{3}\n", new Object[] { this.server, this.userid, this.account, this.context, "closeIdleConnections" });
/*     */     makesureMinAndGoodConnections(this.sslmode);
/*     */     synchronized (this) {
/*     */       int i = this.availableConnections.size();
/*     */       for (byte b = 0; b < i; b++) {
/*     */         UniSession uniSession = (UniSession)this.availableConnections.get(b);
/*     */         if (uniSession == null) {
/*     */           this.logger.finest("Session (us) is null{0}", new Object[] { this.context, "closeIdleConnections" });
/*     */           UniJava.uniLog("In UniPool::closeIdleConnections():Session (us) is null");
/*     */           return;
/*     */         } 
/*     */         UniJava.uniLog("in UniPool::closeIdleConnections()size is:" + i + "this index is:" + b);
/*     */         int j = UniJava.getIdleRemoveThreshold();
/*     */         UniJava.uniLog("in UniPool::closeIdleConnections()UniJava.getIdleRemoveThreshold() is:" + j);
/*     */         long l1 = uniSession.getFreedTime().getTime();
/*     */         UniJava.uniLog("in UniPool::closeIdleConnections()us.getFreedTime().getTime() is:" + l1);
/*     */         long l2 = l1 + j;
/*     */         long l3 = (new Date()).getTime();
/*     */         UniJava.uniLog("in UniPool::closeIdleConnections()curdtime is:" + l3);
/*     */         long l4 = l3 - l2;
/*     */         this.logger.finest("IdleRemoveThreshold = {0}\nus.FreedTime = {1}\nfreedtime = {2}currentTime= {3}\ndiffTime = {4}\navailableConnections = {5}\nminPoolSize = {6}{7}\n", new Object[] { Integer.valueOf(j), Long.valueOf(l1), Long.valueOf(l2), Long.valueOf(l3), Long.valueOf(l4), Integer.valueOf(i), Integer.valueOf(this.minPoolSize), this.context, "closeIdleConnections" });
/*     */         if (l4 >= 0L && totalConnections() > this.minPoolSize) {
/*     */           this.logger.finest("Begin to disconnect from server.{0}", new Object[] { this.context, "closeIdleConnections" });
/*     */           UniJava.uniLog("in UniPool::closeIdleConnections() diff is:" + l4);
/*     */           UniJava.uniLog("in UniPool::closeIdleConnections() availableConnections.size() is:" + i + " and minPoolSize is: " + this.minPoolSize);
/*     */           uniSession.disconnectServer();
/*     */           this.availableConnections.remove(uniSession);
/*     */           UniJava.uniLog("in UniPool::closeIdleConnections() closing session physically");
/*     */           this.logger.finest("Closing session physically, availabe connections = {0}{1}", new Object[] { Integer.valueOf(i), this.context, "closeIdleConnections" });
/*     */           b--;
/*     */         } else {
/*     */           UniJava.uniLog("in UniPool::closeIdleConnections() diff is:" + l4);
/*     */           UniJava.uniLog("in UniPool::closeIdleConnections() availableConnections.size() is:" + i);
/*     */           UniJava.uniLog("in UniPool::closeIdleConnections() minPoolSize is: " + this.minPoolSize);
/*     */           if (l4 < 0L) {
/*     */             this.logger.finest("Can not close session physically as diff < 0{0}", new Object[] { this.context, "closeIdleConnections" });
/*     */             UniJava.uniLog("in UniPool::closeIdleConnections() can not close session physically as diff < 0");
/*     */           } 
/*     */           if (totalConnections() <= this.minPoolSize) {
/*     */             this.logger.finest("Can not close session physically as totalConnections <=minPoolSize{0}", new Object[] { this.context, "closeIdleConnections" });
/*     */             UniJava.uniLog("in UniPool::closeIdleConnections() can not close session physically as availableConnections.size() <=minPoolSize");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "closeIdleConnections" });
/*     */     UniJava.uniLog("Exit UniPool::closeIdleConnections()");
/*     */   }
/*     */   
/*     */   protected void closeServerConnection(UniSession paramUniSession) throws UniSessionException {
/*     */     this.logger.finer("Enter{0}", new Object[] { this.context, "closeServerConnection" });
/*     */     synchronized (this) {
/*     */       int i = paramUniSession.getSSLMode();
/*     */       this.busyConnections.remove(paramUniSession.connection);
/*     */       try {
/*     */         paramUniSession.disconnectServer();
/*     */       } catch (Exception exception) {
/*     */         this.logger.warning("Fail to disconnect from server: {0}{1}", new Object[] { exception, this.context, "closeServerConnection" });
/*     */         UniJava.uniLog("In UniPool::closeServerConnection:" + exception.getMessage());
/*     */       } 
/*     */       adjustMinPoolSizeConnections(i);
/*     */     } 
/*     */     UniJava.uniLog("In UniPool::closeServerConnection");
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "closeServerConnection" });
/*     */   }
/*     */   
/*     */   protected void closeAllConnections() throws UniSessionException, UniRPCConnectionException {
/*     */     this.logger.finer("Enter{0}", new Object[] { this.context, "closeAllConnections" });
/*     */     UniJava.uniLog("Enter UniPool::closeAllConnections");
/*     */     synchronized (this) {
/*     */       closeConnections(this.availableConnections);
/*     */       this.availableConnections.clear();
/*     */       closeBusyConnections(this.busyConnections);
/*     */       this.busyConnections.clear();
/*     */     } 
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "closeAllConnections" });
/*     */     UniJava.uniLog("Exit UniPool::closeAllConnections");
/*     */   }
/*     */   
/*     */   protected void adjustMinPoolSizeConnections(int paramInt) throws UniSessionException {
/*     */     this.logger.finer("Enter: sslmode = {0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "adjustMinPoolSizeConnections" });
/*     */     UniJava.uniLog("Enter UniPool::adjustMinPoolSizeConnections");
/*     */     this.logger.finest("totalConnections = {0}, minPoolsize = {1}{2}", new Object[] { Integer.valueOf(totalConnections()), Integer.valueOf(this.minPoolSize), this.context, "adjustMinPoolSizeConnections" });
/*     */     synchronized (this) {
/*     */       if (totalConnections() < this.minPoolSize) {
/*     */         UniSession uniSession = null;
/*     */         uniSession = makeNewConnection(paramInt);
/*     */         this.availableConnections.add(0, uniSession);
/*     */       } 
/*     */     } 
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "adjustMinPoolSizeConnections" });
/*     */     UniJava.uniLog("Exit UniPool::adjustMinPoolSizeConnections");
/*     */   }
/*     */   
/*     */   private void closeConnections(LinkedList<UniSession> paramLinkedList) throws UniSessionException {
/*     */     this.logger.finer("Enter{0}", new Object[] { this.context, "closeConnections" });
/*     */     UniJava.uniLog("Enter UniPool::closeConnections");
/*     */     if (paramLinkedList == null) {
/*     */       this.logger.finest("Exit: pUniSessions is null{0}", new Object[] { this.context, "closeConnections" });
/*     */       UniJava.uniLog("Exit UniPool::closeConnections because pUniSessions is null");
/*     */       return;
/*     */     } 
/*     */     this.logger.finest("Seesions count={0}{1}", new Object[] { Integer.valueOf(paramLinkedList.size()), this.context, "closeConnections" });
/*     */     for (byte b = 0; b < paramLinkedList.size(); b++) {
/*     */       UniSession uniSession = paramLinkedList.get(b);
/*     */       if (uniSession.isActive() == true) {
/*     */         uniSession.disconnectServer();
/*     */         this.logger.finest("Disconnect server.{0}", new Object[] { this.context, "closeConnections" });
/*     */         UniJava.uniLog("In UniPool::closeConnections() and us.disconnectServer");
/*     */       } 
/*     */     } 
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "closeConnections" });
/*     */     UniJava.uniLog("Exit UniPool::closeConnections");
/*     */   }
/*     */   
/*     */   private void closeBusyConnections(HashMap paramHashMap) throws UniRPCConnectionException {
/*     */     this.logger.finer("Enter{0}", new Object[] { this.context, "closeBusyConnections" });
/*     */     UniJava.uniLog("Enter UniPool::closeBusyConnections");
/*     */     if (paramHashMap == null) {
/*     */       UniJava.uniLog("Exit UniPool::closeBusyConnections because pRPCConnections is null");
/*     */       this.logger.finest("Exit: RPCConnections is null{0}", new Object[] { this.context, "closeBusyConnections" });
/*     */       return;
/*     */     } 
/*     */     this.logger.finest("RPCConnections size = {0}{1}", new Object[] { Integer.valueOf(paramHashMap.size()), this.context, "closeBusyConnections" });
/*     */     Iterator<UniRPCConnection> iterator = paramHashMap.keySet().iterator();
/*     */     while (iterator.hasNext()) {
/*     */       UniRPCConnection uniRPCConnection = iterator.next();
/*     */       uniRPCConnection.close();
/*     */       this.logger.finest("Close a UniRpcConnection.{0}", new Object[] { this.context, "closeBusyConnections" });
/*     */       UniJava.uniLog("In UniPool::closeBusyConnections()");
/*     */     } 
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "closeBusyConnections" });
/*     */     UniJava.uniLog("Exit UniPool::closeBusyConnections");
/*     */   }
/*     */   
/*     */   private UniSession makeNewConnection(int paramInt) throws UniSessionException {
/*     */     this.logger.finer("Enter{0}", new Object[] { this.context, "makeNewConnection" });
/*     */     synchronized (this) {
/*     */       UniSession uniSession = null;
/*     */       if (paramInt == 0) {
/*     */         uniSession = new UniSession();
/*     */       } else {
/*     */         uniSession = new UniSession(paramInt);
/*     */       } 
/*     */       uniSession.setHostPort(this.hostport);
/*     */       uniSession.setConnectionString(this.service);
/*     */       uniSession.setHostName(this.server);
/*     */       uniSession.setUserName(this.userid);
/*     */       uniSession.setPassword(this.password);
/*     */       uniSession.setAccountPath(this.account);
/*     */       uniSession.setTimeout(this.timeout);
/*     */       uniSession.connectInternal();
/*     */       uniSession.setPooledSession(true);
/*     */       uniSession.setCreationTime(new Date());
/*     */       UniJava.uniLog("In UniPool::makeNewConnection");
/*     */       this.logger.finest("Properties for the new session:\nserver = {0}\nport = {1}\nuserid = {2}\naccount = {3}\nsslmode = {4}\nservice = {5}{6}", new Object[] { this.server, Integer.valueOf(this.hostport), this.userid, this.account, Integer.valueOf(paramInt), this.service, this.context, "makeNewConnection" });
/*     */       this.logger.finer("Exit: a new pooled session is created.{0}", new Object[] { this.context, "makeNewConnection" });
/*     */       return uniSession;
/*     */     } 
/*     */   }
/*     */   
/*     */   private int totalConnections() {
/*     */     synchronized (this) {
/*     */       int i = this.availableConnections.size() + this.busyConnections.size();
/*     */       UniJava.uniLog("In UniPool::totalConnections and total connection is " + i);
/*     */       return i;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String getAccount() {
/*     */     return this.account;
/*     */   }
/*     */   
/*     */   protected int getMaxPoolSize() {
/*     */     return this.maxPoolSize;
/*     */   }
/*     */   
/*     */   protected int getMinPoolSize() {
/*     */     return this.minPoolSize;
/*     */   }
/*     */   
/*     */   protected String getPassword() {
/*     */     return this.password;
/*     */   }
/*     */   
/*     */   protected String getServer() {
/*     */     return this.server;
/*     */   }
/*     */   
/*     */   protected String getUserid() {
/*     */     return this.userid;
/*     */   }
/*     */   
/*     */   protected void updateInfo(UniPoolStat paramUniPoolStat) {
/*     */     paramUniPoolStat.server = this.server;
/*     */     paramUniPoolStat.userID = this.userid;
/*     */     paramUniPoolStat.account = this.account;
/*     */     paramUniPoolStat.minPoolSize = this.minPoolSize;
/*     */     paramUniPoolStat.maxPoolSize = this.maxPoolSize;
/*     */     paramUniPoolStat.availConnections = (this.availableConnections != null) ? this.availableConnections.size() : 0;
/*     */     paramUniPoolStat.busyConnections = (this.busyConnections != null) ? this.busyConnections.size() : 0;
/*     */   }
/*     */   
/*     */   protected void makesureMinAndGoodConnections(int paramInt) throws UniSessionException {
/*     */     this.logger.finer("Enter: sslmode = {0}{1}", new Object[] { Integer.valueOf(paramInt), this.context, "makesureMinAndGoodConnections" });
/*     */     UniJava.uniLog("Enter UniPool::makesureMinAndGoodConnections");
/*     */     this.logger.finest("totalConnections = {0}, minPoolsize = {1}{2}", new Object[] { Integer.valueOf(totalConnections()), Integer.valueOf(this.minPoolSize), this.context, "makesureMinAndGoodConnections" });
/*     */     Vector<UniSession> vector = new Vector();
/*     */     synchronized (this) {
/*     */       for (UniSession uniSession1 : this.availableConnections) {
/*     */         UniSession uniSession2 = uniSession1;
/*     */         if (!uniSession2.connection.isServerAlive()) {
/*     */           vector.add(uniSession2);
/*     */           this.logger.finest("A session is broken: session code={0} {1}", new Object[] { Integer.valueOf(uniSession2.hashCode()), this.context });
/*     */         } 
/*     */       } 
/*     */       if (vector.size() > 0)
/*     */         this.availableConnections.removeAll(vector); 
/*     */     } 
/*     */     while (totalConnections() < this.minPoolSize) {
/*     */       synchronized (this) {
/*     */         adjustMinPoolSizeConnections(paramInt);
/*     */         notifyAll();
/*     */       } 
/*     */       try {
/*     */         Thread.sleep(1L);
/*     */       } catch (InterruptedException interruptedException) {}
/*     */     } 
/*     */     this.logger.finer("Exit{0}", new Object[] { this.context, "makesureMinAndGoodConnections" });
/*     */     UniJava.uniLog("Exit UniPool::makesureMinAndGoodConnections");
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniPool.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */