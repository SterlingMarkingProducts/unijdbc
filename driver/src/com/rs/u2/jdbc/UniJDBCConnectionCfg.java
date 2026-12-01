/*      */ package com.rs.u2.jdbc;
/*      */ 
/*      */ import java.io.BufferedReader;
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStreamReader;
/*      */ import java.net.URL;
/*      */ import java.sql.SQLException;
/*      */ import java.util.Enumeration;
/*      */ import java.util.Locale;
/*      */ import java.util.Vector;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UniJDBCConnectionCfg
/*      */ {
/*      */   private String mConfigURL;
/*      */   private UniJDBCProperties mProps;
/*      */   private UniJDBCConnection mConnection;
/*      */   private UniJDBCTrace mTrace;
/*      */   private UniJDBCMsgFactory mMsgFactory;
/*      */   protected String hostName;
/*      */   protected int hostPort;
/*      */   protected String proxyHost;
/*      */   protected int proxyPort;
/*      */   protected String proxyToken;
/*      */   protected String service;
/*      */   protected String network;
/*      */   protected String dbmsType;
/*      */   protected String userName;
/*      */   protected String password;
/*      */   protected String accountPath;
/*      */   protected String keystore;
/*      */   protected String keystorePwd;
/*      */   protected String truststore;
/*      */   protected String truststorePwd;
/*      */   protected String cipherSuites;
/*      */   protected boolean sslFlag;
/*      */   boolean isToUDT;
/*      */   boolean euroEnabled;
/*      */   int nlson;
/*      */   int nlslcmode;
/*      */   int isNF1;
/*      */   int txNestLevel;
/*      */   int procIsoLevel;
/*      */   int actIsoLevel;
/*      */   protected String NLSMap;
/*      */   protected String NLSLCTime;
/*      */   protected String NLSLCNumeric;
/*      */   protected String NLSLCMonetary;
/*      */   protected String NLSLCCtype;
/*      */   protected String NLSLCCollate;
/*      */   protected int euroCode;
/*      */   protected String ud72_columnLabel;
/*      */   protected String walletid;
/*      */   protected String walletpass;
/*      */   // Ported from 5.4.3.1000: JDBC "convertDateFormat" connection property drives this.
/*      */   protected String convertDateFormat;
/*      */   protected UniJDBCDateFormatter dateFormatter;
/*      */   // "pinisolation" URL property: when >= 0, the connection's transaction
/*      */   // isolation is pinned to this JDBC level and engine calls to
/*      */   // setTransactionIsolation() are ignored. Needed for Adobe CF10, whose
/*      */   // embedded JRun pool hardcodes READ_COMMITTED on every connection with no
/*      */   // admin setting -- at which UV SQL takes read locks during SELECT scans and
/*      */   // aborts (1502) whenever any scanned record is locked by another session.
/*      */   protected int pinIsolation = -1;
/*      */   boolean emptyNull;
/*      */   boolean autoCommit;
/*      */   boolean odbcPrecision;
/*      */   boolean truncRound;
/*      */   boolean sendTround;
/*      */   boolean sconTime;
/*      */   boolean sconNumeric;
/*      */   boolean sconMonetary;
/*      */   boolean sconCtype;
/*      */   boolean sconCollate;
/*      */   boolean scondateprec;
/*      */   boolean scondateform;
/*      */   UniJDBCProperties errorMap;
/*      */   int maxFetchBuff;
/*      */   int maxFetchCols;
/*      */   short maxChar;
/*      */   short maxVarChar;
/*      */   long maxLongVarChar;
/*      */   short smIntPrec;
/*      */   short intPrec;
/*      */   short floatPrec;
/*      */   short realPrec;
/*      */   short dblPrec;
/*      */   long bigIntPrec;
/*      */   short datePrec;
/*      */   short dateFetch;
/*      */   String txStart;
/*      */   String txRoll;
/*      */   String txCommit;
/*      */   String dateForm;
/*      */   int eodCode;
/*      */   boolean knowPrecision;
/*      */   boolean knowNullable;
/*      */   boolean knowScale;
/*      */   boolean knowDspSize;
/*      */   boolean knowUnsigned;
/*      */   boolean knowMoney;
/*      */   boolean knowUpdate;
/*      */   boolean knowAutoInc;
/*      */   boolean knowCase;
/*      */   boolean knowSearch;
/*      */   boolean knowTypeName;
/*      */   boolean markerName;
/*      */   boolean descB4Exec;
/*      */   boolean useTgiTx;
/*      */   boolean txBehavior;
/*      */   
/*      */   public UniJDBCConnectionCfg(UniJDBCConnection paramUniJDBCConnection, UniJDBCProperties paramUniJDBCProperties) throws SQLException {
/*  704 */     this.hostName = null;
/*  705 */     this.hostPort = 31438;
/*  706 */     this.proxyHost = null;
/*  707 */     this.proxyPort = 31448;
/*  708 */     this.proxyToken = null;
/*  709 */     this.service = null;
/*  710 */     this.network = null;
/*  711 */     this.dbmsType = null;
/*  712 */     this.userName = null;
/*  713 */     this.password = null;
/*  714 */     this.accountPath = null;
/*      */ 
/*      */     
/*  717 */     this.keystore = null;
/*  718 */     this.keystorePwd = null;
/*  719 */     this.truststore = null;
/*  720 */     this.truststorePwd = null;
/*  721 */     this.cipherSuites = null;
/*  722 */     this.sslFlag = false;
/*      */ 
/*      */ 
/*      */     
/*  726 */     this.isToUDT = false;
/*  727 */     this.euroEnabled = false;
/*  728 */     this.nlson = 0;
/*  729 */     this.nlslcmode = 0;
/*  730 */     this.isNF1 = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  736 */     this.NLSMap = "";
/*  737 */     this.NLSLCTime = "";
/*  738 */     this.NLSLCNumeric = "";
/*  739 */     this.NLSLCMonetary = "";
/*  740 */     this.NLSLCCtype = "";
/*  741 */     this.NLSLCCollate = "";
/*      */     
/*  743 */     this.euroCode = -1;
/*      */ 
/*      */     
/*  746 */     this.ud72_columnLabel = "";
/*      */ 
/*      */     
/*  749 */     this.walletid = "";
/*  750 */     this.walletpass = "";
/*      */     this.convertDateFormat = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  767 */     this.errorMap = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  803 */     this.descB4Exec = true; this.autoCommit = true; this.sendTround = true; this.odbcPrecision = true; this.truncRound = false; this.mProps = paramUniJDBCProperties; this.mConfigURL = this.mProps.getProperty("configurl"); this.mConnection = paramUniJDBCConnection; this.mTrace = paramUniJDBCConnection.getTrace(); this.mMsgFactory = paramUniJDBCConnection.getMsgFactory(); String str1 = this.mProps.getProperty("host"); String str2 = this.mProps.getProperty("odbcdsn"); String str3 = this.mProps.getProperty("port"); if (str3 != null) try { this.hostPort = Integer.parseInt(str3); } catch (NumberFormatException numberFormatException) {}  this.proxyHost = this.mProps.getProperty("proxyhost"); if (this.proxyHost != null) { String str = this.mProps.getProperty("proxyport"); if (str != null) try { this.proxyPort = Integer.parseInt(str); } catch (NumberFormatException numberFormatException) {}  this.proxyToken = this.mProps.getProperty("proxytoken"); }  this.accountPath = this.mProps.getProperty("account"); this.ud72_columnLabel = this.mProps.getProperty("ud72_columnlabel"); this.walletid = this.mProps.getProperty("walletid"); this.walletpass = this.mProps.getProperty("walletpass"); String str4 = this.mProps.getProperty("eurocode"); if (str4 != null && str4.length() > 0) try { this.euroCode = Integer.decode(str4).intValue(); } catch (NumberFormatException numberFormatException) { throw this.mMsgFactory.createException(951029); }   String str5 = this.mProps.getProperty("clientencoding"); if (str5 != null && str5.length() > 0) this.mConnection.setClientEncoding(str5);  if (str1 != null) { configByHostname(str1); } else if (str2 != null) { configByDataSource(str2); }  if (this.isToUDT) { this.procIsoLevel = this.actIsoLevel = 2; } else { this.procIsoLevel = this.actIsoLevel = 0; }
/*      */     // Ported from 5.4.3.1000: configure date formatter from "convertDateFormat" URL property.
/*      */     // Recognized values: "epoch", "epochMillis", or any SimpleDateFormat pattern (e.g. "yyyy-MM-dd").
/*      */     // Empty/null/"true"/"false" => default formatting (Date.toString()).
/*      */     this.convertDateFormat = this.mProps.getProperty("convertDateFormat");
/*      */     if (this.convertDateFormat != null && this.convertDateFormat.length() > 0) {
/*      */       try {
/*      */         this.dateFormatter = new UniJDBCDateFormatter(this.convertDateFormat);
/*      */         if (this.mTrace.mLevel >= 2) this.mTrace.writeTrace("Date formatter initialized with pattern: " + this.convertDateFormat);
/*      */       } catch (Exception exception) {
/*      */         if (this.mTrace.mLevel >= 1) this.mTrace.writeTrace("Invalid convertDateFormat: " + this.convertDateFormat + ", using default. Error: " + exception.getMessage());
/*      */         this.dateFormatter = new UniJDBCDateFormatter(null);
/*      */       }
/*      */     } else {
/*      */       this.dateFormatter = new UniJDBCDateFormatter(null);
/*      */     }
/*      */     // "pinisolation" URL property (JDBC level: 0, 1, 2, 4 or 8): pin the session
/*      */     // isolation and ignore engine setTransactionIsolation() calls. See field doc.
/*      */     String strPin = this.mProps.getProperty("pinisolation");
/*      */     if (strPin != null && strPin.length() > 0) {
/*      */       try {
/*      */         int pin = Integer.parseInt(strPin.trim());
/*      */         if (pin == 0 || pin == 1 || pin == 2 || pin == 4 || pin == 8) {
/*      */           this.pinIsolation = pin;
/*      */           // apply the pinned level as the session's working isolation
/*      */           // (JDBC 0,1,2,4,8 -> UV 0,1,2,3,4; same mapping as setIsoLevel)
/*      */           int uvLevel = (pin == 4) ? 3 : ((pin == 8) ? 4 : pin);
/*      */           this.procIsoLevel = this.actIsoLevel = uvLevel;
/*      */           if (this.mTrace.mLevel >= 2) this.mTrace.writeTrace("Isolation pinned to JDBC level " + pin + " (UV level " + uvLevel + ") by pinisolation URL property");
/*      */         } else {
/*      */           if (this.mTrace.mLevel >= 1) this.mTrace.writeTrace("Invalid pinisolation value '" + strPin + "' (expected 0,1,2,4,8) - ignored");
/*      */         }
/*      */       } catch (NumberFormatException numberFormatException) {
/*      */         if (this.mTrace.mLevel >= 1) this.mTrace.writeTrace("Invalid pinisolation value '" + strPin + "' - ignored");
/*      */       }
/*      */     }
/*      */   }
/*      */   // MAXFETCHBUFF / MAXFETCHCOLS (UCI fetch limits) from the connection URL or a
/*      */   // config section. The stock code did Integer.parseInt(str) on whatever arrived,
/*      */   // so a blank value (";maxfetchbuff=", which is what the Lucee admin form sends
/*      */   // for an empty field) or an unfilled "{maxfetchbuff}" placeholder threw
/*      */   // NumberFormatException before the connection was even attempted, failing every
/*      */   // query on that datasource. Blank, non-numeric or non-positive values now keep
/*      */   // the current value (the driver's 8192 / 400 defaults applied just before).
/*      */   private int parseFetchLimit(String paramString1, int paramInt, String paramString2) {
/*      */     String str = paramString1.trim();
/*      */     if (str.length() == 0) return paramInt;
/*      */     try {
/*      */       int i = Integer.parseInt(str);
/*      */       if (i > 0) return i;
/*      */     } catch (NumberFormatException numberFormatException) {}
/*      */     if (this.mTrace.mLevel >= 1) this.mTrace.writeTrace("Invalid " + paramString2 + " value '" + paramString1 + "' - ignored, keeping " + paramInt);
/*      */     return paramInt;
/*      */   }
/*      */   private void loadSSLPars() { String str = this.mProps.getProperty("ssl"); if (str != null) { if (str.equals("true")) { this.sslFlag = true; } else { this.sslFlag = false; }  } else { this.sslFlag = false; }  if (this.sslFlag == true) { this.keystore = this.mProps.getProperty("keystore"); this.keystorePwd = this.mProps.getProperty("keystorePwd"); this.truststore = this.mProps.getProperty("truststore"); this.truststorePwd = this.mProps.getProperty("truststorePwd"); this.cipherSuites = this.mProps.getProperty("cipherSuites"); }  }
/*      */   protected UniJDBCProperties getProperties() { return this.mProps; }
/*      */   private void configByHostname(String paramString) throws SQLException { if (this.mTrace.mLevel >= 5) this.mTrace.writeTrace("UniJDBCConnectionCfg#configByHostname:enter");  if (this.mTrace.mLevel >= 2) this.mTrace.writeTrace(" hostname ='" + paramString + "'");  this.dbmsType = this.mProps.getProperty("dbmstype"); if (this.dbmsType == null) this.dbmsType = "UNIVERSE";  this.network = this.mProps.getProperty("network"); if (this.network == null) this.network = "TCP/IP";  this.service = this.mProps.getProperty("service"); if (this.service == null) if (this.dbmsType.equals("UNIVERSE")) { this.service = "uvserver"; } else { this.service = "udserver"; }   this.hostName = paramString; loadSSLPars(); try { UniJDBCProperties uniJDBCProperties = loadDefaultProperties(GENERICopts); applyCfg(uniJDBCProperties); if (this.dbmsType.equals("UNIVERSE")) { uniJDBCProperties = loadDefaultProperties(UNIVERSEopts); applyCfg(uniJDBCProperties); this.errorMap = loadDefaultProperties(UNIVERSEerrormap); uniJDBCProperties = loadDefaultProperties(UNIVERSE_DefaultNLS); if (uniJDBCProperties != null) applyCfg(uniJDBCProperties);  this.nlson = 1; this.nlslcmode = 1; } else if (this.dbmsType.equals("UNIDATA")) { uniJDBCProperties = loadDefaultProperties(UNIDATAopts); applyCfg(uniJDBCProperties); uniJDBCProperties = loadDefaultProperties(UNIDATA_DefaultNLS); if (uniJDBCProperties != null) applyCfg(uniJDBCProperties);  this.isToUDT = true; this.nlson = 0; this.nlslcmode = 0; this.isNF1 = 1; } else { throw this.mMsgFactory.createException(930019); }  applyCfg(this.mProps); } catch (IOException iOException) { if (this.mTrace.mLevel >= 1) this.mTrace.writeTrace("UniJDBCConnectionCfg#configByHostname:ioe=" + iOException);  throw this.mMsgFactory.createException(930019); }  if (this.mTrace.mLevel >= 5) this.mTrace.writeTrace("UniJDBCConnectionCfg#configByHostname:leave");  } private void configByDataSource(String paramString) throws SQLException { if (this.mTrace.mLevel >= 5) this.mTrace.writeTrace("UniJDBCConnectionCfg#configByDataSource:enter");  if (this.mTrace.mLevel >= 2) this.mTrace.writeTrace(" dataSourceName ='" + paramString + "'");  this.isToUDT = false; try { Vector vector = buildCfgVector(); if (vector.size() == 0) throw this.mMsgFactory.createException(930019);  UniJDBCProperties uniJDBCProperties = loadSectionProperties(vector, "<" + paramString + ">"); applyCfg(uniJDBCProperties); uniJDBCProperties = loadDefaultProperties(GENERICopts); applyCfg(uniJDBCProperties); if (this.dbmsType.equals("UNIVERSE")) { uniJDBCProperties = loadDefaultProperties(UNIVERSEopts); applyCfg(uniJDBCProperties); this.errorMap = loadDefaultProperties(UNIVERSEerrormap); uniJDBCProperties = loadSectionProperties(vector, "[UNIVERSE]"); if (uniJDBCProperties != null) applyCfg(uniJDBCProperties);  } else if (this.dbmsType.equals("UNIDATA")) { uniJDBCProperties = loadDefaultProperties(UNIDATAopts); applyCfg(uniJDBCProperties); uniJDBCProperties = loadSectionProperties(vector, "[UNIDATA]"); if (uniJDBCProperties != null) applyCfg(uniJDBCProperties);  this.isToUDT = true; } else { throw this.mMsgFactory.createException(930019); }  applyCfg(this.mProps); } catch (IOException iOException) { if (this.mTrace.mLevel >= 1) this.mTrace.writeTrace("UniJDBCConnectionCfg#configByDataSource:ioe=" + iOException);  throw this.mMsgFactory.createException(930019); }  if (this.mTrace.mLevel >= 5)
/*  808 */       this.mTrace.writeTrace("UniJDBCConnectionCfg#configByDataSource:leave");  } public static String OPT_MAXCHAR = "MAXCHAR";
/*  809 */   private Vector buildCfgVector() throws IOException { String str1; Vector<String> vector = new Vector(); if (this.mTrace.mLevel >= 2) this.mTrace.writeTrace("mConfigURL:" + this.mConfigURL);  if (this.mConfigURL == null || this.mConfigURL.length() == 0) { String str3 = System.getProperty("file.separator"); String str4 = System.getProperty("user.dir"); if (!str4.startsWith(str3)) str4 = str3 + str4;  str1 = "file:" + str3 + str3 + str4 + str3 + "uci.config"; if (this.mTrace.mLevel >= 2) this.mTrace.writeTrace("Default-configURL:" + str1);  } else { str1 = this.mConfigURL; if (this.mTrace.mLevel >= 2) this.mTrace.writeTrace("Property-configURL:" + str1);  }  URL uRL = new URL(str1); BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRL.openStream())); String str2; while ((str2 = bufferedReader.readLine()) != null) { if (str2.length() > 0) { if (str2.substring(0, 1).equals("*")) continue;  vector.addElement(str2); }  }  return vector; } private UniJDBCProperties loadDefaultProperties(String[] paramArrayOfString) throws IOException { ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(); UniJDBCProperties uniJDBCProperties = null; for (byte b = 0; b < paramArrayOfString.length; b++) { String str = paramArrayOfString[b]; byteArrayOutputStream.write(str.getBytes(), 0, str.length()); str = "\n"; byteArrayOutputStream.write(str.getBytes(), 0, 1); }  ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray()); uniJDBCProperties = new UniJDBCProperties(); uniJDBCProperties.load(byteArrayInputStream); return uniJDBCProperties; } private UniJDBCProperties loadSectionProperties(Vector paramVector, String paramString) throws IOException, SQLException { ByteArrayOutputStream byteArrayOutputStream = null; UniJDBCProperties uniJDBCProperties = null; String str = paramString.substring(0, 1); for (Enumeration<String> enumeration = paramVector.elements(); enumeration.hasMoreElements(); ) { String str1 = enumeration.nextElement(); if (str1.indexOf(paramString) != -1) { byteArrayOutputStream = new ByteArrayOutputStream(); while (enumeration.hasMoreElements()) { str1 = enumeration.nextElement(); if (str1.indexOf(str) == -1) { byteArrayOutputStream.write(str1.getBytes(), 0, str1.length()); str1 = "\n"; byteArrayOutputStream.write(str1.getBytes(), 0, 1); }  }  }  }  if (byteArrayOutputStream != null) { ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray()); uniJDBCProperties = new UniJDBCProperties(); uniJDBCProperties.load(byteArrayInputStream); }  return uniJDBCProperties; } private void applyCfg(UniJDBCProperties paramUniJDBCProperties) throws SQLException { String str = null; str = paramUniJDBCProperties.getProperty(OPT_MAXCHAR); if (str != null) this.maxChar = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_MAXVARCHAR); if (str != null) this.maxVarChar = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_MAXLONGVARCHAR); if (str != null) this.maxLongVarChar = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_SMINTPREC); if (str != null) this.smIntPrec = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_INTPREC); if (str != null) this.intPrec = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_BIGINTPREC); if (str != null) this.bigIntPrec = Integer.parseInt(str);  str = paramUniJDBCProperties.getProperty(OPT_FLOATPREC); if (str != null) this.floatPrec = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_REALPREC); if (str != null) this.realPrec = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_DBLPREC); if (str != null) this.dblPrec = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_DATEPREC); if (str != null) this.datePrec = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_DATEFETCH); if (str != null) this.dateFetch = Short.parseShort(str);  str = paramUniJDBCProperties.getProperty(OPT_MAXFETCHCOLS); if (str != null) this.maxFetchCols = parseFetchLimit(str, this.maxFetchCols, OPT_MAXFETCHCOLS);  str = paramUniJDBCProperties.getProperty(OPT_MAXFETCHBUFF); if (str != null) this.maxFetchBuff = parseFetchLimit(str, this.maxFetchBuff, OPT_MAXFETCHBUFF);  str = paramUniJDBCProperties.getProperty(OPT_DATEFORM); if (str != null) this.dateForm = str;  str = paramUniJDBCProperties.getProperty(OPT_PRECISION); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowPrecision = true; } else { this.knowPrecision = false; }   str = paramUniJDBCProperties.getProperty(OPT_SCALE); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowScale = true; } else { this.knowScale = false; }   str = paramUniJDBCProperties.getProperty(OPT_TXSTART); if (str != null) if (str.equals("NONE")) { this.txStart = null; } else { this.txStart = str; }   str = paramUniJDBCProperties.getProperty(OPT_TXROLL); if (str != null) if (str.equals("NONE")) { this.txRoll = null; } else { this.txRoll = str; }   str = paramUniJDBCProperties.getProperty(OPT_TXCOMMIT); if (str != null) if (str.equals("NONE")) { this.txCommit = null; } else { this.txCommit = str; }   str = paramUniJDBCProperties.getProperty(OPT_NULLABLE); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowNullable = true; } else { this.knowNullable = false; }   str = paramUniJDBCProperties.getProperty(OPT_DSPSIZE); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowDspSize = true; } else { this.knowDspSize = false; }   str = paramUniJDBCProperties.getProperty(OPT_UNSIGNED); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowUnsigned = true; } else { this.knowUnsigned = false; }   str = paramUniJDBCProperties.getProperty(OPT_MONEY); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowMoney = true; } else { this.knowMoney = false; }   str = paramUniJDBCProperties.getProperty(OPT_UPDATE); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowUpdate = true; } else { this.knowUpdate = false; }   str = paramUniJDBCProperties.getProperty(OPT_AUTOINC); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowAutoInc = true; } else { this.knowAutoInc = false; }   str = paramUniJDBCProperties.getProperty(OPT_CASE); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowCase = true; } else { this.knowCase = false; }   str = paramUniJDBCProperties.getProperty(OPT_SEARCH); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowSearch = true; } else { this.knowSearch = false; }   str = paramUniJDBCProperties.getProperty(OPT_TYPENAME); if (str != null) if (str.toUpperCase().equals("YES")) { this.knowTypeName = true; } else { this.knowTypeName = false; }   str = paramUniJDBCProperties.getProperty(OPT_TXBEHAVIOR); if (str != null) if (str.toUpperCase().equals("YES")) { this.txBehavior = true; } else { this.txBehavior = false; }   str = paramUniJDBCProperties.getProperty(OPT_USETGITX); if (str != null) if (str.toUpperCase().equals("YES")) { this.useTgiTx = true; } else { this.useTgiTx = false; }   str = paramUniJDBCProperties.getProperty(OPT_MARKERNAME); if (str != null) if (str.toUpperCase().equals("YES")) { this.markerName = true; } else { this.markerName = false; }   str = paramUniJDBCProperties.getProperty(OPT_DESCB4EXEC); if (str != null) if (str.toUpperCase().equals("YES")) { this.descB4Exec = true; } else { this.descB4Exec = false; }   str = paramUniJDBCProperties.getProperty(OPT_DBMSTYPE); if (str != null) { this.dbmsType = str; if (!this.dbmsType.equals("UNIVERSE") && !this.dbmsType.equals("UNIDATA")) throw this.mMsgFactory.createException(930020);  }  str = paramUniJDBCProperties.getProperty(OPT_NETWTYPE); if (str != null) { if (!str.toUpperCase().equals("TCP/IP")) throw this.mMsgFactory.createException(930018);  this.network = "TCP/IP"; }  str = paramUniJDBCProperties.getProperty(OPT_HOST); if (str != null) this.hostName = str;  str = paramUniJDBCProperties.getProperty(OPT_SERVICE); if (str != null) this.service = str;  str = paramUniJDBCProperties.getProperty(OPT_EODCODE); if (str != null) this.eodCode = Integer.parseInt(str);  str = paramUniJDBCProperties.getProperty(OPT_NLSMAP); if (str != null) { this.NLSMap = str; } else { byte[] arrayOfByte = new byte[1]; ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(arrayOfByte); InputStreamReader inputStreamReader = new InputStreamReader(byteArrayInputStream); this.NLSMap = inputStreamReader.getEncoding(); try { inputStreamReader.close(); byteArrayInputStream.close(); } catch (Exception exception) {} }  str = paramUniJDBCProperties.getProperty(OPT_NLSLOCALE); if (str != null) { this.NLSLCTime = str; this.NLSLCNumeric = str; this.NLSLCCtype = str; this.NLSLCCollate = str; this.NLSLCMonetary = str; } else { Locale locale = Locale.getDefault(); this.NLSLCTime = locale.getCountry(); this.NLSLCNumeric = locale.getCountry(); this.NLSLCCtype = locale.getCountry(); this.NLSLCCollate = locale.getCountry(); this.NLSLCMonetary = locale.getCountry(); }  str = paramUniJDBCProperties.getProperty(OPT_NLSLC_TIME); if (str != null) this.NLSLCTime = str;  str = paramUniJDBCProperties.getProperty(OPT_NLSLC_NUMERIC); if (str != null) this.NLSLCNumeric = str;  str = paramUniJDBCProperties.getProperty(OPT_NLSLC_MONETARY); if (str != null) this.NLSLCMonetary = str;  str = paramUniJDBCProperties.getProperty(OPT_NLSLC_CTYPE); if (str != null) this.NLSLCCtype = str;  str = paramUniJDBCProperties.getProperty(OPT_NLSLC_COLLATE); if (str != null) this.NLSLCCollate = str;  str = paramUniJDBCProperties.getProperty(OPT_ACCOUNT); if (str != null) this.accountPath = str;  str = paramUniJDBCProperties.getProperty(OPT_USERNAME); if (str != null) this.userName = str;  } public static String OPT_MAXVARCHAR = "MAXVARCHAR";
/*  810 */   public static String OPT_SMINTPREC = "SMINTPREC";
/*  811 */   public static String OPT_INTPREC = "INTPREC";
/*  812 */   public static String OPT_FLOATPREC = "FLOATPREC";
/*  813 */   public static String OPT_DBLPREC = "DBLPREC";
/*      */   
/*  815 */   public static String OPT_DBMSTYPE = "DBMSTYPE";
/*  816 */   public static String OPT_DATEFORM = "DATEFORM";
/*      */ 
/*      */   
/*  819 */   public static String OPT_PRECISION = "PRECISION";
/*  820 */   public static String OPT_SCALE = "SCALE";
/*  821 */   public static String OPT_NULLABLE = "NULLABLE";
/*  822 */   public static String OPT_DSPSIZE = "DSPSIZE";
/*  823 */   public static String OPT_UNSIGNED = "UNSIGNED";
/*  824 */   public static String OPT_MONEY = "MONEY";
/*  825 */   public static String OPT_UPDATE = "UPDATE";
/*  826 */   public static String OPT_AUTOINC = "AUTOINC";
/*  827 */   public static String OPT_CASE = "CASE";
/*  828 */   public static String OPT_SEARCH = "SEARCH";
/*  829 */   public static String OPT_TYPENAME = "TYPENAME";
/*  830 */   public static String OPT_MARKERNAME = "MARKERNAME";
/*  831 */   public static String OPT_TXSTART = "TXSTART";
/*  832 */   public static String OPT_TXROLL = "TXROLL";
/*  833 */   public static String OPT_TXCOMMIT = "TXCOMMIT";
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  838 */   public static String OPT_DESCB4EXEC = "DESCB4EXEC";
/*      */   
/*  840 */   public static String OPT_EODCODE = "EODCODE";
/*  841 */   public static String OPT_DATEPREC = "DATEPREC";
/*  842 */   public static String OPT_REALPREC = "REALPREC";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  848 */   public static String OPT_USETGITX = "USETGITX";
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  853 */   public static String OPT_TXBEHAVIOR = "TXBEHAVIOR";
/*      */   
/*  855 */   public static String OPT_DATEFETCH = "DATEFETCH";
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  860 */   public static String OPT_MAXFETCHBUFF = "MAXFETCHBUFF";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  866 */   public static String OPT_MAXFETCHCOLS = "MAXFETCHCOLS";
/*  867 */   public static String OPT_MAXLONGVARCHAR = "MAXLONGVARCHAR";
/*  868 */   public static String OPT_BIGINTPREC = "BIGINTPREC";
/*      */ 
/*      */   
/*  871 */   public static String OPT_NLSMAP = "NLSMAP";
/*  872 */   public static String OPT_NLSLOCALE = "NLSLOCALE";
/*  873 */   public static String OPT_NLSLC_TIME = "NLSLCTIME";
/*  874 */   public static String OPT_NLSLC_NUMERIC = "NLSLCNUMERIC";
/*  875 */   public static String OPT_NLSLC_MONETARY = "NLSLCMONETARY";
/*  876 */   public static String OPT_NLSLC_CTYPE = "NLSLCCTYPE";
/*  877 */   public static String OPT_NLSLC_COLLATE = "NLSLCCOLLATE";
/*      */   
/*  879 */   public static String OPT_ACCOUNT = "ACCOUNT";
/*  880 */   public static String OPT_USERNAME = "USERNAME";
/*      */ 
/*      */ 
/*      */   
/*  884 */   public static String OPT_NETWTYPE = "NETWORK";
/*  885 */   public static String OPT_TCPIP = "TCP/IP";
/*  886 */   public static String OPT_HOST = "HOST";
/*  887 */   public static String OPT_SERVICE = "SERVICE";
/*  888 */   public static String OPT_LAN = "LAN";
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  893 */   public static String LOCALHOSTNAME = "localhost";
/*  894 */   public static String LOCALHOSTADDR = "127.0.0.1";
/*      */   
/*  896 */   private static final String[] GENERICopts = new String[] { "MAXCHAR =255", "MAXVARCHAR =255", "MAXLONGVARCHAR =4096", "SMINTPREC =5", "INTPREC =10", "BIGINTPREC =20", "FLOATPREC =15", "REALPREC =7", "DBLPREC =15", "DATEFORM =D2", "PRECISION =YES", "SCALE =NO", "NULLABLE =NO", "DSPSIZE =NO", "UNSIGNED =NO", "MONEY =NO", "UPDATE =NO", "AUTOINC =NO", "CASE =NO", "SEARCH =NO", "TYPENAME =NO", "MARKERNAME =NO", "TXSTART =NONE", "TXROLL =NONE", "TXCOMMIT =NONE", "TXBEHAVIOR =0", "USETGITX =YES", "DESCB4EXEC =YES", "EODCODE =-1", "DATEPREC =10", "DATEFETCH =10" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  930 */   private static final String[] UNIVERSEopts = new String[] { "MAXFETCHBUFF =8192", "MAXFETCHCOLS =400", "DATEFORM =D-YMD[4,2,2]", "EODCODE =930115", "PRECISION =YES", "SCALE =YES", "NULLABLE =YES", "DSPSIZE =YES", "UNSIGNED =YES", "MONEY =YES", "UPDATE =YES", "AUTOINC =NO", "CASE =YES", "SEARCH =YES", "TXBEHAVIOR =1", "TYPENAME =YES" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  949 */   private static final String[] UNIVERSEerrormap = new String[] { "08001 =930129", "08004 =930133", "08004 =930127", "08004 =930137", "21S01 =950059", "21S02 =950415", "21S02 =950417", "22005 =950043", "22005 =950121", "22005 =950122", "22005 =950169", "22005 =950617", "23000 =923012", "23000 =923013", "23000 =950136", "23000 =950568", "23000 =950645", "40000 =040065", "40000 =909046", "40000 =950604", "40001 =930157", "40001 =950251", "40001 =950259", "40001 =950260", "40001 =950261", "42000 =001397", "42000 =001422", "42000 =001423", "42000 =001424", "42000 =020142", "42000 =036010", "42000 =950072", "42000 =950076", "42000 =950078", "42000 =950131", "42000 =950303", "42000 =950304", "42000 =950305", "42000 =950306", "42000 =950338", "42000 =950343", "42000 =950350", "42000 =950352", "42000 =950361", "42000 =950362", "42000 =950365", "42000 =950391", "42000 =950392", "42000 =950393", "42000 =950394", "42000 =950395", "42000 =950398", "42000 =950405", "42000 =950406", "42000 =950407", "42000 =950408", "42000 =950409", "42000 =950534", "42000 =950538", "42000 =950539", "42000 =950540", "42000 =950541", "42000 =950546", "42000 =950548", "42000 =950563", "42000 =950588", "42000 =950590", "42000 =950607", "42000 =950609", "S0001 =950458", "S0001 =950459", "S0001 =950528", "S0001 =950529", "S0002 =950311", "S0002 =950313", "S0002 =950316", "S0002 =950390", "S0002 =950455", "S0002 =950545", "S0002 =950596", "S0002 =950597", "S0002 =950598", "S0002 =950599", "S0021 =950416", "S0021 =950570", "S0022 =950418", "S0022 =950425", "S0022 =950428", "S0022 =950522", "S0022 =950523", "S1008 =50003", "S0011 =950663", "S0012 =950664", "S0022 =950667", "IA000 =950051" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1047 */   private static final String[] UNIDATAopts = new String[] { "MAXFETCHBUFF =8192", "MAXFETCHCOLS =400", "DATEFORM =D-YMD[4,2,2]", "EODCODE =-1", "PRECISION =YES", "SCALE =YES", "NULLABLE =YES", "DSPSIZE =YES", "UNSIGNED =YES", "MONEY =YES", "UPDATE =YES", "AUTOINC =NO", "CASE =YES", "SEARCH =YES", "TXBEHAVIOR =1", "TYPENAME =YES" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1066 */   private static final String[] UNIDATA_DefaultNLS = new String[] { "NLSMAP =WIN:1252", "NLSLCTIME =WIN:0409", "NLSLCNUMERIC =WIN:0409", "NLSLCMONETARY =WIN:0409", "NLSLCCTYPE =WIN:0409", "NLSLCCOLLATE =WIN:0409" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1075 */   private static final String[] UNIVERSE_DefaultNLS = new String[] { "NLSMAP =WIN:1252", "NLSLCTIME =WIN:0409", "NLSLCNUMERIC =WIN:0409", "NLSLCMONETARY =WIN:0409", "NLSLCCTYPE =WIN:0409", "NLSLCCOLLATE =WIN:0409" };
/*      */
/*      */   // Ported from 5.4.3.1000: accessor used by UniJDBCDATE/TIME/DateTime.toString().
/*      */   public UniJDBCDateFormatter getDateFormatter() {
/*      */     return this.dateFormatter;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCConnectionCfg.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */