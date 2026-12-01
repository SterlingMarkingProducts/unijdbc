/*      */ package com.rs.u2.jdbcx;
/*      */ 
/*      */ import com.rs.u2.jdbc.UniJDBCMsgFactory;
/*      */ import com.rs.u2.jdbc.UniJDBCProperties;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.OutputStream;
/*      */ import java.io.PrintWriter;
/*      */ import java.io.Serializable;
/*      */ import java.sql.SQLException;
/*      */ import java.util.Locale;
/*      */ import java.util.Properties;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class UniJDBCCoreDataSource
/*      */   implements Serializable
/*      */ {
/*   36 */   private PrintWriter logWriter = null;
/*   37 */   protected Properties DSProperties = null;
/*      */   
/*   39 */   protected String value = null;
/*      */   
/*   41 */   protected transient String user = null;
/*   42 */   protected transient String password = null;
/*      */ 
/*      */ 
/*      */   
/*   46 */   private static Properties defProp = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*   57 */     defProp = (Properties)new UniJDBCProperties();
/*   58 */     defProp.setProperty("logintimeout", "0");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*   76 */     defProp.setProperty("port", "31438");
/*   77 */     defProp.setProperty("tracelevel", "0");
/*   78 */     defProp.setProperty("dbmstype", "UNIVERSE");
/*   79 */     defProp.setProperty("network", "TCP/IP");
/*   80 */     defProp.setProperty("service", "uvserver");
/*   81 */     defProp.setProperty("proxyport", "31448");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private transient boolean mLocaleChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  103 */   protected transient UniJDBCMsgFactory mMsgFactory = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniJDBCCoreDataSource() {
/*  112 */     this.DSProperties = (Properties)new UniJDBCProperties();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLoginTimeout() {
/*  134 */     String str = this.DSProperties.getProperty("logintimeout");
/*  135 */     if (str == null) {
/*      */       
/*  137 */       str = defProp.getProperty("logintimeout");
/*  138 */       return Integer.parseInt(str);
/*      */     } 
/*      */     
/*  141 */     return Integer.parseInt(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getlOGINTIMEOUT() {
/*  149 */     return getLoginTimeout();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLogintimeout() {
/*  157 */     return getLoginTimeout();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLoginTimeout(int paramInt) {
/*  167 */     this.DSProperties.setProperty("logintimeout", (new Integer(paramInt)).toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setlOGINTIMEOUT(int paramInt) {
/*  175 */     setLoginTimeout(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLogintimeout(int paramInt) {
/*  183 */     setLoginTimeout(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PrintWriter getLogWriter() {
/*  193 */     return this.logWriter;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLogWriter(PrintWriter paramPrintWriter) {
/*  204 */     this.logWriter = paramPrintWriter;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Properties getDsProperties() {
/*  223 */     return this.DSProperties;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addProp(String paramString, Object paramObject) {
/*  238 */     this.DSProperties.remove(paramString);
/*  239 */     this.DSProperties.setProperty(paramString, paramObject.toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object getProp(String paramString) {
/*  252 */     return this.DSProperties.getProperty(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeProperties(OutputStream paramOutputStream) throws IOException {
/*  265 */     this.DSProperties.store(paramOutputStream, "Properties for DS");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void readProperties(InputStream paramInputStream) throws IOException {
/*  278 */     this.DSProperties.load(paramInputStream);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeProperty(String paramString) {
/*  288 */     if (this.DSProperties.getProperty(paramString) != null) {
/*  289 */       this.DSProperties.remove(paramString);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDataSourceName() {
/*  303 */     return this.DSProperties.getProperty("dsname");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getdSNAME() {
/*  311 */     return getDataSourceName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDsname() {
/*  319 */     return getDataSourceName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDataSourceName(String paramString) {
/*  329 */     this.DSProperties.setProperty("dsname", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDsname(String paramString) {
/*  337 */     setDataSourceName(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDescription() {
/*  347 */     return this.DSProperties.getProperty("dsdesc");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getdSDESC() {
/*  355 */     return getDescription();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDsdesc() {
/*  363 */     return getDescription();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDescription(String paramString) {
/*  373 */     this.DSProperties.setProperty("dsdesc", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setdSDESC(String paramString) {
/*  381 */     setDescription(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDsdesc(String paramString) {
/*  389 */     setDescription(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getServerHost() {
/*  398 */     return this.DSProperties.getProperty("host");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String gethOST() {
/*  406 */     return getServerHost();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHost() {
/*  414 */     return getServerHost();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setServerHost(String paramString) {
/*  423 */     this.DSProperties.setProperty("host", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sethOST(String paramString) {
/*  431 */     setServerHost(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHost(String paramString) {
/*  439 */     setServerHost(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getServerPort() {
/*  448 */     String str = this.DSProperties.getProperty("port");
/*  449 */     if (str == null) {
/*  450 */       str = defProp.getProperty("port");
/*  451 */       return Integer.parseInt(str);
/*      */     } 
/*  453 */     return Integer.parseInt(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getpORT() {
/*  462 */     return getServerPort();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getPort() {
/*  470 */     return getServerPort();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setServerPort(int paramInt) {
/*  479 */     this.DSProperties.setProperty("port", (new Integer(paramInt)).toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setpORT(int paramInt) {
/*  487 */     setServerPort(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPort(int paramInt) {
/*  495 */     setServerPort(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getAccount() {
/*  504 */     return this.DSProperties.getProperty("account");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getaCCOUNT() {
/*  512 */     return getAccount();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAccount(String paramString) {
/*  521 */     this.DSProperties.setProperty("account", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setaCCOUNT(String paramString) {
/*  529 */     setAccount(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getODBCDSName() {
/*  538 */     return this.DSProperties.getProperty("odbcdsn");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setODBCDSName(String paramString) {
/*  549 */     this.DSProperties.setProperty("odbcdsn", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getODBCConfigURL() {
/*  558 */     return this.DSProperties.getProperty("configurl");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setODBCConfigURL(String paramString) {
/*  567 */     this.DSProperties.setProperty("configurl", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDBMSType() {
/*  576 */     String str = this.DSProperties.getProperty("dbmstype");
/*  577 */     if (str == null) {
/*  578 */       return defProp.getProperty("dbmstype");
/*      */     }
/*  580 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getdBMSTYPE() {
/*  588 */     return getDBMSType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDbmstype() {
/*  596 */     return getDBMSType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDBMSType(String paramString) {
/*  606 */     this.DSProperties.setProperty("dbmstype", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setdBMSTYPE(String paramString) {
/*  614 */     setDBMSType(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDbmstype(String paramString) {
/*  622 */     setDBMSType(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNetworkType() {
/*  631 */     String str = this.DSProperties.getProperty("network");
/*  632 */     if (str == null) {
/*  633 */       return defProp.getProperty("network");
/*      */     }
/*  635 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getnETWORK() {
/*  643 */     return getNetworkType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNetwork() {
/*  651 */     return getNetworkType();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNetworkType(String paramString) {
/*  659 */     this.DSProperties.setProperty("network", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setnETWORK(String paramString) {
/*  667 */     setNetworkType(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNetwork(String paramString) {
/*  675 */     setNetworkType(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getService() {
/*  684 */     String str = this.DSProperties.getProperty("service");
/*  685 */     if (str == null) {
/*  686 */       return defProp.getProperty("service");
/*      */     }
/*  688 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getsERVICE() {
/*  696 */     return getService();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setService(String paramString) {
/*  704 */     this.DSProperties.setProperty("service", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setsERVICE(String paramString) {
/*  712 */     setService(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getLanguage() {
/*  721 */     return this.DSProperties.getProperty("language");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setLanguage(String paramString) {
/*  730 */     this.mLocaleChanged = true;
/*  731 */     this.DSProperties.setProperty("language", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getCountry() {
/*  740 */     return this.DSProperties.getProperty("country");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setCountry(String paramString) {
/*  749 */     this.mLocaleChanged = true;
/*  750 */     this.DSProperties.setProperty("country", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPassword() {
/*  761 */     return this.DSProperties.getProperty("password");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getpASSWORD() {
/*  769 */     return getPassword();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPassword(String paramString) {
/*  779 */     this.password = paramString;
/*  780 */     this.DSProperties.setProperty("password", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setpASSWORD(String paramString) {
/*  788 */     setPassword(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUser() {
/*  798 */     return this.DSProperties.getProperty("user");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getuSER() {
/*  806 */     return getUser();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setUser(String paramString) {
/*  816 */     this.user = paramString;
/*  817 */     this.DSProperties.setProperty("user", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setuSER(String paramString) {
/*  825 */     setUser(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTraceLevel() {
/*  834 */     String str = this.DSProperties.getProperty("tracelevel");
/*  835 */     if (str == null) {
/*  836 */       str = defProp.getProperty("tracelevel");
/*      */     }
/*      */     
/*  839 */     return Integer.parseInt(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTraceLevel(int paramInt) {
/*  848 */     this.DSProperties.setProperty("tracelevel", (new Integer(paramInt)).toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTraceFile() {
/*  859 */     return this.DSProperties.getProperty("tracefile");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTraceFile(String paramString) {
/*  870 */     this.DSProperties.setProperty("tracefile", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getSSL() {
/*  881 */     String str = this.DSProperties.getProperty("ssl");
/*  882 */     if (str != null) {
/*      */       
/*  884 */       if (str.equals("true"))
/*      */       {
/*  886 */         return true;
/*      */       }
/*      */ 
/*      */       
/*  890 */       return false;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  895 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getsSL() {
/*  904 */     return getSSL();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getSsl() {
/*  912 */     return getSSL();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSSL(boolean paramBoolean) {
/*  922 */     if (paramBoolean == true) {
/*  923 */       this.DSProperties.setProperty("ssl", "true");
/*      */     } else {
/*      */       
/*  926 */       this.DSProperties.setProperty("ssl", "false");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setsSL(boolean paramBoolean) {
/*  936 */     setSSL(paramBoolean);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSsl(boolean paramBoolean) {
/*  944 */     setSSL(paramBoolean);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getKeystore() {
/*  954 */     return this.DSProperties.getProperty("keystore");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getkEYSTORE() {
/*  962 */     return getKeystore();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setKeystore(String paramString) {
/*  972 */     this.DSProperties.setProperty("keystore", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setkEYSTORE(String paramString) {
/*  980 */     setKeystore(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getKeystorePwd() {
/*  990 */     return this.DSProperties.getProperty("keystorePwd");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getkEYSTOREPWD() {
/*  998 */     return getKeystorePwd();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getKeystorepwd() {
/* 1006 */     return getKeystorePwd();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setKeystorePwd(String paramString) {
/* 1016 */     this.DSProperties.setProperty("keystorePwd", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setkEYSTOREPWD(String paramString) {
/* 1024 */     setKeystorePwd(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setKeystorepwd(String paramString) {
/* 1032 */     setKeystorePwd(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTruststore() {
/* 1042 */     return this.DSProperties.getProperty("truststore");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String gettRUSTSTORE() {
/* 1050 */     return getTruststore();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTruststore(String paramString) {
/* 1060 */     this.DSProperties.setProperty("truststore", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void settRUSTSTORE(String paramString) {
/* 1068 */     setTruststore(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTruststorePwd() {
/* 1078 */     return this.DSProperties.getProperty("truststorePwd");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String gettRUSTSTOREPWD() {
/* 1086 */     return getTruststorePwd();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTruststorePwd(String paramString) {
/* 1096 */     this.DSProperties.setProperty("truststorePwd", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void settRUSTSTOREPWD(String paramString) {
/* 1104 */     setTruststorePwd(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCipherSuites() {
/* 1113 */     return this.DSProperties.getProperty("cipherSuites");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getcIPHERSUITES() {
/* 1121 */     return getCipherSuites();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCiphersuites() {
/* 1129 */     return getCipherSuites();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCipherSuites(String paramString) {
/* 1139 */     this.DSProperties.setProperty("cipherSuites", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setcIPHERSUITES(String paramString) {
/* 1147 */     setCipherSuites(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCiphersuites(String paramString) {
/* 1155 */     setCipherSuites(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getProxyHost() {
/* 1165 */     return this.DSProperties.getProperty("proxyhost");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getpROXYHOST() {
/* 1173 */     return getProxyHost();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getProxyhost() {
/* 1181 */     return getProxyHost();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProxyHost(String paramString) {
/* 1191 */     this.DSProperties.setProperty("proxyhost", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setpROXYHOST(String paramString) {
/* 1199 */     setProxyHost(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProxyhost(String paramString) {
/* 1207 */     setProxyHost(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getProxyPort() {
/* 1217 */     String str = this.DSProperties.getProperty("proxyport");
/* 1218 */     if (str == null) {
/* 1219 */       str = defProp.getProperty("proxyport");
/*      */     }
/*      */     
/* 1222 */     return Integer.parseInt(str);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getpROXYPORT() {
/* 1230 */     return getProxyPort();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getProxyport() {
/* 1238 */     return getProxyPort();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProxyPort(int paramInt) {
/* 1248 */     this.DSProperties.setProperty("proxyport", (new Integer(paramInt)).toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setpROXYPORT(int paramInt) {
/* 1256 */     setProxyPort(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProxyport(int paramInt) {
/* 1264 */     setProxyPort(paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getProxyToken() {
/* 1274 */     return this.DSProperties.getProperty("proxytoken");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getpROXYTOKEN() {
/* 1282 */     return getProxyToken();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getProxytoken() {
/* 1290 */     return getProxyToken();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProxyToken(String paramString) {
/* 1300 */     this.DSProperties.setProperty("proxytoken", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setpROXYTOKEN(String paramString) {
/* 1308 */     setProxyToken(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProxytoken(String paramString) {
/* 1316 */     setProxyToken(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setUd72_columnlabel(String paramString) {
/* 1330 */     this.DSProperties.setProperty("ud72_columnlabel", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUd72_columnlabel() {
/* 1344 */     return this.DSProperties.getProperty("ud72_columnlabel");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setWalletId(String paramString) {
/* 1357 */     this.DSProperties.setProperty("walletid", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getWalletId() {
/* 1370 */     return this.DSProperties.getProperty("walletid");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setWalletPassword(String paramString) {
/* 1383 */     this.DSProperties.setProperty("walletpass", paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getWalletPassword() {
/* 1396 */     return this.DSProperties.getProperty("walletpass");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void checkUserAndPasswd(String paramString1, String paramString2) throws SQLException {
/* 1405 */     if (paramString1 == null || paramString2 == null)
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1411 */       throw this.mMsgFactory.createException(951033);
/*      */     }
/*      */     
/* 1414 */     if ((this.user != null && this.password == null) || (this.user == null && this.password != null))
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1420 */       throw this.mMsgFactory.createException(951033);
/*      */     }
/* 1422 */     if (paramString1 != null && paramString2 != null)
/*      */     {
/*      */       
/* 1425 */       if (this.user != null && this.password != null)
/*      */       {
/* 1427 */         if (this.user.compareTo(paramString1) != 0 || this.password
/* 1428 */           .compareTo(paramString2) != 0)
/*      */         {
/*      */ 
/*      */           
/* 1432 */           throw this.mMsgFactory.createException(951103);
/*      */         }
/*      */       }
/*      */     }
/* 1436 */     if (this.user == null && this.password == null) {
/*      */       
/* 1438 */       setUser(paramString1);
/* 1439 */       setPassword(paramString2);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void initLocals() {
/* 1453 */     this.user = getUser();
/* 1454 */     this.password = getPassword();
/*      */     
/* 1456 */     getMsgFactory();
/*      */   }
/*      */ 
/*      */   
/*      */   protected UniJDBCMsgFactory getMsgFactory() {
/* 1461 */     if (!this.mLocaleChanged) {
/* 1462 */       return this.mMsgFactory;
/*      */     }
/*      */     
/* 1465 */     String str1 = getLanguage();
/* 1466 */     String str2 = getCountry();
/*      */     
/* 1468 */     if (str1 == null || str2 == null) {
/* 1469 */       this.mMsgFactory = new UniJDBCMsgFactory();
/*      */     } else {
/* 1471 */       this.mMsgFactory = new UniJDBCMsgFactory(new Locale(str1, str2));
/*      */     } 
/* 1473 */     this.mLocaleChanged = false;
/*      */     
/* 1475 */     return this.mMsgFactory;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCCoreDataSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */