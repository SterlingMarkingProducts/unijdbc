package com.rs.u2.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

public interface UniJDBCConnection extends Connection {
  public static final String PROTOCOL_NAME = "rs-u2";
  
  public static final String PROPERTY_LOGINTIMEOUT = "logintimeout";
  
  public static final String PROPERTY_DSNAME = "dsname";
  
  public static final String PROPERTY_DSDESC = "dsdesc";
  
  public static final String PROPERTY_HOST = "host";
  
  public static final String PROPERTY_PORT = "port";
  
  public static final String PROPERTY_PROXYHOST = "proxyhost";
  
  public static final String PROPERTY_PROXYPORT = "proxyport";
  
  public static final String PROPERTY_PROXYTOKEN = "proxytoken";
  
  public static final String PROPERTY_ODBCDSNAME = "odbcdsn";
  
  public static final String PROPERTY_CONFIGURL = "configurl";
  
  public static final String PROPERTY_ACCOUNT = "account";
  
  public static final String PROPERTY_USER = "user";
  
  public static final String PROPERTY_PASSWORD = "password";
  
  public static final String PROPERTY_DBMSTYPE = "dbmstype";
  
  public static final String PROPERTY_NETWORK = "network";
  
  public static final String PROPERTY_SERVICE = "service";
  
  public static final String PROPERTY_TRACELEVEL = "tracelevel";
  
  public static final String PROPERTY_TRACEFILE = "tracefile";
  
  public static final String PROPERTY_LANGUAGE = "language";
  
  public static final String PROPERTY_COUNTRY = "country";
  
  public static final String PROPERTY_EUROCODE = "eurocode";
  
  public static final String PROPERTY_CLIENTENCODING = "clientencoding";
  
  public static final String PROPERTY_SSL = "ssl";
  
  public static final String PROPERTY_KEYSTORE = "keystore";
  
  public static final String PROPERTY_KEYSTORE_PWD = "keystorePwd";
  
  public static final String PROPERTY_TRUSTSTORE = "truststore";
  
  public static final String PROPERTY_TRUSTSTORE_PWD = "truststorePwd";
  
  public static final String PROPERTY_CIPHER_SUITES = "cipherSuites";
  
  public static final String PROPERTY_UD72_COLUMNLABEL = "ud72_columnlabel";
  
  public static final String DBMSTYPE_UNIDATA = "UNIDATA";
  
  public static final String DBMSTYPE_UNIVERSE = "UNIVERSE";
  
  public static final String PROPERTY_WALLETID = "walletid";
  
  public static final String PROPERTY_WALLETPASS = "walletpass";
  
  UniJDBCTrace getTrace();
  
  String getclLocale();
  
  String getURL();
  
  UniJDBCMsgFactory getMsgFactory();
  
  void setDBMSType(String paramString);
  
  boolean isUniverse();
  
  UniJDBCObjectBuilder getObjectBuilder();
  
  UniJDBCProtocol createProtocol() throws SQLException;
  
  String getNullDisplay();
  
  byte[] getNullDatabaseValue();
  
  void setNullDatabaseValue(byte[] paramArrayOfbyte);
  
  boolean isNullValue(byte[] paramArrayOfbyte);
  
  void setClientEncoding(String paramString) throws SQLException;
  
  String decodeBytes(byte[] paramArrayOfbyte);
  
  byte[] encodeString(String paramString);
  
  boolean lockSession();
  
  boolean lockSession(long paramLong);
  
  void unlockSession();
  
  void markCursorsToClosed(boolean paramBoolean);
  
  void removeFromStmtList(UniJDBCStatement paramUniJDBCStatement);
  
  void closeAllStatements();
  
  void restoreDefaultProperties() throws SQLException;
  
  void refresh(int paramInt) throws SQLException;
  
  boolean isANSIJoin();
  
  boolean isUSVER();
  
  String getDbName();

  // Ported from 5.4.3.1000: locale decimal separator (U2 "DeciConfig" property).
  // Used by UniJDBCBaseDecimal.fromDatabase() to normalize European decimal
  // commas to "." before BigDecimal parsing.
  String getDeciConfig();

  String getCurrency();
  
  String getdbCentury();
  
  String getdbTime();
  
  boolean getdbLocaleProp();
  
  String getglDate();
  
  String getglDateTime();
  
  long getdbTodayStart();
  
  long getdbTodayDate();
  
  boolean getuseDtenv();
  
  boolean getclLocaleProp();
  
  String getdbDate();
  
  boolean isUseUd72ColumnLabel();
  
  void setVersions(int paramInt1, int paramInt2, int paramInt3);
  
  int getServerProductVersion();
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCConnection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */