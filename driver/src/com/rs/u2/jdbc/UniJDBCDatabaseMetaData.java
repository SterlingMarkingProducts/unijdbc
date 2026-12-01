/*      */ package com.rs.u2.jdbc;
/*      */ 
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.math.BigDecimal;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Connection;
/*      */ import java.sql.DatabaseMetaData;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.RowIdLifetime;
/*      */ import java.sql.SQLException;
/*      */ import java.util.HashMap;
/*      */ import javax.xml.parsers.DocumentBuilder;
/*      */ import javax.xml.parsers.DocumentBuilderFactory;
/*      */ import org.w3c.dom.Document;
/*      */ import org.w3c.dom.NamedNodeMap;
/*      */ import org.w3c.dom.NodeList;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UniJDBCDatabaseMetaData
/*      */   implements DatabaseMetaData
/*      */ {
/*   62 */   protected static String DRIVER_NAME = "U2 Universe/Unidata JDBC Driver";
/*   63 */   protected static int JDBC_MAJOR_VERSION = 4;
/*   64 */   protected static int JDBC_MINOR_VERSION = 0;
/*   65 */   protected static String SELFDEFINED_KEYWORDS = "UNIVERSE,UNIDATA";
/*      */   
/*      */   private UniJDBCConnection mConnection;
/*      */   
/*      */   private UniJDBCMsgFactory mMsgFactory;
/*      */   
/*      */   private boolean is_unidata;
/*      */   
/*      */   private UniJDBCTrace mTrace;
/*      */   
/*   75 */   private HashMap<String, String> procolsMap = new HashMap<>();
/*      */ 
/*      */   
/*      */   public UniJDBCDatabaseMetaData(UniJDBCConnection paramUniJDBCConnection) {
/*   79 */     this.mConnection = paramUniJDBCConnection;
/*   80 */     this.mMsgFactory = paramUniJDBCConnection.getMsgFactory();
/*   81 */     this.mTrace = paramUniJDBCConnection.getTrace();
/*   82 */     this.is_unidata = !paramUniJDBCConnection.isUniverse();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void notSupport() throws SQLException {
/*   89 */     throw this.mMsgFactory.createException(951007);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean allProceduresAreCallable() throws SQLException {
/*   95 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean allTablesAreSelectable() throws SQLException {
/*  101 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getURL() throws SQLException {
/*  107 */     return this.mConnection.getURL();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUserName() throws SQLException {
/*  114 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isReadOnly() throws SQLException {
/*  120 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean nullsAreSortedHigh() throws SQLException {
/*  126 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean nullsAreSortedLow() throws SQLException {
/*  132 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean nullsAreSortedAtStart() throws SQLException {
/*  138 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean nullsAreSortedAtEnd() throws SQLException {
/*  144 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDatabaseProductName() throws SQLException {
/*  150 */     if (this.is_unidata)
/*  151 */       return "Unidata"; 
/*  152 */     return "Universe";
/*      */   }
/*      */ 
/*      */   
/*  156 */   private static String _DotString = ".";
/*      */ 
/*      */   
/*      */   public String getDatabaseProductVersion() throws SQLException {
/*  160 */     int i = this.mConnection.getServerProductVersion();
/*      */     
/*  162 */     int j = (i & 0xF000) >> 12;
/*  163 */     int k = (i & 0xF00) >> 8;
/*  164 */     int m = (i & 0xF0) >> 4;
/*      */     
/*  166 */     StringBuffer stringBuffer = new StringBuffer();
/*  167 */     stringBuffer.append(j).append(_DotString).append(k).append(_DotString).append(m);
/*      */     
/*  169 */     return stringBuffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDriverName() throws SQLException {
/*  175 */     return DRIVER_NAME;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDriverVersion() throws SQLException {
/*  181 */     return "2.200";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDriverMajorVersion() {
/*  187 */     return 2;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDriverMinorVersion() {
/*  193 */     return 200;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean usesLocalFiles() throws SQLException {
/*  199 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean usesLocalFilePerTable() throws SQLException {
/*  205 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsMixedCaseIdentifiers() throws SQLException {
/*  211 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean storesUpperCaseIdentifiers() throws SQLException {
/*  217 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean storesLowerCaseIdentifiers() throws SQLException {
/*  223 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean storesMixedCaseIdentifiers() throws SQLException {
/*  229 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsMixedCaseQuotedIdentifiers() throws SQLException {
/*  235 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean storesUpperCaseQuotedIdentifiers() throws SQLException {
/*  241 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean storesLowerCaseQuotedIdentifiers() throws SQLException {
/*  247 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean storesMixedCaseQuotedIdentifiers() throws SQLException {
/*  253 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getIdentifierQuoteString() throws SQLException {
/*  259 */     return "\"";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getSQLKeywords() throws SQLException {
/*  269 */     return SELFDEFINED_KEYWORDS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNumericFunctions() throws SQLException {
/*  279 */     return "ABS,ACOS,ASIN,ATAN,COS,INT,ISNULL,LN,MOD,NVL,POWER,REUSE,ROUND,SIGN,SIN,SQRT,TAN,TRUNC";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getStringFunctions() throws SQLException {
/*  285 */     return "LENGTH,TO_NUMBER,ISNULL,NVL,||";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getSystemFunctions() throws SQLException {
/*  294 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTimeDateFunctions() throws SQLException {
/*  302 */     return "ADD_MONTHS,LAST_DAY,NEXT_DAY,DATEADD,MONTH_BETWEEN,DATEDIFF,DATEPART,GETDATE";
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
/*      */   public String getSearchStringEscape() throws SQLException {
/*  314 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getExtraNameCharacters() throws SQLException {
/*  323 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsAlterTableWithAddColumn() throws SQLException {
/*  330 */     if (this.is_unidata)
/*  331 */       return false; 
/*  332 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsAlterTableWithDropColumn() throws SQLException {
/*  338 */     if (this.is_unidata)
/*  339 */       return false; 
/*  340 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsColumnAliasing() throws SQLException {
/*  346 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean nullPlusNonNullIsNull() throws SQLException {
/*  352 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsConvert() throws SQLException {
/*  360 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsConvert(int paramInt1, int paramInt2) throws SQLException {
/*  366 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsTableCorrelationNames() throws SQLException {
/*  374 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsDifferentTableCorrelationNames() throws SQLException {
/*  380 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsExpressionsInOrderBy() throws SQLException {
/*  386 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsOrderByUnrelated() throws SQLException {
/*  392 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsGroupBy() throws SQLException {
/*  398 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsGroupByUnrelated() throws SQLException {
/*  404 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsGroupByBeyondSelect() throws SQLException {
/*  410 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsLikeEscapeClause() throws SQLException {
/*  416 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsMultipleResultSets() throws SQLException {
/*  422 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsMultipleTransactions() throws SQLException {
/*  430 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsNonNullableColumns() throws SQLException {
/*  436 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsMinimumSQLGrammar() throws SQLException {
/*  442 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsCoreSQLGrammar() throws SQLException {
/*  448 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsExtendedSQLGrammar() throws SQLException {
/*  454 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsANSI92EntryLevelSQL() throws SQLException {
/*  460 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsANSI92IntermediateSQL() throws SQLException {
/*  466 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsANSI92FullSQL() throws SQLException {
/*  472 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsIntegrityEnhancementFacility() throws SQLException {
/*  478 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsOuterJoins() throws SQLException {
/*  484 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsFullOuterJoins() throws SQLException {
/*  490 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsLimitedOuterJoins() throws SQLException {
/*  496 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getSchemaTerm() throws SQLException {
/*  504 */     return "SCHEMA";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getProcedureTerm() throws SQLException {
/*  510 */     return "Cataloged-Basic-Program";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCatalogTerm() throws SQLException {
/*  516 */     return "Catalog";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isCatalogAtStart() throws SQLException {
/*  525 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCatalogSeparator() throws SQLException {
/*  533 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSchemasInDataManipulation() throws SQLException {
/*  541 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSchemasInTableDefinitions() throws SQLException {
/*  547 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSchemasInIndexDefinitions() throws SQLException {
/*  553 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSchemasInPrivilegeDefinitions() throws SQLException {
/*  559 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsCatalogsInDataManipulation() throws SQLException {
/*  565 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsCatalogsInProcedureCalls() throws SQLException {
/*  571 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsCatalogsInTableDefinitions() throws SQLException {
/*  577 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsCatalogsInIndexDefinitions() throws SQLException {
/*  583 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsCatalogsInPrivilegeDefinitions() throws SQLException {
/*  589 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsPositionedDelete() throws SQLException {
/*  595 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsPositionedUpdate() throws SQLException {
/*  601 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSelectForUpdate() throws SQLException {
/*  607 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsStoredProcedures() throws SQLException {
/*  613 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSubqueriesInComparisons() throws SQLException {
/*  619 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSubqueriesInExists() throws SQLException {
/*  625 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSubqueriesInIns() throws SQLException {
/*  631 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSubqueriesInQuantifieds() throws SQLException {
/*  637 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsCorrelatedSubqueries() throws SQLException {
/*  643 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsUnion() throws SQLException {
/*  649 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsUnionAll() throws SQLException {
/*  655 */     if (this.is_unidata)
/*  656 */       return false; 
/*  657 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsOpenCursorsAcrossCommit() throws SQLException {
/*  663 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsOpenCursorsAcrossRollback() throws SQLException {
/*  669 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsOpenStatementsAcrossCommit() throws SQLException {
/*  675 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsOpenStatementsAcrossRollback() throws SQLException {
/*  681 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxBinaryLiteralLength() throws SQLException {
/*  690 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxCharLiteralLength() throws SQLException {
/*  696 */     return 1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxColumnNameLength() throws SQLException {
/*  702 */     return 128;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxColumnsInGroupBy() throws SQLException {
/*  708 */     return 9;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxColumnsInIndex() throws SQLException {
/*  716 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxColumnsInOrderBy() throws SQLException {
/*  722 */     return 21;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxColumnsInSelect() throws SQLException {
/*  728 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxColumnsInTable() throws SQLException {
/*  734 */     return 1000;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxConnections() throws SQLException {
/*  740 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxCursorNameLength() throws SQLException {
/*  746 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxIndexLength() throws SQLException {
/*  752 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxSchemaNameLength() throws SQLException {
/*  758 */     return 128;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxProcedureNameLength() throws SQLException {
/*  764 */     return 128;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxCatalogNameLength() throws SQLException {
/*  771 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxRowSize() throws SQLException {
/*  777 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean doesMaxRowSizeIncludeBlobs() throws SQLException {
/*  783 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxStatementLength() throws SQLException {
/*  789 */     return 10000;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxStatements() throws SQLException {
/*  795 */     if (this.is_unidata)
/*  796 */       return 8; 
/*  797 */     return 10;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxTableNameLength() throws SQLException {
/*  803 */     return 48;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxTablesInSelect() throws SQLException {
/*  809 */     return 8;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxUserNameLength() throws SQLException {
/*  815 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDefaultTransactionIsolation() throws SQLException {
/*      */     // Was hardcoded to 2 (TRANSACTION_READ_COMMITTED) -- a lie: the driver itself
/*      */     // initializes UniVerse sessions at isolation 0 (UniJDBCConnectionCfg sets
/*      */     // procIsoLevel = actIsoLevel = 0 for non-UniData). Adobe ColdFusion resets
/*      */     // every pooled connection to this declared default, which silently ran all
/*      */     // CF queries at read-committed: UV then takes read locks during SELECT scans
/*      */     // and aborts ("Unable to continue. Aborting!", server error 1502) whenever
/*      */     // any scanned record is locked by another session -- while Lucee (which
/*      */     // never resets isolation) ran identical SQL fine at level 0. Report the
/*      */     // truthful default instead: java.sql.Connection.TRANSACTION_NONE.
/*  821 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsTransactions() throws SQLException {
/*  827 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsTransactionIsolationLevel() throws SQLException {
/*  833 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsDataDefinitionAndDataManipulationTransactions() throws SQLException {
/*  840 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsDataManipulationTransactionsOnly() throws SQLException {
/*  847 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean dataDefinitionCausesTransactionCommit() throws SQLException {
/*  853 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean dataDefinitionIgnoredInTransactions() throws SQLException {
/*  859 */     return false;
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
/*      */   private ResultSet execute(String paramString) throws SQLException {
/*  873 */     if (this.mConnection == null)
/*  874 */       return null; 
/*  875 */     if (this.mConnection.isClosed()) {
/*  876 */       return null;
/*      */     }
/*      */     
/*  879 */     UniJDBCStatement uniJDBCStatement = (UniJDBCStatement)this.mConnection.createStatement();
/*      */     
/*  881 */     uniJDBCStatement.markInternalStatement(true);
/*      */     
/*  883 */     return uniJDBCStatement.executeQuery(paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getProcedures(String paramString1, String paramString2, String paramString3) throws SQLException {
/*  893 */     ResultSet resultSet = null;
/*      */     
/*  895 */     if (this.mConnection == null)
/*  896 */       return null; 
/*  897 */     if (this.mConnection.isClosed()) {
/*  898 */       return null;
/*      */     }
/*  900 */     callMakeMapFile();
/*      */     
/*  902 */     if (this.is_unidata) {
/*  903 */       resultSet = getUDProcedures(paramString2, paramString3);
/*      */     } else {
/*  905 */       resultSet = getUVProcedures(paramString2, paramString3);
/*  906 */     }  return resultSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void callMakeMapFile() throws SQLException {
/*  914 */     String str = "{call ADONET_MAP()}";
/*  915 */     if (!this.is_unidata)
/*  916 */       str = "{call MAKE.MAP.FILE }"; 
/*  917 */     CallableStatement callableStatement = this.mConnection.prepareCall(str);
/*  918 */     callableStatement.execute();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private ResultSet getUVProcedures(String paramString1, String paramString2) throws SQLException {
/*  924 */     UniJDBCClientResultSet uniJDBCClientResultSet = null;
/*  925 */     boolean bool = false;
/*      */     
/*  927 */     if (paramString1 != null && paramString1.equals("%"))
/*  928 */       paramString1 = ""; 
/*  929 */     if (paramString2 != null && paramString2.equals("%")) {
/*  930 */       paramString2 = "";
/*      */     }
/*  932 */     String str = "SELECT NAME AS PROCNAME,WHO AS PROCSCHEMA,VAR,ARGS AS PARM_COUNT,CONSTANTS FROM &MAP&";
/*  933 */     if (paramString1 != null && paramString1.length() != 0) {
/*  934 */       str = str + " WHERE WHO LIKE '%" + paramString1 + "%' ";
/*  935 */       bool = true;
/*      */     } 
/*  937 */     if (paramString2 != null && paramString2.length() != 0) {
/*  938 */       if (bool) {
/*  939 */         str = str + " AND ";
/*      */       } else {
/*  941 */         str = str + " WHERE ";
/*  942 */       }  str = str + " PROCNAME LIKE '%" + paramString2 + "%' ";
/*      */     } 
/*      */     
/*  945 */     StringBuilder stringBuilder = new StringBuilder();
/*  946 */     stringBuilder.append(" UNION ALL ");
/*  947 */     stringBuilder.append(" SELECT NAME AS PROCNAME, ");
/*  948 */     stringBuilder.append("'");
/*      */     
/*  950 */     stringBuilder.append("'");
/*  951 */     stringBuilder.append(" AS PROCSCHEMA, ");
/*  952 */     stringBuilder.append(" 0 AS VAR, ");
/*  953 */     stringBuilder.append(" 0 AS PARM_COUNT, ");
/*  954 */     stringBuilder.append(" 0 AS CONSTANTS ");
/*  955 */     stringBuilder.append(" FROM VOC WHERE TYPE='V' AND F3='B' AND F4='BN' AND CAT.NAME NOT LIKE '%*%'");
/*  956 */     if (paramString2 != null && paramString2.length() != 0) {
/*  957 */       stringBuilder.append("AND PROCNAME like '%").append(paramString2).append("%'");
/*      */     }
/*      */     
/*  960 */     stringBuilder.append(" ORDER BY 2, 1;");
/*      */ 
/*      */     
/*  963 */     UniJDBCResultSetMetaDataImpl uniJDBCResultSetMetaDataImpl = new UniJDBCResultSetMetaDataImpl(this.mConnection, "com.rs.u2.jdbc.UniJDBCProcType");
/*  964 */     uniJDBCClientResultSet = new UniJDBCClientResultSet(this.mConnection, uniJDBCResultSetMetaDataImpl);
/*      */ 
/*      */     
/*  967 */     ResultSet resultSet = execute(str + stringBuilder.toString());
/*  968 */     while (resultSet.next()) {
/*      */       
/*  970 */       String str1 = resultSet.getString(1);
/*  971 */       String str2 = resultSet.getString(2);
/*  972 */       int i = resultSet.getInt(4);
/*      */       
/*  974 */       this.procolsMap.put(str1, i + "");
/*      */       
/*  976 */       UniJDBCObject[] arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/*  977 */       arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "");
/*  978 */       arrayOfUniJDBCObject[1] = new UniJDBCVARCHAR(this.mConnection, str2);
/*  979 */       arrayOfUniJDBCObject[2] = new UniJDBCVARCHAR(this.mConnection, str1);
/*  980 */       arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/*  981 */       arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/*  982 */       arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/*  983 */       arrayOfUniJDBCObject[6] = new UniJDBCVARCHAR(this.mConnection, "");
/*  984 */       arrayOfUniJDBCObject[7] = new UniJDBCSMALLINT(this.mConnection);
/*  985 */       arrayOfUniJDBCObject[8] = new UniJDBCVARCHAR(this.mConnection, str1);
/*      */     } 
/*  987 */     return uniJDBCClientResultSet;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private ResultSet getUDProcedures(String paramString1, String paramString2) throws SQLException {
/*  993 */     String str1 = "CALL GETXMLSUB(?,?,?,?,?,?)";
/*  994 */     String str2 = "SORT _MAP_ ALL WITH ";
/*  995 */     boolean bool = false;
/*      */     
/*  997 */     if (paramString1 != null && paramString1.equals("%"))
/*  998 */       paramString1 = ""; 
/*  999 */     if (paramString2 != null && paramString2.equals("%")) {
/* 1000 */       paramString2 = "";
/*      */     }
/* 1002 */     if (paramString1 != null && paramString1.length() != 0) {
/* 1003 */       str2 = str2 + "WHO LIKE '..." + paramString1 + "...' ";
/* 1004 */       bool = true;
/*      */     } 
/* 1006 */     if (paramString2 != null && paramString2.length() != 0) {
/* 1007 */       if (bool)
/* 1008 */         str2 = str2 + " AND "; 
/* 1009 */       str2 = str2 + "@ID LIKE '..." + paramString2 + "...' ";
/*      */     } 
/*      */     
/* 1012 */     CallableStatement callableStatement = this.mConnection.prepareCall(str1);
/* 1013 */     callableStatement.registerOutParameter(1, 12);
/* 1014 */     callableStatement.registerOutParameter(2, 12);
/* 1015 */     callableStatement.registerOutParameter(3, 12);
/* 1016 */     callableStatement.registerOutParameter(4, 12);
/* 1017 */     callableStatement.registerOutParameter(5, 12);
/* 1018 */     callableStatement.registerOutParameter(6, 12);
/* 1019 */     callableStatement.setString(1, str2);
/* 1020 */     callableStatement.setString(2, "");
/* 1021 */     callableStatement.setString(3, "");
/* 1022 */     callableStatement.setString(4, "");
/* 1023 */     callableStatement.setString(5, "");
/* 1024 */     callableStatement.setString(6, "");
/* 1025 */     callableStatement.execute();
/*      */     
/* 1027 */     if (!callableStatement.getString(5).equals("0"))
/*      */     {
/* 1029 */       throw this.mMsgFactory.createException(930037, new Object[] { "CALL GETXMLSUB" });
/*      */     }
/*      */     
/* 1032 */     UniJDBCResultSetMetaDataImpl uniJDBCResultSetMetaDataImpl = new UniJDBCResultSetMetaDataImpl(this.mConnection, "com.rs.u2.jdbc.UniJDBCProcType");
/* 1033 */     UniJDBCClientResultSet uniJDBCClientResultSet = new UniJDBCClientResultSet(this.mConnection, uniJDBCResultSetMetaDataImpl);
/*      */ 
/*      */     
/* 1036 */     String str3 = callableStatement.getString(3);
/* 1037 */     DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
/*      */     try {
/* 1039 */       DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
/* 1040 */       Document document = documentBuilder.parse(new ByteArrayInputStream(str3.getBytes()));
/* 1041 */       NodeList nodeList = document.getElementsByTagName("_MAP_");
/* 1042 */       for (int b = 0; b < nodeList.getLength(); b++) {
/* 1043 */         NamedNodeMap namedNodeMap = nodeList.item(b).getAttributes();
/* 1044 */         String str4 = namedNodeMap.getNamedItem("_ID").getNodeValue();
/* 1045 */         String str5 = namedNodeMap.getNamedItem("WHO").getNodeValue();
/* 1046 */         String str6 = namedNodeMap.getNamedItem("ARG").getNodeValue();
/*      */         
/* 1048 */         this.procolsMap.put(str4, str6);
/*      */         
/* 1050 */         UniJDBCObject[] arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1051 */         arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1052 */         arrayOfUniJDBCObject[1] = new UniJDBCVARCHAR(this.mConnection, str5);
/* 1053 */         arrayOfUniJDBCObject[2] = new UniJDBCVARCHAR(this.mConnection, str4);
/* 1054 */         arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1055 */         arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1056 */         arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1057 */         arrayOfUniJDBCObject[6] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1058 */         arrayOfUniJDBCObject[7] = new UniJDBCSMALLINT(this.mConnection);
/* 1059 */         arrayOfUniJDBCObject[8] = new UniJDBCVARCHAR(this.mConnection, str4);
/*      */       } 
/*      */       
/* 1062 */       appendLocalProcedures(uniJDBCClientResultSet, paramString2);
/*      */     }
/* 1064 */     catch (Exception exception) {
/*      */ 
/*      */       
/* 1067 */       throw this.mMsgFactory.createException(930037, new Object[] { "bad xml data" });
/*      */     } 
/*      */ 
/*      */     
/* 1071 */     return uniJDBCClientResultSet;
/*      */   }
/*      */ 
/*      */   
/*      */   private void appendLocalProcedures(UniJDBCClientResultSet paramUniJDBCClientResultSet, String paramString) throws SQLException {
/* 1076 */     String str1 = "CALL GETXMLSUB(?,?,?,?,?,?)";
/* 1077 */     String str2 = "SORT VOC ALL WITH F1='C'";
/*      */     
/* 1079 */     if (paramString != null && paramString.length() > 0) {
/* 1080 */       str2 = str2 + " AND @ID LIKE '..." + paramString + "...'";
/*      */     }
/* 1082 */     CallableStatement callableStatement = this.mConnection.prepareCall(str1);
/* 1083 */     callableStatement.registerOutParameter(1, 12);
/* 1084 */     callableStatement.registerOutParameter(2, 12);
/* 1085 */     callableStatement.registerOutParameter(3, 12);
/* 1086 */     callableStatement.registerOutParameter(4, 12);
/* 1087 */     callableStatement.registerOutParameter(5, 12);
/* 1088 */     callableStatement.registerOutParameter(6, 12);
/* 1089 */     callableStatement.setString(1, str2);
/* 1090 */     callableStatement.setString(2, "");
/* 1091 */     callableStatement.setString(3, "");
/* 1092 */     callableStatement.setString(4, "");
/* 1093 */     callableStatement.setString(5, "");
/* 1094 */     callableStatement.setString(6, "");
/* 1095 */     callableStatement.execute();
/*      */     
/* 1097 */     if (!callableStatement.getString(5).equals("0"))
/*      */     {
/* 1099 */       throw this.mMsgFactory.createException(930037, new Object[] { "CALL GETXMLSUB" });
/*      */     }
/*      */ 
/*      */     
/* 1103 */     String str3 = callableStatement.getString(3);
/* 1104 */     DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
/*      */     try {
/* 1106 */       DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
/* 1107 */       Document document = documentBuilder.parse(new ByteArrayInputStream(str3.getBytes()));
/* 1108 */       NodeList nodeList = document.getElementsByTagName("VOC");
/* 1109 */       for (int b = 0; b < nodeList.getLength(); b++) {
/* 1110 */         NamedNodeMap namedNodeMap = nodeList.item(b).getAttributes();
/* 1111 */         String str4 = namedNodeMap.getNamedItem("_ID").getNodeValue();
/* 1112 */         String str5 = "";
/* 1113 */         this.procolsMap.put(str4, "0");
/*      */         
/* 1115 */         UniJDBCObject[] arrayOfUniJDBCObject = paramUniJDBCClientResultSet.createRow();
/* 1116 */         arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1117 */         arrayOfUniJDBCObject[1] = new UniJDBCVARCHAR(this.mConnection, str5);
/* 1118 */         arrayOfUniJDBCObject[2] = new UniJDBCVARCHAR(this.mConnection, str4);
/* 1119 */         arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1120 */         arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1121 */         arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1122 */         arrayOfUniJDBCObject[6] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1123 */         arrayOfUniJDBCObject[7] = new UniJDBCBaseDecimal(this.mConnection, 5, new BigDecimal("0"));
/* 1124 */         arrayOfUniJDBCObject[8] = new UniJDBCVARCHAR(this.mConnection, str4);
/*      */       } 
/* 1126 */     } catch (Exception exception) {
/*      */ 
/*      */       
/* 1129 */       throw this.mMsgFactory.createException(930037, new Object[] { "bad xml data for local subroutines" });
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getProcedureColumns(String paramString1, String paramString2, String paramString3, String paramString4) throws SQLException {
/* 1139 */     UniJDBCClientResultSet uniJDBCClientResultSet = null;
/* 1140 */     UniJDBCResultSetMetaDataImpl uniJDBCResultSetMetaDataImpl = new UniJDBCResultSetMetaDataImpl(this.mConnection, "com.rs.u2.jdbc.UniJDBCProcCols");
/* 1141 */     uniJDBCClientResultSet = new UniJDBCClientResultSet(this.mConnection, uniJDBCResultSetMetaDataImpl);
/*      */ 
/*      */     
/* 1144 */     if (this.mConnection == null)
/* 1145 */       return null; 
/* 1146 */     if (this.mConnection.isClosed())
/* 1147 */       return null; 
/* 1148 */     if (paramString3 == null || paramString3.length() == 0) {
/* 1149 */       return uniJDBCClientResultSet;
/*      */     }
/* 1151 */     this.procolsMap.clear();
/* 1152 */     ResultSet resultSet = getProcedures(paramString1, paramString2, paramString3);
/* 1153 */     if (resultSet == null) {
/* 1154 */       return null;
/*      */     }
/* 1156 */     while (resultSet.next()) {
/*      */       
/* 1158 */       String str1 = resultSet.getString(2);
/* 1159 */       String str2 = resultSet.getString(3);
/*      */       
/* 1161 */       String str3 = this.procolsMap.get(str2);
/* 1162 */       int i = Integer.parseInt(str3);
/*      */       
/* 1164 */       if (!str2.endsWith("*" + paramString3) && !str2.equals(paramString3)) {
/*      */         continue;
/*      */       }
/* 1167 */       if (paramString4 != null && paramString4.length() > 0) {
/* 1168 */         i = (i != 0) ? 1 : 0;
/*      */       }
/* 1170 */       for (int b = 0; b < i; b++) {
/*      */         
/* 1172 */         UniJDBCObject[] arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1173 */         arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1174 */         arrayOfUniJDBCObject[1] = new UniJDBCVARCHAR(this.mConnection, str1);
/* 1175 */         arrayOfUniJDBCObject[2] = new UniJDBCVARCHAR(this.mConnection, str2);
/* 1176 */         if (paramString4 != null && paramString4.length() > 0) {
/* 1177 */           arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, paramString4);
/*      */         } else {
/* 1179 */           arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "PARAMETER" + (b + 1));
/* 1180 */         }  arrayOfUniJDBCObject[4] = new UniJDBCINTEGER(this.mConnection, 2);
/* 1181 */         arrayOfUniJDBCObject[5] = new UniJDBCINTEGER(this.mConnection, 12);
/* 1182 */         arrayOfUniJDBCObject[6] = new UniJDBCVARCHAR(this.mConnection, "VARCHAR");
/* 1183 */         arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 254);
/* 1184 */         arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 254);
/* 1185 */         arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1186 */         arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1187 */         arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1188 */         arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1189 */         arrayOfUniJDBCObject[13] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1190 */         arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1191 */         arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1192 */         arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 254);
/* 1193 */         arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, b + 1);
/* 1194 */         arrayOfUniJDBCObject[18] = new UniJDBCVARCHAR(this.mConnection, "VARCHAR");
/* 1195 */         if (paramString4 != null && paramString4.length() > 0) {
/* 1196 */           arrayOfUniJDBCObject[19] = new UniJDBCVARCHAR(this.mConnection, paramString4);
/*      */         } else {
/* 1198 */           arrayOfUniJDBCObject[19] = new UniJDBCVARCHAR(this.mConnection, "PARAMETER" + (b + 1));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1203 */     this.procolsMap.clear();
/* 1204 */     return uniJDBCClientResultSet;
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
/*      */   public ResultSet getTables(String paramString1, String paramString2, String paramString3, String[] paramArrayOfString) throws SQLException {
/* 1216 */     String str1 = "";
/* 1217 */     String str2 = "call *HS.OLEDBINFO('TABS', ?, ?, '', ?, '1', '', 0, 1)";
/* 1218 */     StringBuffer stringBuffer = new StringBuffer(512);
/*      */     
/* 1220 */     if (this.mConnection == null)
/* 1221 */       return null; 
/* 1222 */     if (this.mConnection.isClosed()) {
/* 1223 */       return null;
/*      */     }
/*      */     
/* 1226 */     if (this.is_unidata) {
/* 1227 */       if (paramString2 == "%") {
/* 1228 */         paramString2 = null;
/*      */       }
/* 1230 */       stringBuffer.append("SELECT '' TABLE_CAT, TABLE_OWNER TABLE_SCHEM, TABLE_NAME, ");
/* 1231 */       stringBuffer.append("TABLE_TYPE, REMARKS FROM SQLTables ");
/* 1232 */       stringBuffer.append("WHERE 1 = 1 ");
/*      */       
/* 1234 */       if (paramString2 != null) {
/* 1235 */         stringBuffer.append("AND TABLE_OWNER LIKE '").append(paramString2).append("' ");
/*      */       }
/* 1237 */       if (paramString3 != null) {
/* 1238 */         stringBuffer.append(" AND TABLE_NAME like '").append(paramString3).append("' ");
/*      */       }
/* 1240 */       if (paramArrayOfString != null) {
/* 1241 */         stringBuffer.append("AND TABLE_TYPE IN ( ");
/* 1242 */         for (int b = 0; b < paramArrayOfString.length; b++) {
/* 1243 */           if (b != 0) {
/* 1244 */             stringBuffer.append(", ");
/*      */           }
/* 1246 */           stringBuffer.append("'").append(paramArrayOfString[b]).append("'");
/*      */         } 
/* 1248 */         stringBuffer.append(") ");
/*      */       } 
/*      */       
/* 1251 */       stringBuffer.append("ORDER BY 4, 1, 2, 3;");
/*      */       
/* 1253 */       String str = stringBuffer.toString();
/*      */       
/* 1255 */       if (this.mTrace.mLevel > 2) {
/* 1256 */         this.mTrace.writeTrace("UniJDBCDatabaseMetaData#getTable():stmt:'" + str + "'");
/*      */       }
/* 1258 */       ResultSet resultSet = execute(str);
/*      */       
/* 1260 */       fixU2MetaDataIssue_UD(resultSet);
/* 1261 */       return resultSet;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1274 */     if (paramString2 == null) {
/* 1275 */       paramString2 = ".";
/*      */     }
/* 1277 */     else if (paramString2.equals("")) {
/* 1278 */       paramString2 = ".";
/* 1279 */       str2 = "call *HS.OLEDBINFO('TABS', ?, ?, '', ?, '1', '', 0, 3)";
/*      */     } 
/*      */ 
/*      */     
/* 1283 */     if (paramString3 == null) {
/* 1284 */       paramString3 = "";
/*      */     }
/* 1286 */     CallableStatement callableStatement = this.mConnection.prepareCall(str2);
/* 1287 */     ((UniJDBCStatement)callableStatement).markInternalStatement(true);
/*      */     
/* 1289 */     callableStatement.registerOutParameter(1, -1);
/* 1290 */     callableStatement.registerOutParameter(2, -1);
/* 1291 */     callableStatement.registerOutParameter(3, -1);
/*      */     
/* 1293 */     callableStatement.setString(1, paramString2);
/* 1294 */     callableStatement.setString(2, paramString3);
/* 1295 */     if (paramArrayOfString == null) {
/* 1296 */       callableStatement.setString(3, "ALL");
/*      */     } else {
/* 1298 */       for (int b = 0; b < paramArrayOfString.length; b++) {
/* 1299 */         if (b != 0) {
/* 1300 */           str1 = str1 + ", ";
/*      */         }
/* 1302 */         str1 = str1 + paramArrayOfString[b];
/*      */       } 
/* 1304 */       callableStatement.setString(3, str1);
/*      */     } 
/*      */     
/* 1307 */     return callableStatement.executeQuery();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getSchemas() throws SQLException {
/* 1315 */     String str = "call *HS.OLEDBINFO('ACCTS', '', '','','','1','', 0, 1)";
/*      */ 
/*      */ 
/*      */     
/* 1319 */     if (this.is_unidata) {
/*      */       
/* 1321 */       String str1 = "SELECT DISTINCT TABLE_OWNER TABLE_SCHEM FROM SQLTables;";
/*      */       
/* 1323 */       ResultSet resultSet = execute(str1);
/* 1324 */       fixU2MetaDataIssue_UD(resultSet);
/* 1325 */       return resultSet;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1330 */     if (this.mConnection == null)
/* 1331 */       return null; 
/* 1332 */     if (this.mConnection.isClosed()) {
/* 1333 */       return null;
/*      */     }
/* 1335 */     CallableStatement callableStatement = this.mConnection.prepareCall(str);
/* 1336 */     ((UniJDBCStatement)callableStatement).markInternalStatement(true);
/*      */     
/* 1338 */     return callableStatement.executeQuery();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getCatalogs() throws SQLException {
/* 1346 */     throw this.mMsgFactory.createException(930014, new Object[] { "getCatalogs" });
/*      */   }
/*      */ 
/*      */   
/*      */   public ResultSet getTableTypes() throws SQLException {
/* 1351 */     UniJDBCResultSetMetaDataImpl uniJDBCResultSetMetaDataImpl = new UniJDBCResultSetMetaDataImpl(this.mConnection, "com.rs.u2.jdbc.UniJDBCTableType");
/*      */     
/* 1353 */     UniJDBCClientResultSet uniJDBCClientResultSet = new UniJDBCClientResultSet(this.mConnection, uniJDBCResultSetMetaDataImpl);
/*      */ 
/*      */     
/* 1356 */     if (this.is_unidata) {
/* 1357 */       UniJDBCObject[] arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1358 */       arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "TABLE");
/*      */       
/* 1360 */       arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1361 */       arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "VIEW");
/*      */     } else {
/* 1363 */       UniJDBCObject[] arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1364 */       arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "BASE TABLE");
/*      */       
/* 1366 */       arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1367 */       arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "SYSTEM TABLE");
/*      */       
/* 1369 */       arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1370 */       arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "VIEW");
/*      */     } 
/*      */     
/* 1373 */     return uniJDBCClientResultSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getColumns(String paramString1, String paramString2, String paramString3, String paramString4) throws SQLException {
/* 1382 */     String str = "call *HS.OLEDBINFO('COLS', ?, ?, ?, '', '1', '', 0, 1)";
/*      */ 
/*      */     
/* 1385 */     if (this.mConnection == null)
/* 1386 */       return null; 
/* 1387 */     if (this.mConnection.isClosed()) {
/* 1388 */       return null;
/*      */     }
/*      */     
/* 1391 */     if (this.is_unidata) {
/* 1392 */       if (paramString2.compareTo("%") == 0) {
/* 1393 */         paramString2 = null;
/*      */       }
/* 1395 */       String str1 = "SELECT '' TABLE_CAT, TABLE_OWNER TABLE_SCHEM, TABLE_NAME,  COLUMN_NAME, DECODE(DATA_TYPE, '1', '1', '2', '2', '3', '3',  '4', '4', '5', '5', '6', '6', '7', '7', '8', '8', '9', '91',  '10', '92', '11', '93', '12', '12', '99') DATA_TYPE,  TYPE_NAME, LENGTH COLUMN_SIZE,  0 BUFFER_LENGTH, SCALE DECIMAL_DIGITS, RADIX NUM_PREC_RADIX,  NULLABLE, REMARKS, COLUMN_DEFAULT COLUMN_DEF, 0 SQL_DATA_TYPE,  0 SQL_DATETIME_SUB, CHAR_OCTET_LENGTH, COLUMN_POSITION ORDINAL_POSITION,  DECODE(NULLABLE, 0, 'NO', 1, 'YES', '') IS_NULLABLE  FROM SQLColumns  WHERE 1 = 1 ";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1407 */       if (paramString2 != null) {
/* 1408 */         str1 = str1 + " AND TABLE_OWNER LIKE '" + paramString2 + "' ";
/*      */       }
/* 1410 */       if (paramString3 != null) {
/* 1411 */         str1 = str1 + " AND TABLE_NAME LIKE '" + paramString3 + "' ";
/*      */       }
/* 1413 */       if (paramString4 != null) {
/* 1414 */         str1 = str1 + " AND COLUMN_NAME LIKE '" + paramString4 + "' ";
/*      */       }
/* 1416 */       str1 = str1 + " ORDER BY 3, 17;";
/*      */ 
/*      */ 
/*      */       
/* 1420 */       ResultSet resultSet = null;
/*      */       
/*      */       try {
/* 1423 */         resultSet = execute(str1);
/*      */       
/*      */       }
/* 1426 */       catch (Exception exception) {
/*      */ 
/*      */ 
/*      */         
/* 1430 */         String str2 = exception.getMessage();
/* 1431 */         int i = str2.indexOf("COLUMN_DEFAULT is not a field name");
/*      */         
/* 1433 */         if (i == 0) {
/*      */ 
/*      */ 
/*      */           
/* 1437 */           str1 = stringUtil.replace(str1, "COLUMN_DEFAULT COLUMN_DEF", "'' COLUMN_DEF");
/* 1438 */           str1 = stringUtil.replace(str1, "CHAR_OCTET_LENGTH", "0 CHAR_OCTET_LENGTH");
/* 1439 */           str1 = stringUtil.replace(str1, "COLUMN_POSITION ORDINAL_POSITION", "0 ORDINAL_POSITION");
/*      */           
/* 1441 */           resultSet = execute(str1);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1447 */       fixU2MetaDataIssue_UD(resultSet);
/* 1448 */       return resultSet;
/*      */     } 
/*      */ 
/*      */     
/* 1452 */     if (paramString2 == null) {
/* 1453 */       paramString2 = "";
/*      */     }
/* 1455 */     else if (paramString2.isEmpty()) {
/* 1456 */       paramString2 = ".";
/*      */     } 
/*      */     
/* 1459 */     if (paramString3 == null) {
/* 1460 */       paramString3 = "";
/*      */     }
/* 1462 */     if (paramString4 == null) {
/* 1463 */       paramString4 = "";
/*      */     }
/* 1465 */     CallableStatement callableStatement = this.mConnection.prepareCall(str);
/* 1466 */     ((UniJDBCStatement)callableStatement).markInternalStatement(true);
/*      */     
/* 1468 */     callableStatement.registerOutParameter(1, -1);
/* 1469 */     callableStatement.registerOutParameter(2, -1);
/* 1470 */     callableStatement.registerOutParameter(3, -1);
/*      */     
/* 1472 */     callableStatement.setString(1, paramString2);
/* 1473 */     callableStatement.setString(2, paramString3);
/* 1474 */     callableStatement.setString(3, paramString4);
/*      */     
/* 1476 */     return callableStatement.executeQuery();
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
/*      */   public ResultSet getColumnPrivileges(String paramString1, String paramString2, String paramString3, String paramString4) throws SQLException {
/* 1488 */     throw this.mMsgFactory.createException(930014, new Object[] { "getColumnPrivileges" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getTablePrivileges(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 1497 */     throw this.mMsgFactory.createException(930014, new Object[] { "getTablePrivileges" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getBestRowIdentifier(String paramString1, String paramString2, String paramString3, int paramInt, boolean paramBoolean) throws SQLException {
/* 1508 */     throw this.mMsgFactory.createException(930014, new Object[] { "getBestRowIdentifier" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getVersionColumns(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 1517 */     throw this.mMsgFactory.createException(930014, new Object[] { "getVersionColumns" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getPrimaryKeys(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 1526 */     String str = "call *HS.OLEDBINFO('KEYS', ?, ?, '', '', '1', '', 0, 1)";
/*      */ 
/*      */     
/* 1529 */     if (this.mConnection == null)
/* 1530 */       return null; 
/* 1531 */     if (this.mConnection.isClosed()) {
/* 1532 */       return null;
/*      */     }
/*      */     
/* 1535 */     if (this.is_unidata) {
/* 1536 */       if (paramString2.compareTo("%") == 0) {
/* 1537 */         paramString2 = null;
/*      */       }
/* 1539 */       String str1 = "SELECT '' TABLE_CAT, TABLE_OWNER TABLE_SCHEM, TABLE_NAME,  COLUMN_NAME, KEY_SEQ, '' PK_NAME  FROM SQLSpecialColumns  WHERE 1 = 1 ";
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1544 */       if (paramString2 != null) {
/* 1545 */         str1 = str1 + " AND TABLE_OWNER LIKE '" + paramString2 + "' ";
/*      */       }
/* 1547 */       if (paramString3 != null) {
/* 1548 */         str1 = str1 + " AND TABLE_NAME LIKE '" + paramString3 + "' ";
/*      */       }
/* 1550 */       str1 = str1 + " ORDER BY TABLE_NAME, KEY_SEQ;";
/*      */ 
/*      */       
/* 1553 */       ResultSet resultSet = execute(str1);
/*      */       
/* 1555 */       fixU2MetaDataIssue_UD(resultSet);
/* 1556 */       return resultSet;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1562 */     if (paramString2 == null) {
/* 1563 */       paramString2 = "";
/*      */     }
/* 1565 */     else if (paramString2.isEmpty()) {
/* 1566 */       paramString2 = ".";
/*      */     } 
/*      */     
/* 1569 */     if (paramString3 == null) {
/* 1570 */       paramString3 = "";
/*      */     }
/* 1572 */     CallableStatement callableStatement = this.mConnection.prepareCall(str);
/* 1573 */     ((UniJDBCStatement)callableStatement).markInternalStatement(true);
/*      */     
/* 1575 */     callableStatement.registerOutParameter(1, -1);
/* 1576 */     callableStatement.registerOutParameter(2, -1);
/*      */     
/* 1578 */     callableStatement.setString(1, paramString2);
/* 1579 */     callableStatement.setString(2, paramString3);
/*      */     
/* 1581 */     return callableStatement.executeQuery();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getImportedKeys(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 1592 */     throw this.mMsgFactory.createException(930014, new Object[] { "getImportedKeys" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getExportedKeys(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 1601 */     throw this.mMsgFactory.createException(930014, new Object[] { "getExportedKeys" });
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
/*      */   public ResultSet getCrossReference(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) throws SQLException {
/* 1613 */     throw this.mMsgFactory.createException(930014, new Object[] { "getCrossReferences" });
/*      */   }
/*      */ 
/*      */   
/*      */   public ResultSet getTypeInfo() throws SQLException {
/* 1618 */     UniJDBCResultSetMetaDataImpl uniJDBCResultSetMetaDataImpl = new UniJDBCResultSetMetaDataImpl(this.mConnection, "com.rs.u2.jdbc.UniJDBCTypeInfo");
/*      */     
/* 1620 */     UniJDBCClientResultSet uniJDBCClientResultSet = new UniJDBCClientResultSet(this.mConnection, uniJDBCResultSetMetaDataImpl);
/*      */ 
/*      */ 
/*      */     
/* 1624 */     UniJDBCObject[] arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1625 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "DATE");
/* 1626 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 91);
/* 1627 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 10);
/* 1628 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1629 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1630 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1631 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1632 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1633 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1634 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1635 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1636 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1637 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "DATE");
/* 1638 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1639 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1640 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1641 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1642 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1645 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1646 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "CHAR");
/* 1647 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1648 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 254);
/* 1649 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "'");
/* 1650 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "'");
/* 1651 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1652 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1653 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1654 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1655 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1656 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1657 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1658 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "CHAR");
/* 1659 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1660 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1661 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1662 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1663 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1666 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1667 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "SMALLINT");
/* 1668 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 5);
/* 1669 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 5);
/* 1670 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1671 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1672 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1673 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1674 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1675 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1676 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1677 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1678 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1679 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "SMALLINT");
/* 1680 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1681 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1682 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1683 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1684 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1687 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1688 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "INTEGER");
/* 1689 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 4);
/* 1690 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 10);
/* 1691 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1692 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1693 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1694 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1695 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1696 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1697 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1698 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1699 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1700 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "INTEGER");
/* 1701 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1702 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1703 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1704 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1705 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1708 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1709 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "FLOAT");
/* 1710 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 6);
/* 1711 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 15);
/* 1712 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1713 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1714 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1715 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1716 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1717 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1718 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1719 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1720 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1721 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "FLOAT");
/* 1722 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1723 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 18);
/* 1724 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1725 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1726 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1729 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1730 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "DOUBLE PRECISION");
/* 1731 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 8);
/* 1732 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 15);
/* 1733 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1734 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1735 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1736 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1737 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1738 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1739 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1740 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1741 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1742 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "DOUBLE PRECISION");
/* 1743 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1744 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 9);
/* 1745 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1746 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1747 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1750 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1751 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "DECIMAL");
/* 1752 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1753 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 15);
/* 1754 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1755 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1756 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1757 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1758 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1759 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1760 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1761 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1762 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1763 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "DECIMAL");
/* 1764 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1765 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 9);
/* 1766 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1767 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1768 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1771 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1772 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "NUMERIC");
/* 1773 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 2);
/* 1774 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 15);
/* 1775 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1776 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1777 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1778 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1779 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1780 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1781 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1782 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1783 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1784 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "NUMERIC");
/* 1785 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1786 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 9);
/* 1787 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1788 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1789 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1792 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1793 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "TIME");
/* 1794 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 92);
/* 1795 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 8);
/* 1796 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1797 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1798 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1799 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1800 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1801 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1802 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1803 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1804 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1805 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "TIME");
/* 1806 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1807 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1808 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1809 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1810 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */ 
/*      */     
/* 1813 */     arrayOfUniJDBCObject = uniJDBCClientResultSet.createRow();
/* 1814 */     arrayOfUniJDBCObject[0] = new UniJDBCVARCHAR(this.mConnection, "VARCHAR");
/* 1815 */     arrayOfUniJDBCObject[1] = new UniJDBCINTEGER(this.mConnection, 12);
/* 1816 */     arrayOfUniJDBCObject[2] = new UniJDBCINTEGER(this.mConnection, 256);
/* 1817 */     arrayOfUniJDBCObject[3] = new UniJDBCVARCHAR(this.mConnection, "'");
/* 1818 */     arrayOfUniJDBCObject[4] = new UniJDBCVARCHAR(this.mConnection, "'");
/* 1819 */     arrayOfUniJDBCObject[5] = new UniJDBCVARCHAR(this.mConnection, "");
/* 1820 */     arrayOfUniJDBCObject[6] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1821 */     arrayOfUniJDBCObject[7] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1822 */     arrayOfUniJDBCObject[8] = new UniJDBCINTEGER(this.mConnection, 3);
/* 1823 */     arrayOfUniJDBCObject[9] = new UniJDBCINTEGER(this.mConnection, 1);
/* 1824 */     arrayOfUniJDBCObject[10] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1825 */     arrayOfUniJDBCObject[11] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1826 */     arrayOfUniJDBCObject[12] = new UniJDBCVARCHAR(this.mConnection, "VARCHAR");
/* 1827 */     arrayOfUniJDBCObject[13] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1828 */     arrayOfUniJDBCObject[14] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1829 */     arrayOfUniJDBCObject[15] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1830 */     arrayOfUniJDBCObject[16] = new UniJDBCINTEGER(this.mConnection, 0);
/* 1831 */     arrayOfUniJDBCObject[17] = new UniJDBCINTEGER(this.mConnection, 0);
/*      */     
/* 1833 */     return uniJDBCClientResultSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getIndexInfo(String paramString1, String paramString2, String paramString3, boolean paramBoolean1, boolean paramBoolean2) throws SQLException {
/* 1844 */     throw this.mMsgFactory.createException(930014, new Object[] { "getIndexInfo" });
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean supportsResultSetType(int paramInt) throws SQLException {
/* 1849 */     if (paramInt == 1003 || paramInt == 1004) {
/* 1850 */       return true;
/*      */     }
/* 1852 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsResultSetConcurrency(int paramInt1, int paramInt2) throws SQLException {
/* 1858 */     if (paramInt1 == 1004 && paramInt2 == 1007) {
/* 1859 */       return true;
/*      */     }
/* 1861 */     return false;
/*      */   }
/*      */   
/*      */   public boolean ownUpdatesAreVisible(int paramInt) throws SQLException {
/* 1865 */     return false;
/*      */   }
/*      */   
/*      */   public boolean ownDeletesAreVisible(int paramInt) throws SQLException {
/* 1869 */     return false;
/*      */   }
/*      */   
/*      */   public boolean ownInsertsAreVisible(int paramInt) throws SQLException {
/* 1873 */     return false;
/*      */   }
/*      */   
/*      */   public boolean othersDeletesAreVisible(int paramInt) throws SQLException {
/* 1877 */     return false;
/*      */   }
/*      */   
/*      */   public boolean othersInsertsAreVisible(int paramInt) throws SQLException {
/* 1881 */     return false;
/*      */   }
/*      */   
/*      */   public boolean updatesAreDetected(int paramInt) throws SQLException {
/* 1885 */     return false;
/*      */   }
/*      */   
/*      */   public boolean deletesAreDetected(int paramInt) throws SQLException {
/* 1889 */     return false;
/*      */   }
/*      */   
/*      */   public boolean insertsAreDetected(int paramInt) throws SQLException {
/* 1893 */     return false;
/*      */   }
/*      */   
/*      */   public boolean supportsBatchUpdates() throws SQLException {
/* 1897 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getUDTs(String paramString1, String paramString2, String paramString3, int[] paramArrayOfint) throws SQLException {
/* 1907 */     throw this.mMsgFactory.createException(930014, new Object[] { "getUDTs" });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Connection getConnection() throws SQLException {
/* 1913 */     return this.mConnection;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean othersUpdatesAreVisible(int paramInt) throws SQLException {
/* 1918 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean supportsTransactionIsolationLevel(int paramInt) throws SQLException {
/*      */     // Was hardcoded false for every level, contradicting both the no-arg
/*      */     // supportsTransactionIsolationLevel() (true) and setTransactionIsolation(),
/*      */     // which accepts exactly these five values (see UniJDBCProtocolU2Impl.setIsoLevel).
/*      */     switch (paramInt) {
/*      */       case 0:  // TRANSACTION_NONE
/*      */       case 1:  // TRANSACTION_READ_UNCOMMITTED
/*      */       case 2:  // TRANSACTION_READ_COMMITTED
/*      */       case 4:  // TRANSACTION_REPEATABLE_READ
/*      */       case 8:  // TRANSACTION_SERIALIZABLE
/* 1923 */         return true;
/*      */     }
/*      */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean supportsSchemasInProcedureCalls() {
/* 1928 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void fixU2MetaDataIssue_UD(ResultSet paramResultSet) throws SQLException {
/* 1938 */     UniJDBCResultSetMetaDataImpl uniJDBCResultSetMetaDataImpl = (UniJDBCResultSetMetaDataImpl)paramResultSet.getMetaData();
/* 1939 */     if (uniJDBCResultSetMetaDataImpl != null) {
/*      */       
/* 1941 */       Object[] arrayOfObject = uniJDBCResultSetMetaDataImpl.GetColumnList();
/* 1942 */       if (arrayOfObject != null) {
/*      */         
/* 1944 */         int i = arrayOfObject.length;
/* 1945 */         for (int b = 0; b < i; b++) {
/*      */           
/* 1947 */           UniJDBCColumnDesc uniJDBCColumnDesc = (UniJDBCColumnDesc)arrayOfObject[b];
/* 1948 */           uniJDBCColumnDesc.name = uniJDBCColumnDesc.label;
/* 1949 */           uniJDBCColumnDesc.nameLen = uniJDBCColumnDesc.labelLen;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isWrapperFor(Class<?> paramClass) throws SQLException {
/* 1961 */     return paramClass.isAssignableFrom(getClass());
/*      */   }
/*      */ 
/*      */   
/*      */   public <T> T unwrap(Class<T> paramClass) throws SQLException {
/* 1966 */     if (paramClass.isAssignableFrom(getClass()))
/*      */     {
/* 1968 */       return (T)this;
/*      */     }
/* 1970 */     throw new SQLException("Cannot unwrap to " + paramClass.getName());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getAttributes(String paramString1, String paramString2, String paramString3, String paramString4) throws SQLException {
/* 1978 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getClientInfoProperties() throws SQLException {
/* 1984 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDatabaseMajorVersion() throws SQLException {
/* 1990 */     int i = this.mConnection.getServerProductVersion();
/* 1991 */     return (i & 0xF000) >> 12;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDatabaseMinorVersion() throws SQLException {
/* 1998 */     int i = this.mConnection.getServerProductVersion();
/* 1999 */     return (i & 0xF00) >> 8;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getFunctionColumns(String paramString1, String paramString2, String paramString3, String paramString4) throws SQLException {
/* 2009 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getFunctions(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 2016 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getJDBCMajorVersion() throws SQLException {
/* 2021 */     return JDBC_MAJOR_VERSION;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getJDBCMinorVersion() throws SQLException {
/* 2026 */     return JDBC_MINOR_VERSION;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getResultSetHoldability() throws SQLException {
/* 2032 */     return 1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public RowIdLifetime getRowIdLifetime() throws SQLException {
/* 2038 */     return RowIdLifetime.ROWID_VALID_TRANSACTION;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getSQLStateType() throws SQLException {
/* 2045 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getSchemas(String paramString1, String paramString2) throws SQLException {
/* 2052 */     return getSchemas();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getSuperTables(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 2059 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getSuperTypes(String paramString1, String paramString2, String paramString3) throws SQLException {
/* 2066 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean locatorsUpdateCopy() throws SQLException {
/* 2072 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsGetGeneratedKeys() throws SQLException {
/* 2078 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsMultipleOpenResults() throws SQLException {
/* 2084 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsNamedParameters() throws SQLException {
/* 2090 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsResultSetHoldability(int paramInt) throws SQLException {
/* 2097 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsSavepoints() throws SQLException {
/* 2103 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsStatementPooling() throws SQLException {
/* 2109 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean supportsStoredFunctionsUsingCallSyntax() throws SQLException {
/* 2115 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean autoCommitFailureClosesAllResultSets() throws SQLException {
/* 2121 */     notSupport();
/* 2122 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean generatedKeyAlwaysReturned() throws SQLException {
/* 2128 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultSet getPseudoColumns(String paramString1, String paramString2, String paramString3, String paramString4) throws SQLException {
/* 2134 */     return null;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCDatabaseMetaData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */