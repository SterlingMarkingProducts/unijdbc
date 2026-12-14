/*      */ package com.rs.u2.jdbc;
/*      */ 
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.sql.Array;
/*      */ import java.sql.Blob;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Clob;
/*      */ import java.sql.DatabaseMetaData;
/*      */ import java.sql.NClob;
/*      */ import java.sql.PreparedStatement;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.SQLClientInfoException;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.SQLWarning;
/*      */ import java.sql.SQLXML;
/*      */ import java.sql.Savepoint;
/*      */ import java.sql.Statement;
/*      */ import java.sql.Struct;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Properties;
/*      */ import java.util.Vector;
/*      */ import java.util.concurrent.Executor;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UniJDBCConnectionImpl
/*      */   implements UniJDBCConnection
/*      */ {
/*      */   private UniJDBCProtocol mProtocol;
/*      */   private String mURL;
/*      */   private UniJDBCProperties mProps;
/*      */   private Vector mStmtList;
/*      */   private boolean mIsOpen = false;
/*      */   private boolean mReadOnly = false;
/*      */   private boolean mUseUd72ColumnLabel = false;
/*   65 */   private SQLWarning mConnWarnings = null;
/*      */   
/*      */   private UniJDBCMsgFactory mMsgFactory;
/*      */   
/*      */   private boolean mIsUniverse = true;
/*      */   
/*   71 */   private UniJDBCObjectBuilder mObjectBuilder = null;
/*      */ 
/*      */   
/*      */   private boolean mSessionMutexLocked = false;
/*      */ 
/*      */   
/*   77 */   private Thread mLockThread = null;
/*      */ 
/*      */   
/*      */   private UniJDBCTrace mTrace;
/*      */ 
/*      */   
/*   83 */   private final String U2NullValue = new String(new char[] { '€' });
/*   84 */   private String mNullDisplay = null;
/*   85 */   private byte[] mDatabaseNullValue = new byte[] { Byte.MIN_VALUE };
/*   86 */   private String mClientEncoding = null;
/*      */   
/*      */   private int _serverProductVersion;
/*      */   
/*      */   private int _clientMiddlewareVersion;
/*      */   
/*      */   private int _serverMiddlewareVersion;
/*      */   private Map _typeMap;
/*   94 */   private final int adeMsgBase = 101200;
/*      */   
/*   96 */   private final int adeErrUnknownError = 41;
/*      */   
/*   98 */   private String[] ADEErrText = new String[] { "Operation was successful.", "Key was not found in key store.", "Password is invalid.", "Key store was not found or could not be opened.", "You must first be granted access to this key. Please contact your UniData administrator.", "Insufficient memory.", "Digest was not successfully generated.", "Encryption/decryption was not successful.", "You must provide password to access the key.", "Failed to get current user name.", "Key is not activated.", "Key already exists.", "Writing to key store was not successful.", "Key is still being used.", "File was not referenced by key.", "Files/fields value was corrupted.", "Group is not supported on Windows.", "Cipher is not supported.", "Unable to delete key from key store.", "Data was not previously encrypted by U2.", "Key length is too large.", "Keystore is corrupted.", "Key is already activated.", "Key is already deactivated.", "User/group is not among key's grantees.", "User/group is not valid on system.", "Keystore is not allowed to be used on this machine.", "Only key creator is allowed to perform this operation.", "Only key creator or UniVerse administrator is allowed to perform this operation.", "Not an encryption key.", "Not an encryption wallet.", "Failed to lock encryption key.", "Master key has not been set up. See uvregen utility documentation.", "Failed to initialize encryption engine.", "Invalid password policy file.", "Invalid password policy value.", "Password does not conform to password policy.", "Password has expired.", "Failed to cascade password change to wallets.\nPlease manully update wallets containing the key (remove and add back).", "Password is not compliant to policy.", "Unable to activate/deactivate/delete key on TM.", "Unknown error." };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniJDBCConnectionImpl(String paramString, Properties paramProperties) throws SQLException {
/*  152 */     this(paramString, paramProperties, false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public UniJDBCConnectionImpl(String paramString, Properties paramProperties, boolean paramBoolean) throws SQLException {
/*  158 */     UniJDBCProperties uniJDBCProperties = new UniJDBCProperties(paramProperties);
/*      */     
/*  160 */     this.mProps = uniJDBCProperties;
/*      */     
/*  162 */     this.mStmtList = new Vector();
/*      */     
/*  164 */     this.mTrace = new UniJDBCTrace();
/*      */ 
/*      */     
/*  167 */     String str1 = uniJDBCProperties.getProperty("tracelevel");
/*  168 */     if (str1 != null) {
/*      */       try {
/*  170 */         int i = Integer.parseInt(str1);
/*  171 */         this.mTrace.setLevel(i);
/*  172 */       } catch (NumberFormatException numberFormatException) {}
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  177 */     String str2 = uniJDBCProperties.getProperty("tracefile");
/*  178 */     if (str2 != null) {
/*  179 */       this.mTrace.setTraceFile(str2);
/*      */     }
/*      */     
/*  182 */     if (this.mTrace.mLevel >= 5) {
/*  183 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#constructor#enter");
/*      */     }
/*      */     
/*  186 */     String str3 = uniJDBCProperties.getProperty("language");
/*  187 */     String str4 = uniJDBCProperties.getProperty("country");
/*      */     
/*  189 */     if (str3 != null && str4 != null) {
/*  190 */       if (this.mTrace.mLevel >= 2) {
/*  191 */         this.mTrace.writeTrace("Using language:" + str3 + ",country:" + str4);
/*      */       }
/*  193 */       this.mMsgFactory = new UniJDBCMsgFactory(new Locale(str3, str4));
/*      */     } else {
/*  195 */       if (this.mTrace.mLevel >= 2) {
/*  196 */         this.mTrace.writeTrace("Using default language");
/*      */       }
/*  198 */       this.mMsgFactory = new UniJDBCMsgFactory();
/*      */     } 
/*      */ 
/*      */     
/*  202 */     this.mURL = paramString;
/*      */     
/*  204 */     this.mProtocol = new UniJDBCProtocolU2Impl(this);
/*  205 */     ((UniJDBCProtocolU2Impl)this.mProtocol).setCP(paramBoolean);
/*      */     
/*  207 */     this.mProtocol.executeOpenDatabase(uniJDBCProperties);
/*      */     
/*  209 */     this.mIsOpen = true;
/*      */     
/*  211 */     if (!isUniverse()) {
/*      */       
/*  213 */       Statement statement = createStatement();
/*  214 */       statement.execute("SET QUOTED_IDENTIFIER ON;");
/*  215 */       statement.close();
/*      */     } 
/*      */     
/*  218 */     String str5 = uniJDBCProperties.getProperty("ud72_columnlabel");
/*  219 */     if (!isUniverse() && str5 != null && str5.equalsIgnoreCase("true"))
/*      */     {
/*  221 */       this.mUseUd72ColumnLabel = true;
/*      */     }
/*      */     
/*  224 */     String str6 = uniJDBCProperties.getProperty("walletid");
/*  225 */     String str7 = uniJDBCProperties.getProperty("walletpass");
/*      */     
/*  227 */     if (str6 != null && str7 != null && str6.length() > 0 && str7.length() > 0)
/*      */     {
/*  229 */       activateWallet(str6, str7);
/*      */     }
/*      */     
/*  232 */     if (this.mTrace.mLevel >= 5) {
/*  233 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#constructor#leave");
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void activateWallet(String paramString1, String paramString2) throws SQLException {
/*  239 */     String str1 = null;
/*  240 */     if (isUniverse()) {
/*      */       
/*  242 */       str1 = "call *ACTIVATE_WALLET(?, ?, ?, ?)";
/*      */     } else {
/*  244 */       str1 = "call ACTIVATE_WALLET(?, ?, ?, ?)";
/*      */     } 
/*      */     
/*  247 */     CallableStatement callableStatement = prepareCall(str1);
/*  248 */     ((UniJDBCStatement)callableStatement).markInternalStatement(true);
/*      */     
/*  250 */     callableStatement.setString(1, paramString1);
/*  251 */     callableStatement.setString(2, paramString2);
/*  252 */     callableStatement.registerOutParameter(3, -1);
/*  253 */     callableStatement.registerOutParameter(4, -1);
/*      */     
/*  255 */     callableStatement.execute();
/*      */ 
/*      */     
/*  258 */     String str2 = callableStatement.getString(3);
/*      */ 
/*      */ 
/*      */     
/*  262 */     if (str2.equalsIgnoreCase("0") != true) {
/*      */ 
/*      */       
/*  265 */       int i = Integer.parseInt(str2);
/*      */       
/*  267 */       throw new SQLException(getErrMsg(i));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getErrMsg(int paramInt) {
/*  275 */     if (paramInt >= 101200)
/*      */     {
/*  277 */       paramInt -= 101200;
/*      */     }
/*  279 */     if (paramInt < 0 || paramInt > 41)
/*      */     {
/*  281 */       return this.ADEErrText[41];
/*      */     }
/*  283 */     return this.ADEErrText[paramInt];
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkClosed() throws SQLException {
/*  288 */     if (isClosed()) {
/*  289 */       throw new SQLException("This connection has been closed.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean IsSocketAlive() {
/*  298 */     return this.mProtocol.IsSocketAlive();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void throwNotSupported() throws SQLException {
/*  304 */     SQLException sQLException = new SQLException("Not supported.");
/*      */     
/*  306 */     throw sQLException;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniJDBCTrace getTrace() {
/*  317 */     return this.mTrace;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getclLocale() {
/*  326 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getURL() {
/*  334 */     return this.mURL;
/*      */   }
/*      */ 
/*      */   
/*      */   public UniJDBCMsgFactory getMsgFactory() {
/*  339 */     return this.mMsgFactory;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDBMSType(String paramString) {
/*  347 */     if (paramString.equalsIgnoreCase("UNIDATA")) {
/*  348 */       this.mIsUniverse = false;
/*      */       
/*  350 */       this.mObjectBuilder = new UniverseObjectBuilder(this);
/*      */     } else {
/*  352 */       this.mIsUniverse = true;
/*  353 */       this.mObjectBuilder = new UniverseObjectBuilder(this);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isUniverse() {
/*  362 */     return this.mIsUniverse;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniJDBCObjectBuilder getObjectBuilder() {
/*  370 */     return this.mObjectBuilder;
/*      */   }
/*      */
/*      */   // Ported from 5.4.3.1000: lets value classes (UniJDBCDATE/TIME/DateTime) reach the
/*      */   // UniJDBCDateFormatter so an app-configured convertDateFormat is honored.
/*      */   public UniJDBCConnectionCfg getConnectionCfg() {
/*      */     if (this.mProtocol != null && this.mProtocol instanceof UniJDBCProtocolU2Impl) {
/*      */       return ((UniJDBCProtocolU2Impl)this.mProtocol).getConnectionCfg();
/*      */     }
/*      */     return null;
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
/*      */   public UniJDBCProtocol createProtocol() throws SQLException {
/*  385 */     return this.mProtocol.duplicate();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void restoreDefaultProperties() throws SQLException {
/*  393 */     closeAllStatements();
/*  394 */     setAutoCommit(true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNullDisplay() {
/*  403 */     return this.mNullDisplay;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] getNullDatabaseValue() {
/*  412 */     return this.mDatabaseNullValue;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNullDatabaseValue(byte[] paramArrayOfbyte) {
/*  420 */     if (paramArrayOfbyte != null) {
/*  421 */       this.mDatabaseNullValue = paramArrayOfbyte;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isNullValue(byte[] paramArrayOfbyte) {
/*  430 */     if (paramArrayOfbyte == null) {
/*  431 */       return false;
/*      */     }
/*  433 */     if (paramArrayOfbyte.length != this.mDatabaseNullValue.length) {
/*  434 */       return false;
/*      */     }
/*      */     
/*  437 */     for (byte b = 0; b < paramArrayOfbyte.length; b++) {
/*  438 */       if (paramArrayOfbyte[b] != this.mDatabaseNullValue[b]) {
/*  439 */         return false;
/*      */       }
/*      */     } 
/*  442 */     return true;
/*      */   }
/*      */   
/*  445 */   private static final byte[] _encodingTestData = new byte[] { 1, 2, 3, 65, 66, 48, 49 };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setClientEncoding(String paramString) throws SQLException {
/*      */     try {
/*  453 */       String str = new String(_encodingTestData, paramString);
/*  454 */     } catch (UnsupportedEncodingException unsupportedEncodingException) {
/*  455 */       throw this.mMsgFactory.createException(951010, new Object[] { paramString });
/*      */     } 
/*      */     
/*  458 */     this.mClientEncoding = paramString;
/*      */   }
/*      */ 
/*      */   
/*      */   public String decodeBytes(byte[] paramArrayOfbyte) {
/*  463 */     if (paramArrayOfbyte == null) {
/*  464 */       return null;
/*      */     }
/*  466 */     if (this.mClientEncoding == null) {
/*  467 */       return new String(paramArrayOfbyte);
/*      */     }
/*      */     try {
/*  470 */       return new String(paramArrayOfbyte, this.mClientEncoding);
/*  471 */     } catch (Exception exception) {
/*  472 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public byte[] encodeString(String paramString) {
/*  478 */     if (paramString == null) {
/*  479 */       return null;
/*      */     }
/*      */     
/*  482 */     if (this.mClientEncoding == null) {
/*  483 */       return paramString.getBytes();
/*      */     }
/*      */     
/*      */     try {
/*  487 */       return paramString.getBytes(this.mClientEncoding);
/*  488 */     } catch (Exception exception) {
/*  489 */       return null;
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
/*      */   public boolean lockSession() {
/*  501 */     return lockSession(-1L);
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
/*      */   public synchronized boolean lockSession(long paramLong) {
/*      */     // Reconstructed from the original bytecode (JD-Core could not decompile it).
/*      */     // Semantics: block until another thread releases mSessionMutexLocked.
/*      */     // paramLong <= 0 waits forever; paramLong > 0 uses a timed wait.
/*      */     if (this.mTrace.mLevel >= 5) {
/*      */       this.mTrace.writeTrace("UniJDBCConnectionImpl#lockSession():Thread:" + Thread.currentThread().getName() + ":enter");
/*      */     }
/*      */     try {
/*      */       while (this.mSessionMutexLocked) {
/*      */         if (paramLong > 0L) {
/*      */           Thread.yield();
/*      */           wait(paramLong);
/*      */         } else {
/*      */           Thread.yield();
/*      */           wait();
/*      */         }
/*      */       }
/*      */       this.mLockThread = Thread.currentThread();
/*      */       this.mSessionMutexLocked = true;
/*      */       if (this.mTrace.mLevel >= 5) {
/*      */         this.mTrace.writeTrace("UniJDBCConnectionImpl#lockSession():Thread:" + Thread.currentThread().getName() + ":leave:locked");
/*      */       }
/*      */       return true;
/*      */     } catch (Exception e) {
/*      */       if (this.mTrace.mLevel >= 5) {
/*      */         this.mTrace.writeTrace("UniJDBCConnectionImpl#lockSession():Thread:" + Thread.currentThread().getName() + ":leave:error:" + e);
/*      */       }
/*      */       return false;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void unlockSession() {
/*  543 */     if (this.mTrace.mLevel >= 5) {
/*  544 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#unlockSession():Thread:" + Thread.currentThread().getName() + ":enter");
/*      */     }
/*      */     
/*  547 */     if (this.mSessionMutexLocked) {
/*  548 */       if (this.mTrace.mLevel >= 5) {
/*  549 */         this.mTrace.writeTrace("UniJDBCConnectionImpl#unlockSession():Thread:" + Thread.currentThread().getName() + ":lock-released");
/*      */       }
/*      */       
/*  552 */       this.mSessionMutexLocked = false;
/*      */     } 
/*      */     
/*  555 */     if (this.mTrace.mLevel >= 5) {
/*  556 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#unlockSession():Thread:" + Thread.currentThread().getName() + ":leave");
/*      */     }
/*  558 */     notify();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void markCursorsToClosed(boolean paramBoolean) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private synchronized void addToStmtList(UniJDBCStatement paramUniJDBCStatement) {
/*  574 */     if (this.mStmtList == null) {
/*  575 */       this.mStmtList = new Vector();
/*      */     }
/*      */     
/*  578 */     this.mStmtList.addElement(paramUniJDBCStatement);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void removeFromStmtList(UniJDBCStatement paramUniJDBCStatement) {
/*  586 */     if (this.mTrace.mLevel >= 5) {
/*  587 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#removeFromStmtList():enter");
/*      */     }
/*      */     
/*  590 */     if (paramUniJDBCStatement == null) {
/*  591 */       if (this.mTrace.mLevel >= 1) {
/*  592 */         this.mTrace.writeTrace("UniJDBCConnectionImpl#removeFromStmtList():leave:try to remove a null statment.");
/*      */       }
/*      */       
/*      */       return;
/*      */     } 
/*  597 */     boolean bool = false;
/*      */     
/*  599 */     if (this.mStmtList != null) {
/*  600 */       bool = this.mStmtList.removeElement(paramUniJDBCStatement);
/*      */       
/*  602 */       if (this.mTrace.mLevel >= 1) {
/*  603 */         this.mTrace.writeTrace("UniJDBCConnectionImpl#removeFromStmtList():removed-flag:" + bool + ",number of statement left:" + this.mStmtList.size());
/*      */       }
/*      */     } 
/*      */     
/*  607 */     if (this.mTrace.mLevel >= 5) {
/*  608 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#removeFromStmtList():leave");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isANSIJoin() {
/*  616 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isUSVER() {
/*  622 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDbName() {
/*  628 */     return this.mProps.getProperty("account");
/*      */   }
/*      */
/*      */   // Ported from 5.4.3.1000: expose the JDBC "DeciConfig" property so
/*      */   // UniJDBCBaseDecimal can normalize locale decimal separators before parsing.
/*      */   public String getDeciConfig() {
/*      */     return this.mProps.getProperty("DeciConfig");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCurrency() {
/*  634 */     return "$";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getdbCentury() {
/*  640 */     return "$";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getdbTime() {
/*  646 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getdbLocaleProp() {
/*  652 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getglDate() {
/*  658 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getglDateTime() {
/*  664 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long getdbTodayStart() {
/*  670 */     return 0L;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long getdbTodayDate() {
/*  676 */     return 0L;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getuseDtenv() {
/*  682 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getclLocaleProp() {
/*  688 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getdbDate() {
/*  693 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isUseUd72ColumnLabel() {
/*  702 */     return this.mUseUd72ColumnLabel;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void finalize() throws Throwable {
/*  708 */     if (this.mTrace.mLevel >= 5) {
/*  709 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#finalize():enter");
/*      */     }
/*      */
/*  712 */     if (this.mIsOpen) {
/*      */       try {
/*  714 */         close();
/*  715 */       } catch (SQLException sQLException) {
/*      */         // Silently swallowing close() failures in finalize() was how orphaned U2
/*      */         // transactions / file locks went unnoticed for years. Log at least.
/*      */         if (this.mTrace.mLevel >= 1) {
/*      */           this.mTrace.writeTrace("UniJDBCConnectionImpl#finalize():close() threw:" + sQLException);
/*      */         }
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  720 */     if (this.mTrace.mLevel >= 5) {
/*  721 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#finalize():leave");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearWarnings() throws SQLException {
/*  732 */     this.mConnWarnings = null;
/*  733 */     if (this.mProtocol != null) {
/*  734 */       this.mProtocol.clearWarnings();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void close() throws SQLException {
/*  741 */     if (this.mTrace.mLevel >= 5) {
/*  742 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#close():enter");
/*      */     }
/*      */
/*      */     // JDBC 4 spec: calling close() on a Connection that is already closed is a no-op.
/*  745 */     if (!this.mIsOpen) {
/*      */       return;
/*      */     }
/*      */
/*      */     SQLException firstException = null;
/*      */
/*      */     // Close any remaining open statements so server-side cursors / record locks
/*      */     // are released before we tear down the session.
/*  749 */     while (this.mStmtList.size() > 0) {
/*  750 */       UniJDBCStatement uniJDBCStatement = (UniJDBCStatement)this.mStmtList.elementAt(0);
/*      */       try {
/*  751 */         uniJDBCStatement.close();
/*      */       } catch (SQLException sQLException) {
/*      */         if (firstException == null) firstException = sQLException;
/*      */         // close() normally removes the statement from mStmtList; if it threw
/*      */         // before reaching that line we must pop it ourselves to avoid looping forever.
/*      */         if (this.mStmtList.size() > 0 && this.mStmtList.elementAt(0) == uniJDBCStatement) {
/*      */           this.mStmtList.removeElementAt(0);
/*      */         }
/*      */       }
/*      */     }
/*      */
/*      */     // Roll back any uncommitted transaction before disconnecting. Otherwise the U2
/*      */     // server is left holding record/file locks from the dangling tx until the session
/*      */     // times out, and disconnectServer() can block waiting for the tx to resolve -- which
/*      */     // is the exact "UPDATE succeeds but request hangs" failure mode under ColdFusion/Lucee.
/*      */     try {
/*      */       if (!this.mProtocol.getAutoCommit()) {
/*      */         if (this.mTrace.mLevel >= 2) {
/*      */           this.mTrace.writeTrace("UniJDBCConnectionImpl#close():rolling back pending transaction before disconnect");
/*      */         }
/*      */         rollbackBeforeDisconnect();
/*      */       }
/*      */     } catch (SQLException sQLException) {
/*      */       if (this.mTrace.mLevel >= 1) {
/*      */         this.mTrace.writeTrace("UniJDBCConnectionImpl#close():rollback-on-close failed:" + sQLException);
/*      */       }
/*      */       if (firstException == null) firstException = sQLException;
/*      */     }
/*      */
/*      */     try {
/*  754 */       this.mProtocol.executeCloseDatabase();
/*      */     } catch (SQLException sQLException) {
/*      */       if (firstException == null) firstException = sQLException;
/*      */     } finally {
/*  756 */       this.mIsOpen = false;
/*      */     }
/*      */
/*  758 */     if (this.mTrace.mLevel >= 5) {
/*  759 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#close():leave");
/*      */     }
/*      */
/*      */     if (firstException != null) throw firstException;
/*      */   }
/*      */ 
/*      */   
/*      */   public synchronized void closeAllStatements() {
/*  765 */     if (this.mIsOpen) {
/*  766 */       while (this.mStmtList.size() > 0) {
/*  767 */         UniJDBCStatement uniJDBCStatement = (UniJDBCStatement)this.mStmtList.elementAt(0);
/*      */         try {
/*  769 */           uniJDBCStatement.close();
/*  770 */         } catch (SQLException sQLException) {
/*  771 */           if (this.mTrace.mLevel >= 1) {
/*  772 */             this.mTrace.writeTrace("UniJDBCConnectionImpl#closeAllStatements():error:" + sQLException);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void refresh(int paramInt) throws SQLException {
/*  782 */     if (paramInt == 2 || paramInt == 3) {
/*      */       
/*  784 */       this.mProtocol.executeReopenDatabase(this.mProps, paramInt);
/*      */       
/*  786 */       if (!isUniverse()) {
/*      */         
/*  788 */         Statement statement = createStatement();
/*  789 */         statement.execute("SET QUOTED_IDENTIFIER ON;");
/*  790 */         statement.close();
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void commit() throws SQLException {
/*  799 */     if (this.mTrace.mLevel >= 5) {
/*  800 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#commit():enter");
/*      */     }
/*      */     
/*  803 */     this.mProtocol.executeCommit();
/*      */     
/*  805 */     if (this.mTrace.mLevel >= 5) {
/*  806 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#commit():leave");
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private synchronized UniJDBCStatement _createStatement() throws SQLException {
/*  812 */     if (this.mTrace.mLevel >= 5) {
/*  813 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#_createStatement():enter");
/*      */     }
/*      */     
/*  816 */     if (!this.mIsOpen) {
/*  817 */       throw this.mMsgFactory.createException(930003);
/*      */     }
/*      */     
/*  820 */     UniJDBCStatementImpl uniJDBCStatementImpl = new UniJDBCStatementImpl(this);
/*      */     
/*  822 */     addToStmtList(uniJDBCStatementImpl);
/*      */     
/*  824 */     if (this.mTrace.mLevel >= 5) {
/*  825 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#_createStatement():leave");
/*      */     }
/*  827 */     return uniJDBCStatementImpl;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized Statement createStatement() throws SQLException {
/*  833 */     if (this.mTrace.mLevel >= 5) {
/*  834 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#createStatement():enter");
/*      */     }
/*      */     
/*  837 */     UniJDBCStatement uniJDBCStatement = _createStatement();
/*      */     
/*  839 */     if (this.mTrace.mLevel >= 5) {
/*  840 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#createStatement():leave");
/*      */     }
/*      */     
/*  843 */     return uniJDBCStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized Statement createStatement(int paramInt1, int paramInt2) throws SQLException {
/*  849 */     if (this.mTrace.mLevel >= 5) {
/*  850 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#createStatement(int,int):enter");
/*      */     }
/*      */     
/*  853 */     checkTypeAndConcurrency(paramInt1, paramInt2);
/*      */     
/*  855 */     UniJDBCStatement uniJDBCStatement = _createStatement();
/*      */     
/*  857 */     uniJDBCStatement.setRSType(paramInt1);
/*  858 */     uniJDBCStatement.setRSConcurrency(paramInt2);
/*      */     
/*  860 */     if (this.mTrace.mLevel >= 5) {
/*  861 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#createStatement(int,int):leave");
/*      */     }
/*      */     
/*  864 */     return uniJDBCStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getAutoCommit() throws SQLException {
/*  870 */     return this.mProtocol.getAutoCommit();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCatalog() throws SQLException {
/*  876 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public DatabaseMetaData getMetaData() throws SQLException {
/*  882 */     return new UniJDBCDatabaseMetaData(this);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTransactionIsolation() throws SQLException {
/*  888 */     int i = this.mProtocol.getIsoLevel();
/*  889 */     this.mTrace.writeTrace("getTransactionIsolation returns:" + i);
/*  890 */     return i;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Map getTypeMap() throws SQLException {
/*  896 */     return this._typeMap;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public SQLWarning getWarnings() throws SQLException {
/*      */     SQLWarning sQLWarning;
/*  903 */     if (this.mProtocol != null && (
/*  904 */       sQLWarning = this.mProtocol.getWarnings()) != null) {
/*  905 */       addWarning(sQLWarning);
/*  906 */       this.mProtocol.clearWarnings();
/*      */     } 
/*      */     
/*  909 */     return this.mConnWarnings;
/*      */   }
/*      */ 
/*      */   
/*      */   private void addWarning(SQLWarning paramSQLWarning) {
/*  914 */     if (this.mConnWarnings == null) {
/*  915 */       this.mConnWarnings = paramSQLWarning;
/*      */     } else {
/*  917 */       SQLWarning sQLWarning = this.mConnWarnings;
/*  918 */       while (sQLWarning.getNextWarning() != null) {
/*  919 */         sQLWarning = sQLWarning.getNextWarning();
/*      */       }
/*  921 */       sQLWarning.setNextWarning(paramSQLWarning);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isClosed() throws SQLException {
/*  928 */     return !this.mIsOpen;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isReadOnly() throws SQLException {
/*  934 */     return this.mReadOnly;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String nativeSQL(String paramString) throws SQLException {
/*  940 */     UniJDBCNativeSQL uniJDBCNativeSQL = new UniJDBCNativeSQL(paramString, this);
/*      */     
/*  942 */     return uniJDBCNativeSQL.getNewString();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private UniJDBCCallableStatement _prepareCall(String paramString) throws SQLException {
/*  948 */     if (this.mTrace.mLevel >= 5) {
/*  949 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#_pepareCall(String):enter");
/*      */     }
/*      */     
/*  952 */     if (!this.mIsOpen) {
/*  953 */       throw this.mMsgFactory.createException(930003);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  958 */     UniJDBCCallableStatementImpl uniJDBCCallableStatementImpl = new UniJDBCCallableStatementImpl(this, paramString);
/*  959 */     addToStmtList(uniJDBCCallableStatementImpl);
/*      */     
/*  961 */     if (this.mTrace.mLevel >= 5) {
/*  962 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#_pepareCall(String):leave");
/*      */     }
/*  964 */     return uniJDBCCallableStatementImpl;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CallableStatement prepareCall(String paramString) throws SQLException {
/*  971 */     if (this.mTrace.mLevel >= 5) {
/*  972 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareCall(String):enter");
/*      */     }
/*      */     
/*  975 */     UniJDBCCallableStatement uniJDBCCallableStatement = _prepareCall(paramString);
/*      */     
/*  977 */     if (this.mTrace.mLevel >= 5) {
/*  978 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareCall(String):leave");
/*      */     }
/*  980 */     return uniJDBCCallableStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public CallableStatement prepareCall(String paramString, int paramInt1, int paramInt2) throws SQLException {
/*  986 */     if (this.mTrace.mLevel >= 5) {
/*  987 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareCall(String,int,int):enter");
/*      */     }
/*      */     
/*  990 */     checkTypeAndConcurrency(paramInt1, paramInt2);
/*      */     
/*  992 */     UniJDBCCallableStatement uniJDBCCallableStatement = _prepareCall(paramString);
/*      */     
/*  994 */     uniJDBCCallableStatement.setRSType(paramInt1);
/*  995 */     uniJDBCCallableStatement.setRSConcurrency(paramInt2);
/*      */ 
/*      */     
/*  998 */     if (this.mTrace.mLevel >= 5) {
/*  999 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareCall(String,int,int):leave");
/*      */     }
/*      */     
/* 1002 */     return uniJDBCCallableStatement;
/*      */   }
/*      */ 
/*      */   
/*      */   private synchronized UniJDBCPreparedStatement _prepareStatement(String paramString) throws SQLException {
/* 1007 */     if (this.mTrace.mLevel >= 5) {
/* 1008 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#_pepareStatement(String):enter");
/*      */     }
/*      */     
/* 1011 */     if (!this.mIsOpen) {
/* 1012 */       throw this.mMsgFactory.createException(930003);
/*      */     }
/*      */ 
/*      */     
/* 1016 */     UniJDBCPreparedStatementImpl uniJDBCPreparedStatementImpl = new UniJDBCPreparedStatementImpl(this, paramString);
/* 1017 */     addToStmtList(uniJDBCPreparedStatementImpl);
/*      */     
/* 1019 */     if (this.mTrace.mLevel >= 5) {
/* 1020 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#_pepareStatement(String):leave");
/*      */     }
/* 1022 */     return uniJDBCPreparedStatementImpl;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized PreparedStatement prepareStatement(String paramString) throws SQLException {
/* 1028 */     if (this.mTrace.mLevel >= 5) {
/* 1029 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareStatement(String):enter");
/*      */     }
/*      */     
/* 1032 */     UniJDBCPreparedStatement uniJDBCPreparedStatement = _prepareStatement(paramString);
/*      */     
/* 1034 */     if (this.mTrace.mLevel >= 5) {
/* 1035 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareStatement(String):leave");
/*      */     }
/* 1037 */     return uniJDBCPreparedStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized PreparedStatement prepareStatement(String paramString, int paramInt1, int paramInt2) throws SQLException {
/* 1043 */     if (this.mTrace.mLevel >= 5) {
/* 1044 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareStatement(String,int,int):enter");
/*      */     }
/*      */     
/* 1047 */     checkTypeAndConcurrency(paramInt1, paramInt2);
/*      */     
/* 1049 */     UniJDBCPreparedStatement uniJDBCPreparedStatement = _prepareStatement(paramString);
/*      */     
/* 1051 */     uniJDBCPreparedStatement.setRSType(paramInt1);
/* 1052 */     uniJDBCPreparedStatement.setRSConcurrency(paramInt2);
/*      */     
/* 1054 */     if (this.mTrace.mLevel >= 5) {
/* 1055 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#pepareStatement(String,int,int):leave");
/*      */     }
/*      */     
/* 1058 */     return uniJDBCPreparedStatement;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAutoCommit(boolean paramBoolean) throws SQLException {
/* 1064 */     if (this.mTrace.mLevel >= 5) {
/* 1065 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#setAutoCommit():enter");
/*      */     }
/*      */     
/* 1068 */     this.mProtocol.setAutoCommit(paramBoolean);
/*      */     
/* 1070 */     if (this.mTrace.mLevel >= 5) {
/* 1071 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#setAutoCommit():leave");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCatalog(String paramString) throws SQLException {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void setReadOnly(boolean paramBoolean) throws SQLException {
/* 1083 */     this.mReadOnly = paramBoolean;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkTypeAndConcurrency(int paramInt1, int paramInt2) throws SQLException {
/* 1091 */     if (paramInt1 != 1003 && paramInt1 != 1004) {
/* 1092 */       throw this.mMsgFactory.createException(951012, new Object[] { new Integer(paramInt1) });
/*      */     }
/*      */     
/* 1095 */     if (paramInt2 != 1007) {
/* 1096 */       throw this.mMsgFactory.createException(951013, new Object[] { new Integer(paramInt2) });
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void rollback() throws SQLException {
/* 1103 */     if (this.mTrace.mLevel >= 5) {
/* 1104 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#rollback():enter");
/*      */     }
/*      */     
/* 1107 */     if (!this.mIsOpen) {
/* 1108 */       throw this.mMsgFactory.createException(951040);
/*      */     }
/*      */     
/* 1111 */     this.mProtocol.executeRollback();
/*      */     
/* 1113 */     if (this.mTrace.mLevel >= 5) {
/* 1114 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#rollback():leave");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTransactionIsolation(int paramInt) throws SQLException {
/* 1121 */     if (this.mTrace.mLevel >= 5) {
/* 1122 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#setTransactionIsolation():enter");
/*      */     }
/*      */     
/* 1125 */     this.mProtocol.setIsoLevel(paramInt);
/*      */     
/* 1127 */     if (this.mTrace.mLevel >= 5) {
/* 1128 */       this.mTrace.writeTrace("UniJDBCConnectionImpl#setTransactionIsolation():leave");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTypeMap(Map paramMap) throws SQLException {
/* 1135 */     this._typeMap = paramMap;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVersions(int paramInt1, int paramInt2, int paramInt3) {
/* 1166 */     this._serverProductVersion = paramInt1;
/* 1167 */     this._clientMiddlewareVersion = paramInt2;
/* 1168 */     this._serverMiddlewareVersion = paramInt3;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getServerProductVersion() {
/* 1176 */     return this._serverProductVersion;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Array createArrayOf(String paramString, Object[] paramArrayOfObject) throws SQLException {
/* 1182 */     throwNotSupported();
/* 1183 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Blob createBlob() throws SQLException {
/* 1188 */     throwNotSupported();
/* 1189 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Clob createClob() throws SQLException {
/* 1194 */     throwNotSupported();
/* 1195 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public NClob createNClob() throws SQLException {
/* 1200 */     throwNotSupported();
/* 1201 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public SQLXML createSQLXML() throws SQLException {
/* 1207 */     throwNotSupported();
/* 1208 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Statement createStatement(int paramInt1, int paramInt2, int paramInt3) throws SQLException {
/* 1216 */     throwNotSupported();
/* 1217 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Struct createStruct(String paramString, Object[] paramArrayOfObject) throws SQLException {
/* 1224 */     throwNotSupported();
/* 1225 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Properties getClientInfo() throws SQLException {
/* 1231 */     throwNotSupported();
/* 1232 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getClientInfo(String paramString) throws SQLException {
/* 1238 */     throwNotSupported();
/* 1239 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getHoldability() throws SQLException {
/* 1245 */     throwNotSupported();
/* 1246 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isValid(int paramInt) throws SQLException {
/*      */     // JDBC 4 spec: isValid() must NOT throw when the connection is closed; just
/*      */     // return false. Throwing a negative-timeout SQLException is still required.
/* 1252 */     if (paramInt < 0) {
/* 1253 */       throw new SQLException("Invalid timeout (" + paramInt + " < 0).");
/*      */     }
/*      */     if (isClosed()) {
/*      */       return false;
/*      */     }
/* 1255 */     boolean bool = false;
/* 1256 */     Statement statement = null;
/*      */     try {
/* 1260 */       statement = createStatement();
/* 1261 */       statement.setQueryTimeout(paramInt);
/*      */       ResultSet resultSet;
/* 1262 */       if (isUniverse()) {
/*      */         // A keyed read of one VOC record instead of COUNT(*): the count scanned
/*      */         // the whole VOC on every validation, and at isolation 2 or higher a scan
/*      */         // fails on any record another session has locked, so a healthy
/*      */         // connection could be reported invalid.
/* 1263 */         resultSet = statement.executeQuery("SELECT @ID FROM VOC WHERE @ID = 'VOC';");
/*      */       } else {
/* 1266 */         resultSet = statement.executeQuery("SELECT COUNT(*) FROM privilege;");
/*      */       }
/* 1268 */       resultSet.close();
/* 1269 */       bool = true;
/* 1272 */     } catch (SQLException sQLException) {
/* 1273 */       if (this.mTrace.mLevel >= 1) {
/* 1273 */         this.mTrace.writeTrace("UniJDBCConnectionImpl#isValid():connection invalid:" + sQLException);
/*      */       }
/*      */     } finally {
/* 1277 */       if (statement != null) try { statement.close(); } catch (Exception exception) {}
/*      */     }
/* 1279 */     return bool;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CallableStatement prepareCall(String paramString, int paramInt1, int paramInt2, int paramInt3) throws SQLException {
/* 1287 */     throwNotSupported();
/* 1288 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreparedStatement prepareStatement(String paramString, int paramInt) throws SQLException {
/* 1295 */     throwNotSupported();
/* 1296 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreparedStatement prepareStatement(String paramString, int[] paramArrayOfint) throws SQLException {
/* 1303 */     throwNotSupported();
/* 1304 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreparedStatement prepareStatement(String paramString, String[] paramArrayOfString) throws SQLException {
/* 1311 */     throwNotSupported();
/* 1312 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PreparedStatement prepareStatement(String paramString, int paramInt1, int paramInt2, int paramInt3) throws SQLException {
/* 1320 */     throwNotSupported();
/* 1321 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void releaseSavepoint(Savepoint paramSavepoint) throws SQLException {
/* 1327 */     throwNotSupported();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void rollback(Savepoint paramSavepoint) throws SQLException {
/* 1333 */     throwNotSupported();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setClientInfo(Properties paramProperties) throws SQLClientInfoException {
/*      */     try {
/* 1341 */       throwNotSupported();
/* 1342 */     } catch (Exception exception) {
/*      */       
/* 1344 */       throw new SQLClientInfoException();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setClientInfo(String paramString1, String paramString2) throws SQLClientInfoException {
/*      */     try {
/* 1353 */       throwNotSupported();
/* 1354 */     } catch (Exception exception) {
/*      */       
/* 1356 */       throw new SQLClientInfoException();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHoldability(int paramInt) throws SQLException {
/* 1363 */     throwNotSupported();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Savepoint setSavepoint() throws SQLException {
/* 1369 */     throwNotSupported();
/* 1370 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Savepoint setSavepoint(String paramString) throws SQLException {
/* 1376 */     throwNotSupported();
/* 1377 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isWrapperFor(Class<?> paramClass) throws SQLException {
/* 1382 */     return paramClass.isAssignableFrom(getClass());
/*      */   }
/*      */ 
/*      */   
/*      */   public <T> T unwrap(Class<T> paramClass) throws SQLException {
/* 1387 */     if (paramClass.isAssignableFrom(getClass()))
/*      */     {
/* 1389 */       return (T)this;
/*      */     }
/* 1391 */     throw new SQLException("Cannot unwrap to " + paramClass.getName());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   // Rolls back the open transaction without starting a new one (the disconnect
/*      */   // that follows would only discard it). Falls back to the vendor rollback for
/*      */   // any other protocol implementation.
/*      */   private void rollbackBeforeDisconnect() throws SQLException {
/*      */     if (this.mProtocol instanceof UniJDBCProtocolU2Impl) {
/*      */       ((UniJDBCProtocolU2Impl)this.mProtocol).executeRollbackForClose();
/*      */     } else {
/*      */       this.mProtocol.executeRollback();
/*      */     }
/*      */   }
/*      */
/*      */   public void abort(Executor paramExecutor) throws SQLException {
/*      */     // JDBC 4.1 spec: abort() terminates the connection. No-op if already closed.
/*      */     // The connection is marked closed under the same monitor close() uses, so the
/*      */     // two cannot both tear the session down. The teardown itself (rollback, then
/*      */     // disconnect) runs on the Executor, or inline when none is supplied, because
/*      */     // it waits for the session lock and can block behind a stuck statement.
/*      */     synchronized (this) {
/*      */       if (!this.mIsOpen) return;
/*      */       this.mIsOpen = false;
/*      */       // The disconnect drops every server cursor; forget the statements without
/*      */       // a round trip each.
/*      */       this.mStmtList.removeAllElements();
/*      */     }
/*      */     Runnable teardown = new Runnable() {
/*      */       public void run() {
/*      */         try {
/*      */           if (!mProtocol.getAutoCommit()) {
/*      */             rollbackBeforeDisconnect();
/*      */           }
/*      */         } catch (SQLException sQLException) {
/*      */           if (mTrace.mLevel >= 1) {
/*      */             mTrace.writeTrace("UniJDBCConnectionImpl#abort():rollback failed:" + sQLException);
/*      */           }
/*      */         }
/*      */         try {
/*      */           mProtocol.executeCloseDatabase();
/*      */         } catch (SQLException ignored) {
/*      */           if (mTrace.mLevel >= 1) {
/*      */             mTrace.writeTrace("UniJDBCConnectionImpl#abort():disconnect failed:" + ignored);
/*      */           }
/*      */         }
/*      */       }
/*      */     };
/*      */     if (paramExecutor != null) {
/*      */       paramExecutor.execute(teardown);
/*      */     } else {
/*      */       teardown.run();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNetworkTimeout() throws SQLException {
/* 1403 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getSchema() throws SQLException {
/* 1409 */     return null;
/*      */   }
/*      */   
/*      */   public void setNetworkTimeout(Executor paramExecutor, int paramInt) throws SQLException {}
/*      */   
/*      */   public void setSchema(String paramString) throws SQLException {}
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCConnectionImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */