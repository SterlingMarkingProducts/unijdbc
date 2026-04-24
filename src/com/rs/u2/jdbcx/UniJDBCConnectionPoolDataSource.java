/*     */ package com.rs.u2.jdbcx;
/*     */ 
/*     */ import com.rs.u2.jdbc.UniJDBCProperties;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.SQLFeatureNotSupportedException;
/*     */ import java.util.Properties;
/*     */ import java.util.logging.Logger;
/*     */ import javax.naming.NamingException;
/*     */ import javax.naming.Reference;
/*     */ import javax.naming.Referenceable;
/*     */ import javax.naming.StringRefAddr;
/*     */ import javax.sql.ConnectionPoolDataSource;
/*     */ import javax.sql.PooledConnection;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCConnectionPoolDataSource
/*     */   extends UniJDBCCoreDataSource
/*     */   implements ConnectionPoolDataSource, Referenceable
/*     */ {
/*     */   public static final int REFRESH_MODE_REUSE = 1;
/*     */   public static final int REFRESH_MODE_RECONNECT = 3;
/*     */   public static final int REFRESH_MODE_THREAD_RECONNECT = 11;
/*     */   private static final int REFRESH_MODE_DEFAULT = 11;
/*  73 */   private static Properties defProp = null;
/*     */ 
/*     */   
/*     */   private int connectionsFromServer;
/*     */   
/*     */   private int connectionsBeingRefreshed;
/*     */   
/*  80 */   private Constructor directReUsableCons = null;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isDirect = false;
/*     */ 
/*     */   
/*     */   private boolean isDirectChecked = false;
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  92 */     defProp = (Properties)new UniJDBCProperties();
/*  93 */     defProp.setProperty("U2_CPM_MAX_CONNECTIONS", "-1");
/*  94 */     defProp.setProperty("U2_CPM_INIT_POOLSIZE", "0");
/*  95 */     defProp.setProperty("U2_CPM_MAX_POOLSIZE", "50");
/*  96 */     defProp.setProperty("U2_CPM_MIN_POOLSIZE", "0");
/*  97 */     defProp.setProperty("U2_CPM_MIN_AGELIMIT", "-1");
/*  98 */     defProp.setProperty("U2_CPM_AGELIMIT", "-1");
/*  99 */     defProp.setProperty("U2_CPM_SERVICE_INTERVAL", "50");
/* 100 */     defProp.setProperty("U2_CPM_PC_REFRESH_MODE", (new Integer(11)).toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCConnectionPoolDataSource() {
/* 107 */     this.connectionsFromServer = 0;
/* 108 */     this.connectionsBeingRefreshed = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setReUsableCons(Constructor paramConstructor) {
/* 116 */     this.directReUsableCons = paramConstructor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Constructor getReUsableCons() {
/* 125 */     return this.directReUsableCons;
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
/*     */   public PooledConnection getPooledConnection() throws SQLException {
/* 138 */     if (this.user == null || this.password == null)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 143 */       throw this.mMsgFactory.createException(951033);
/*     */     }
/* 145 */     return new UniJDBCPooledConnection(this);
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
/*     */   public PooledConnection getPooledConnection(String paramString1, String paramString2) throws SQLException {
/* 160 */     checkUserAndPasswd(paramString1, paramString2);
/* 161 */     return new UniJDBCPooledConnection(this);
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
/*     */   public PooledConnection getPooledConnection(String paramString1, String paramString2, UniJDBCConnectionEventListener paramUniJDBCConnectionEventListener) throws SQLException {
/* 184 */     checkUserAndPasswd(paramString1, paramString2);
/*     */ 
/*     */     
/* 187 */     UniJDBCPooledConnection uniJDBCPooledConnection = new UniJDBCPooledConnection(this);
/*     */     
/* 189 */     uniJDBCPooledConnection.addConnectionEventListener(paramUniJDBCConnectionEventListener);
/* 190 */     return uniJDBCPooledConnection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void checkMaxConnections() throws SQLException {
/* 200 */     int i = getUniJDBCCPMMaxConnections();
/*     */     
/* 202 */     if (i != -1 && this.connectionsFromServer >= i)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 207 */       throw this.mMsgFactory.createException(951100);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void incConnectionCount(int paramInt) {
/* 218 */     this.connectionsFromServer += paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getConnectionCount() {
/* 229 */     return this.connectionsFromServer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected synchronized void incRefreshConnectionCount(int paramInt) {
/* 240 */     this.connectionsBeingRefreshed += paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected synchronized int getRefreshConnectionCount() {
/* 248 */     return this.connectionsBeingRefreshed;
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
/*     */   public Reference getReference() throws NamingException {
/* 260 */     ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/*     */ 
/*     */     
/*     */     try {
/* 264 */       writeProperties(byteArrayOutputStream);
/* 265 */       return new Reference(UniJDBCConnectionPoolDataSource.class.getName(), new StringRefAddr("CPDSProperties", byteArrayOutputStream
/*     */             
/* 267 */             .toString()), UniJDBCConnectionPoolDataSourceFactory.class
/* 268 */           .getName(), null);
/*     */     
/*     */     }
/* 271 */     catch (Exception exception) {
/*     */       
/* 273 */       return null;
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
/*     */   public void setMaxStatements(int paramInt) throws SQLException {
/* 288 */     throw this.mMsgFactory.createException(951014, new Object[] { "setMaxStatements(int)" });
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
/*     */   public int getMaxStatements() throws SQLException {
/* 300 */     throw this.mMsgFactory.createException(951014, new Object[] { "getMaxStatements(int)" });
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
/*     */   public void setUniJDBCCPMMaxConnections(int paramInt) {
/* 315 */     this.DSProperties.setProperty("U2_CPM_MAX_CONNECTIONS", (new Integer(paramInt))
/* 316 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_MAX_CONNECTIONS(int paramInt) {
/* 324 */     setUniJDBCCPMMaxConnections(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_max_connections(int paramInt) {
/* 332 */     setUniJDBCCPMMaxConnections(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniJDBCCPMMaxConnections() {
/* 341 */     this.value = this.DSProperties.getProperty("U2_CPM_MAX_CONNECTIONS");
/* 342 */     if (this.value == null)
/* 343 */       this.value = defProp.getProperty("U2_CPM_MAX_CONNECTIONS"); 
/* 344 */     return Integer.parseInt(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_CPM_MAX_CONNECTIONS() {
/* 352 */     return getUniJDBCCPMMaxConnections();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_cpm_max_connections() {
/* 360 */     return getUniJDBCCPMMaxConnections();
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
/*     */   public void setUniJDBCCPMInitPoolSize(int paramInt) {
/* 372 */     this.DSProperties.setProperty("U2_CPM_INIT_POOLSIZE", (new Integer(paramInt))
/* 373 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_INIT_POOLSIZE(int paramInt) {
/* 381 */     setUniJDBCCPMInitPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_init_poolsize(int paramInt) {
/* 389 */     setUniJDBCCPMInitPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitialPoolSize(int paramInt) {
/* 398 */     setUniJDBCCPMInitPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniJDBCCPMInitPoolSize() {
/* 408 */     this.value = this.DSProperties.getProperty("U2_CPM_INIT_POOLSIZE");
/* 409 */     if (this.value == null)
/* 410 */       this.value = defProp.getProperty("U2_CPM_INIT_POOLSIZE"); 
/* 411 */     return Integer.parseInt(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_CPM_INIT_POOLSIZE() {
/* 419 */     return getUniJDBCCPMInitPoolSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_cpm_init_poolsize() {
/* 427 */     return getUniJDBCCPMInitPoolSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInitialPoolSize() {
/* 436 */     return getUniJDBCCPMInitPoolSize();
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
/*     */   public void setUniJDBCCPMMaxPoolSize(int paramInt) {
/* 449 */     this.DSProperties.setProperty("U2_CPM_MAX_POOLSIZE", (new Integer(paramInt))
/* 450 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_MAX_POOLSIZE(int paramInt) {
/* 458 */     setUniJDBCCPMMaxPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_max_poolsize(int paramInt) {
/* 466 */     setUniJDBCCPMMaxPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxPoolSize(int paramInt) {
/* 475 */     if (paramInt == 0) {
/* 476 */       setUniJDBCCPMMaxPoolSize(-1);
/*     */     } else {
/* 478 */       setUniJDBCCPMMaxPoolSize(paramInt);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniJDBCCPMMaxPoolSize() {
/* 488 */     this.value = this.DSProperties.getProperty("U2_CPM_MAX_POOLSIZE");
/* 489 */     if (this.value == null)
/* 490 */       this.value = defProp.getProperty("U2_CPM_MAX_POOLSIZE"); 
/* 491 */     return Integer.parseInt(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_CPM_MAX_POOLSIZE() {
/* 499 */     return getUniJDBCCPMMaxPoolSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_cpm_max_poolsize() {
/* 507 */     return getUniJDBCCPMMaxPoolSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxPoolSize() {
/* 515 */     int i = getUniJDBCCPMMaxPoolSize();
/* 516 */     if (i == -1) {
/* 517 */       return 0;
/*     */     }
/* 519 */     return i;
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
/*     */   public void setUniJDBCCPMMinPoolSize(int paramInt) {
/* 534 */     this.DSProperties.setProperty("U2_CPM_MIN_POOLSIZE", (new Integer(paramInt))
/* 535 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_MIN_POOLSIZE(int paramInt) {
/* 543 */     setUniJDBCCPMMinPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_min_poolsize(int paramInt) {
/* 551 */     setUniJDBCCPMMinPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMinPoolSize(int paramInt) {
/* 561 */     setUniJDBCCPMMinPoolSize(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniJDBCCPMMinPoolSize() {
/* 571 */     this.value = this.DSProperties.getProperty("U2_CPM_MIN_POOLSIZE");
/* 572 */     if (this.value == null)
/* 573 */       this.value = defProp.getProperty("U2_CPM_MIN_POOLSIZE"); 
/* 574 */     return Integer.parseInt(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_CPM_MIN_POOLSIZE() {
/* 582 */     return getUniJDBCCPMMinPoolSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_cpm_min_poolsize() {
/* 590 */     return getUniJDBCCPMMinPoolSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMinPoolSize() {
/* 599 */     return getUniJDBCCPMMinPoolSize();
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
/*     */   public void setUniJDBCCPMMinAgeLimit(long paramLong) {
/* 611 */     this.DSProperties.setProperty("U2_CPM_MIN_AGELIMIT", (new Long(paramLong))
/* 612 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_MIN_AGELIMIT(long paramLong) {
/* 620 */     setUniJDBCCPMMinAgeLimit(paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_min_agelimit(long paramLong) {
/* 628 */     setUniJDBCCPMMinAgeLimit(paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getUniJDBCCPMMinAgeLimit() {
/* 638 */     this.value = this.DSProperties.getProperty("U2_CPM_MIN_AGELIMIT");
/* 639 */     if (this.value == null)
/* 640 */       this.value = defProp.getProperty("U2_CPM_MIN_AGELIMIT"); 
/* 641 */     return Long.parseLong(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getU2_CPM_MIN_AGELIMIT() {
/* 649 */     return getUniJDBCCPMMinAgeLimit();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getU2_cpm_min_agelimit() {
/* 657 */     return getUniJDBCCPMMinAgeLimit();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniJDBCCPMAgeLimit(long paramLong) {
/* 667 */     this.DSProperties.setProperty("U2_CPM_AGELIMIT", (new Long(paramLong))
/* 668 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_AGELIMIT(long paramLong) {
/* 676 */     setUniJDBCCPMAgeLimit(paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_agelimit(long paramLong) {
/* 684 */     setUniJDBCCPMAgeLimit(paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxIdleTime(int paramInt) {
/* 693 */     if (paramInt == 0) {
/* 694 */       setUniJDBCCPMAgeLimit(-1L);
/*     */     } else {
/* 696 */       setUniJDBCCPMAgeLimit(paramInt);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getUniJDBCCPMAgeLimit() {
/* 706 */     this.value = this.DSProperties.getProperty("U2_CPM_AGELIMIT");
/* 707 */     if (this.value == null)
/* 708 */       this.value = defProp.getProperty("U2_CPM_AGELIMIT"); 
/* 709 */     return Long.parseLong(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getU2_CPM_AGELIMIT() {
/* 717 */     return getUniJDBCCPMAgeLimit();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getU2_cpm_agelimit() {
/* 725 */     return getUniJDBCCPMAgeLimit();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxIdleTime() {
/* 734 */     int i = (int)getUniJDBCCPMAgeLimit();
/* 735 */     if (i == -1) {
/* 736 */       return 0;
/*     */     }
/* 738 */     return i;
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
/*     */   public void setUniJDBCCPMPCRefreshMode(int paramInt) {
/* 754 */     this.DSProperties.setProperty("U2_CPM_PC_REFRESH_MODE", (new Integer(paramInt))
/* 755 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_PC_REFRESH_MODE(int paramInt) {
/* 763 */     setUniJDBCCPMPCRefreshMode(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_pc_refresh_mode(int paramInt) {
/* 771 */     setUniJDBCCPMPCRefreshMode(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniJDBCCPMPCRefreshMode() {
/* 781 */     this.value = this.DSProperties.getProperty("U2_CPM_PC_REFRESH_MODE");
/* 782 */     if (this.value == null)
/* 783 */       this.value = defProp.getProperty("U2_CPM_PC_REFRESH_MODE"); 
/* 784 */     return Integer.parseInt(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_CPM_PC_REFRESH_MODE() {
/* 792 */     return getUniJDBCCPMPCRefreshMode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getU2_cpm_pc_refresh_mode() {
/* 800 */     return getUniJDBCCPMPCRefreshMode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPropertyCycle(int paramInt) throws SQLException {
/* 808 */     throw this.mMsgFactory.createException(951014, new Object[] { "setPropertyCycle(int)" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPropertyCycle() throws SQLException {
/* 816 */     throw this.mMsgFactory.createException(951014, new Object[] { "getMaxStatements()" });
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
/*     */   public void setUniJDBCCPMServiceInterval(long paramLong) {
/* 829 */     this.DSProperties.setProperty("U2_CPM_SERVICE_INTERVAL", (new Long(paramLong))
/* 830 */         .toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_CPM_SERVICE_INTERVAL(long paramLong) {
/* 838 */     setUniJDBCCPMServiceInterval(paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setU2_cpm_service_interval(long paramLong) {
/* 846 */     setUniJDBCCPMServiceInterval(paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getUniJDBCCPMServiceInterval() {
/* 855 */     this.value = this.DSProperties.getProperty("U2_CPM_SERVICE_INTERVAL");
/* 856 */     if (this.value == null)
/* 857 */       this.value = defProp.getProperty("U2_CPM_SERVICE_INTERVAL"); 
/* 858 */     return Long.parseLong(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getU2_CPM_SERVICE_INTERVAL() {
/* 866 */     return getUniJDBCCPMServiceInterval();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getU2_cpm_service_interval() {
/* 874 */     return getUniJDBCCPMServiceInterval();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean checkIsDirect() {
/* 882 */     if (this.isDirectChecked) {
/* 883 */       return this.isDirect;
/*     */     }
/* 885 */     String str = this.DSProperties.getProperty("PROTOCOLCLASS");
/*     */ 
/*     */     
/* 888 */     if (str != null && str
/* 889 */       .equalsIgnoreCase("com.informix.jdbc.UniJDBCDirectProtocol"))
/*     */     {
/* 891 */       this.isDirect = true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 898 */     this.isDirectChecked = true;
/* 899 */     return this.isDirect;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Logger getParentLogger() throws SQLFeatureNotSupportedException {
/* 905 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCConnectionPoolDataSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */