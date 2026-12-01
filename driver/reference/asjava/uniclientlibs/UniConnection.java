/*      */ package asjava.uniclientlibs;
/*      */ 
/*      */ import asjava.uniobjects.UniJava;
/*      */ import asjava.unirpc.UniRPCConnection;
/*      */ import asjava.unirpc.UniRPCConnectionException;
/*      */ import asjava.unirpc.UniRPCPacket;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.CharBuffer;
/*      */ import java.nio.charset.Charset;
/*      */ import java.util.logging.Level;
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
/*      */ 
/*      */ public abstract class UniConnection
/*      */ {
/*   54 */   public static final String clientEncoding = System.getProperty("clientencoding");
/*      */   
/*   56 */   protected static UniLogger logger = UniUtils.getLogger(UniConnection.class);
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
/*      */   public UniRPCConnection connection;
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
/*      */   protected UniRPCPacket inPacket;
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
/*      */   protected UniRPCPacket outPacket;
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
/*      */   protected String accountPath;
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
/*      */   protected String hostName;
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
/*      */   protected String password;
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
/*      */   protected String userName;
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
/*      */   protected String[] uniMarkCharacters;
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
/*      */   protected byte[] uniMarkBytes;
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
/*      */   protected String uniConnectionString;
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
/*      */   protected String uniDataSourceType;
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
/*      */   protected String proxyHost;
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
/*      */   protected String proxySecurityToken;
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
/*      */   protected String licenseToken;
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
/*      */   protected String uniSubKey;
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
/*      */   protected int hostPort;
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
/*      */   protected int proxyPort;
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
/*      */   protected int transport;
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
/*      */   protected int compressionThreshold;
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
/*      */   protected int timeout;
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
/*      */   protected int encryptionType;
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
/*      */   protected int hostType;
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
/*      */   protected boolean isNLSEnabled;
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
/*      */   protected boolean isNLSLocalesEnabled;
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
/*      */   protected boolean isActive;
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
/*      */   protected boolean isNLSUnidataSession;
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
/*      */   protected Charset charset;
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
/*      */   protected String encoding;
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
/*      */   protected String fileEncoding;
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
/*      */   public String getAccountPath() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: accountpath = {0}", new Object[] { this.accountPath });
/*      */     return this.accountPath;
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
/*      */   public int getCompressionThreshold() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: compressionThreshold = {0}", new Object[] { Integer.valueOf(this.compressionThreshold) });
/*      */     return this.compressionThreshold;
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
/*      */   public String getConnectionString() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: uniConnectionString = {0}", new Object[] { this.uniConnectionString });
/*      */     return this.uniConnectionString;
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
/*      */   public String getDataSourceType() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: uniDataSourceType = {0}", new Object[] { this.uniDataSourceType });
/*      */     return this.uniDataSourceType;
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
/*      */   public int getDefaultEncryptionType() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: encryptionType = {0}", new Object[] { Integer.valueOf(this.encryptionType) });
/*      */     return this.encryptionType;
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
/*      */   public String getDeviceSubkey() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: uniSubKey = {0}", new Object[] { this.uniSubKey });
/*      */     return this.uniSubKey;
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
/*      */   public String getHostName() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: hostName = {0}", new Object[] { this.hostName });
/*      */     return this.hostName;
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
/*      */   public int getHostPort() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: hostPort = {0}", new Object[] { Integer.valueOf(this.hostPort) });
/*      */     return this.hostPort;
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
/*      */   public int getHostType() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: hostType = {0}", new Object[] { Integer.valueOf(this.hostType) });
/*      */     return this.hostType;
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
/*      */   public int getServerVersion() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     int i = -1;
/*      */     if (this.connection != null) {
/*      */       i = this.connection.getVersionCurrent();
/*      */     }
/*      */     logger.log(Level.FINER, "Exit: serverVersion = {0}", new Object[] { Integer.valueOf(i) });
/*      */     return i;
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
/*      */   public String getMarkCharacter(int paramInt) throws UniConnectionException {
/*      */     logger.log(Level.FINER, "Enter: parameter aMarkChar = {0}", new Object[] { Integer.valueOf(paramInt) });
/*      */     if (paramInt < 0 || paramInt > 5) {
/*      */       throw new UniConnectionException("Mark Character  must be between IM-SQLNULL", 14022);
/*      */     }
/*      */     logger.log(Level.FINER, "Exit: getMarkCharacter = {0}", new Object[] { this.uniMarkCharacters[paramInt] });
/*      */     return this.uniMarkCharacters[paramInt];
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
/*      */   public String getPassword() {
/*      */     logger.finer("Enter", new Object[0]);
/*      */     logger.log(Level.FINER, "Exit: ", new Object[0]);
/*      */     return this.password;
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
/*      */   public UniConnection() {
/*  949 */     this.accountPath = null;
/*      */     
/*  951 */     this.hostName = null;
/*      */     
/*  953 */     this.password = null;
/*      */     
/*  955 */     this.userName = null;
/*      */ 
/*      */ 
/*      */     
/*  959 */     this.uniMarkBytes = UniTokens.b_marks;
/*      */     
/*  961 */     this.uniConnectionString = "defcs";
/*      */     
/*  963 */     this.uniDataSourceType = "UNIVERSE";
/*      */     
/*  965 */     this.proxyHost = null;
/*      */     
/*  967 */     this.proxySecurityToken = "";
/*      */     
/*  969 */     this.licenseToken = "";
/*      */     
/*  971 */     this.uniSubKey = "";
/*      */     
/*  973 */     this.hostPort = 31438;
/*      */     
/*  975 */     this.proxyPort = 31448;
/*      */     
/*  977 */     this.transport = 1;
/*      */     
/*  979 */     this.compressionThreshold = 0;
/*      */     
/*  981 */     this.timeout = UniJava.getSocketTimeout();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  986 */     this.encryptionType = 0;
/*      */     
/*  988 */     this.hostType = 0;
/*      */     
/*  990 */     this.isNLSEnabled = false;
/*      */     
/*  992 */     this.isNLSLocalesEnabled = false;
/*      */     
/*  994 */     this.isActive = false;
/*      */ 
/*      */ 
/*      */     
/*  998 */     this.isNLSUnidataSession = false;
/*      */     
/* 1000 */     this.charset = Charset.forName(
/* 1001 */         System.getProperty("file.encoding"));
/*      */     
/* 1003 */     this.encoding = System.getProperty("file.encoding");
/*      */     
/* 1005 */     this.fileEncoding = System.getProperty("file.encoding"); logger.finer("Enter", new Object[0]); if (clientEncoding != null) try { setEncoding(clientEncoding); } catch (UniConnectionException uniConnectionException) { logger.log(Level.WARNING, "setEncoding fails: {0}", new Object[] { clientEncoding + uniConnectionException }); }   logger.finer("Exit", new Object[0]);
/*      */   }
/*      */   public String getProxyHost() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: proxyHost = {0}", new Object[] { this.proxyHost }); return this.proxyHost; }
/*      */   public int getProxyPort() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: proxyPort = {0}", new Object[] { Integer.valueOf(this.proxyPort) }); return this.proxyPort; }
/* 1009 */   public String getProxyToken() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: proxySecurityToken = {0}", new Object[] { this.proxySecurityToken }); return this.proxySecurityToken; } public int getTimeout() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: timeout = {0}", new Object[] { Integer.valueOf(this.timeout) }); return this.timeout; } public int getTransport() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit transport = {0}", new Object[] { Integer.valueOf(this.transport) }); return this.transport; } public String getUserName() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: userName = {0}", new Object[] { this.userName }); return this.userName; } public boolean isActive() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: isActive = {0}", new Object[] { Boolean.valueOf(this.isActive) }); return this.isActive; } public boolean isCompressionEnabled() { logger.finer("Enter", new Object[0]); boolean bool = false; if (this.connection != null) bool = this.connection.isCompressionSupported();  logger.log(Level.FINER, "Exit: isCompressionEnabled = {0}", new Object[] { Boolean.valueOf(bool) }); return bool; } public boolean isEncryptionEnabled() { logger.finer("Enter", new Object[0]); boolean bool = false; if (this.connection != null) bool = this.connection.isEncryptionSupported();  logger.log(Level.FINER, "Exit: isEncryptionEnabled = {0}", new Object[] { Boolean.valueOf(bool) }); return bool; } public boolean isNLSEnabled() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: isNLSEnabled = {0}", new Object[] { Boolean.valueOf(this.isNLSEnabled) }); return this.isNLSEnabled; } public boolean isNLSLocalesEnabled() { logger.finer("Enter", new Object[0]); logger.log(Level.FINER, "Exit: isNLSLocalesEnabled = {0}", new Object[] { Boolean.valueOf(this.isNLSLocalesEnabled) }); return this.isNLSLocalesEnabled; } public void setAccountPath(Object paramObject) { logger.log(Level.FINER, "Enter: parameter aAccountPath = {0}", new Object[] { paramObject }); if (paramObject != null && !this.isActive) { this.accountPath = paramObject.toString(); } else { logger.log(Level.WARNING, "set AccountPath = {0} fail: isActive={1}", new Object[] { paramObject, Boolean.valueOf(this.isActive) }); }  logger.finer("Exit", new Object[0]); } public void setAccountPath(String paramString) { logger.log(Level.FINER, "Enter parameter aAccountPath = {0}", new Object[] { paramString }); if (paramString != null && !this.isActive) { this.accountPath = paramString; } else { logger.log(Level.WARNING, "set AccountPath = {0} fail: isActive={1}", new Object[] { paramString, Boolean.valueOf(this.isActive) }); }  logger.finer("Exit", new Object[0]); } public void setCompressionThresholdInt(int paramInt) throws UniConnectionException { logger.log(Level.FINER, "Enter parameter aCompressionThresholdVal = {0}", new Object[] { Integer.valueOf(paramInt) }); if (!isCompressionEnabled()) throw new UniConnectionException(81026);  if (paramInt < 0) throw new UniConnectionException("Compression threshold must be a positive value", 14022);  this.compressionThreshold = paramInt; logger.finer("Exit", new Object[0]); } public void setConnectionString(Object paramObject) { logger.log(Level.FINER, "Enter: parameter connString = {0}", new Object[] { paramObject }); if (paramObject != null && !this.isActive) setConnectionString(paramObject.toString());  logger.finer("Exit", new Object[0]); } public void setConnectionString(String paramString) { logger.log(Level.FINER, "Enter: parameter connString = {0}", new Object[] { paramString }); if (paramString != null && !this.isActive) this.uniConnectionString = paramString;  logger.finer("Exit", new Object[0]); } public void setDataSourceType(Object paramObject) throws UniConnectionException { logger.log(Level.FINER, "Enter: parameter dataSourceType = {0}", new Object[] { paramObject }); if (paramObject == null) return;  setDataSourceType(paramObject.toString()); logger.finer("Exit", new Object[0]); } public void setDataSourceType(String paramString) throws UniConnectionException { logger.log(Level.FINER, "Enter: parameter dataSourceType = {0}", new Object[] { paramString }); if (paramString == null) return;  if (paramString.equalsIgnoreCase("UNIVERSE")) { setConnectionString("uvcs"); this.uniDataSourceType = paramString.toUpperCase(); } else if (paramString.equalsIgnoreCase("UNIDATA")) { setConnectionString("udcs"); this.uniDataSourceType = paramString.toUpperCase(); } else { throw new UniConnectionException(paramString + " is an invalid DataSourceType.", 14022); }  logger.finer("Exit", new Object[0]); } public String getFileEncoding() { return this.fileEncoding; }
/*      */   public void setDefaultEncryptionTypeInt(int paramInt) throws UniConnectionException { UniConnectionException uniConnectionException; String str; logger.log(Level.FINER, "Enter: parameter aType = {0}", new Object[] { Integer.valueOf(paramInt) }); if (!isEncryptionEnabled()) { UniConnectionException uniConnectionException1 = new UniConnectionException(81025); String str1 = uniConnectionException1.getMessage() + " Source: " + uniConnectionException1.getCause() + " Method: UniConnection::setDefaultEncryptionTypeInt(int aType)"; UniJava.uniLog(str1); throw uniConnectionException1; }  switch (paramInt) { case 0: case 1: this.encryptionType = paramInt; break;default: uniConnectionException = new UniConnectionException("Invalid Encryption Type", 14022); str = uniConnectionException.getMessage() + " Source: " + uniConnectionException.getCause() + " Method: UniConnection::setDefaultEncryptionTypeInt(int aType)"; UniJava.uniLog(str); throw uniConnectionException; }  logger.finer("Exit", new Object[0]); }
/*      */   public void setDeviceSubkey(Object paramObject) { logger.log(Level.FINER, "Enter: parameter subKey = {0}", new Object[] { paramObject }); if (paramObject != null) this.uniSubKey = paramObject.toString();  logger.finer("Exit", new Object[0]); }
/*      */   public void setHostName(String paramString) { logger.log(Level.FINER, "Enter: parameter aHostName = {0}", new Object[] { paramString }); if (paramString != null && !this.isActive) this.hostName = paramString;  logger.finer("Exit", new Object[0]); }
/*      */   public void setHostName(Object paramObject) { logger.log(Level.FINER, "Enter: parameter aHostName = {0}", new Object[] { paramObject }); if (paramObject != null && !this.isActive)
/*      */       this.hostName = paramObject.toString();  logger.finer("Exit", new Object[0]); }
/*      */   public void setHostPort(int paramInt) { logger.log(Level.FINER, "Enter: parameter aHostPort = {0}", new Object[] { Integer.valueOf(paramInt) }); if (!this.isActive)
/*      */       this.hostPort = paramInt;  logger.finer("Exit", new Object[0]); }
/*      */   public void setPassword(Object paramObject) { logger.log(Level.FINER, "Enter:", new Object[0]); if (paramObject != null && !this.isActive)
/* 1018 */       this.password = paramObject.toString();  logger.finer("Exit", new Object[0]); } protected String getEncoding() { logger.log(Level.FINER, "getEncoding= {0}", new Object[] { this.encoding });
/* 1019 */     return this.encoding; } public void setPassword(String paramString) { logger.log(Level.FINER, "Ener: ", new Object[0]); if (paramString != null && !this.isActive) this.password = paramString;  logger.finer("Exit", new Object[0]); } public void setProxyHost(Object paramObject) { logger.log(Level.FINER, "Enter: parameter aProxyHost = {0}", new Object[] { paramObject }); if (paramObject != null) this.proxyHost = paramObject.toString();  logger.finer("Exit", new Object[0]); }
/*      */   public void setProxyHost(String paramString) { logger.log(Level.FINER, "Enter: parameter aProxyHost = {0}", new Object[] { paramString }); if (paramString != null) this.proxyHost = paramString;  logger.finer("Exit", new Object[0]); }
/*      */   public void setProxyPort(int paramInt) { logger.log(Level.FINER, "Enter: parameter aProxyPort = {0}", new Object[] { Integer.valueOf(paramInt) }); this.proxyPort = paramInt; logger.finer("Exit", new Object[0]); }
/*      */   public void setProxyToken(Object paramObject) { logger.log(Level.FINER, "Enter: parameter aProxyToken = {0}", new Object[] { paramObject }); if (paramObject != null) this.proxySecurityToken = paramObject.toString();  logger.finer("Exit", new Object[0]); }
/*      */   public void setTimeoutInt(int paramInt) throws UniConnectionException { logger.log(Level.FINER, "Enter: parameter aTimeoutVal = {0}", new Object[] { Integer.valueOf(paramInt) }); if (paramInt < 0) throw new UniConnectionException("Timeout value must be a positive value", 14022);  this.timeout = paramInt; if (this.connection != null) try { this.connection.setTimeoutSeconds(this.timeout); } catch (UniRPCConnectionException uniRPCConnectionException) { throw new UniConnectionException(uniRPCConnectionException.getErrorCode()); }   logger.finer("Exit", new Object[0]); }
/*      */   public void setTransport(int paramInt) { logger.log(Level.FINER, "Enter: parameter aTransportType = {0}", new Object[] { Integer.valueOf(paramInt) }); this.transport = 1; logger.finer("Exit", new Object[0]); }
/*      */   public void setUserName(Object paramObject) { logger.log(Level.FINER, "Enter: parameter aUserName = {0}", new Object[] { paramObject }); if (paramObject != null && !this.isActive) this.userName = paramObject.toString();  logger.finer("Exit", new Object[0]); }
/*      */   protected String encrypt(String paramString) { logger.log(Level.FINER, "Enter: parameter aString = ******", new Object[0]); UniJava.uniLog("Enter UniConnection::encrypt()"); if (paramString == null) return new String();  byte[] arrayOfByte = paramString.getBytes(); for (byte b = 0; b < arrayOfByte.length; b++) { if (getServerVersion() == 1) { arrayOfByte[b] = (byte)(arrayOfByte[b] ^ 0x3); } else { arrayOfByte[b] = (byte)(arrayOfByte[b] ^ 0x4); }  }  String str = new String(arrayOfByte); logger.log(Level.FINER, "Exit and Encrypted String = {0}", new Object[] { str }); UniJava.uniLog("Exit UniConnection::encrypt()"); return str; }
/*      */   public UniRPCPacket getInPacket() { return this.inPacket; }
/*      */   public UniRPCPacket getOutPacket() { return this.outPacket; }
/*      */   public boolean getRPCError() { if (this.connection != null) return this.connection.getRPCError();  return true; }
/*      */   public void setRPCError(boolean paramBoolean) { if (this.connection != null) this.connection.setRPCError(paramBoolean);  }
/* 1031 */   protected void setEncoding(String paramString) throws UniConnectionException { logger.log(Level.FINER, "parameter encoding= {0}", new Object[] { paramString });
/* 1032 */     if (paramString.compareToIgnoreCase(this.encoding) != 0) {
/* 1033 */       if (Charset.isSupported(paramString)) {
/* 1034 */         this.charset = Charset.forName(paramString);
/*      */       } else {
/* 1036 */         throw new UniConnectionException(82006);
/*      */       } 
/* 1038 */       this.encoding = paramString;
/*      */     } 
/* 1040 */     logger.finer("Exit", new Object[0]); }
/*      */ 
/*      */   
/*      */   public void setByteMarks(byte[] paramArrayOfbyte) {
/* 1044 */     logger.log(Level.FINER, "parameter nlsMarkBytes = {0}", new Object[] { printHexBin(paramArrayOfbyte) });
/* 1045 */     this.uniMarkBytes = paramArrayOfbyte;
/*      */ 
/*      */     
/* 1048 */     UniTokens.b_marks = this.uniMarkBytes;
/* 1049 */     logger.finer("Exit", new Object[0]);
/*      */   }
/*      */   
/*      */   protected byte[] getByteMarks() {
/* 1053 */     logger.log(Level.FINER, "getByteMarks = {0}", new Object[] { printHexBin(this.uniMarkBytes) });
/* 1054 */     return this.uniMarkBytes;
/*      */   }
/*      */   
/*      */   public byte getMarkByte(int paramInt) throws UniConnectionException {
/* 1058 */     if (paramInt < 0 || paramInt > 5) {
/* 1059 */       throw new UniConnectionException("Mark Byte must be between IM-SQLNULL", 14022);
/*      */     }
/*      */     
/* 1062 */     return this.uniMarkBytes[paramInt];
/*      */   }
/*      */ 
/*      */   
/*      */   public String decode(byte[] paramArrayOfbyte, boolean paramBoolean) {
/* 1067 */     String str = System.getProperty("file.encoding");
/* 1068 */     if (paramBoolean && str != null && 
/* 1069 */       Charset.isSupported(str)) {
/* 1070 */       Charset charset = Charset.forName(str);
/* 1071 */       CharBuffer charBuffer1 = charset.decode(ByteBuffer.wrap(paramArrayOfbyte));
/* 1072 */       return charBuffer1.toString();
/*      */     } 
/*      */     
/* 1075 */     CharBuffer charBuffer = this.charset.decode(ByteBuffer.wrap(paramArrayOfbyte));
/* 1076 */     return charBuffer.toString();
/*      */   }
/*      */   
/*      */   public String decode(byte[] paramArrayOfbyte) {
/* 1080 */     CharBuffer charBuffer = this.charset.decode(ByteBuffer.wrap(paramArrayOfbyte));
/* 1081 */     return charBuffer.toString();
/*      */   }
/*      */   
/*      */   public byte[] encode(String paramString) {
/* 1085 */     ByteBuffer byteBuffer = this.charset.encode(CharBuffer.wrap(paramString));
/* 1086 */     byte[] arrayOfByte = new byte[byteBuffer.limit()];
/* 1087 */     byteBuffer.get(arrayOfByte);
/* 1088 */     return arrayOfByte;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static String printHexBin(byte[] paramArrayOfbyte) {
/* 1094 */     String str = "";
/* 1095 */     for (byte b = 0; paramArrayOfbyte != null && b < paramArrayOfbyte.length; b++) {
/*      */       
/* 1097 */       str = str + String.format("%x ", new Object[] { Integer.valueOf(paramArrayOfbyte[b] & 0xFF) });
/*      */     } 
/*      */     
/* 1100 */     return str;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniConnection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */