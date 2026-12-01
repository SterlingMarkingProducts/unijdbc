package com.rs.u2.jdbc;

import java.sql.SQLException;
import java.sql.SQLWarning;

public interface UniJDBCProtocol {
  public static final int CONNECT_MODE_NEW = 0;
  
  public static final int CONNECT_MODE_REUSE = 1;
  
  public static final int CONNECT_MODE_KEEPRPC = 2;
  
  public static final int CONNECT_MODE_RECONNECT = 3;
  
  public static final int MODE_BEFORE_FIRST = 0;
  
  public static final int MODE_FIRST = 1;
  
  public static final int MODE_LAST = 2;
  
  public static final int MODE_AFTER_LAST = 3;
  
  public static final int MODE_NEXT = 4;
  
  public static final int MODE_PREVIOUS = 5;
  
  public static final int MODE_RELATIVE = 6;
  
  public static final int MODE_ABSOLUTE = 7;
  
  void executeOpenDatabase(UniJDBCProperties paramUniJDBCProperties) throws SQLException;
  
  void executeReopenDatabase(UniJDBCProperties paramUniJDBCProperties, int paramInt) throws SQLException;
  
  UniJDBCResultSetMetaData getResultSetMetaData();
  
  void clearWarnings();
  
  SQLWarning getWarnings();
  
  UniJDBCProtocol duplicate() throws SQLException;
  
  int getStatementType();
  
  UniJDBCParaMarker[] getParameters() throws SQLException;
  
  boolean getAutoCommit() throws SQLException;
  
  void setAutoCommit(boolean paramBoolean) throws SQLException;
  
  int getIsoLevel() throws SQLException;
  
  void setIsoLevel(int paramInt) throws SQLException;
  
  void executeCommit() throws SQLException;
  
  void executeRollback() throws SQLException;
  
  void executeCloseDatabase() throws SQLException;
  
  void executePrepare(UniJDBCStatement paramUniJDBCStatement) throws SQLException;
  
  void executeStatementQuery(UniJDBCStatement paramUniJDBCStatement) throws SQLException;
  
  boolean IsSocketAlive();
  
  int getUpdateCount() throws SQLException;
  
  void executeCancel() throws SQLException;
  
  boolean nextRow() throws SQLException;
  
  UniJDBCObject getColumnValue(int paramInt) throws SQLException;
  
  int getColumnIndex(String paramString) throws SQLException;
  
  void executeClose(UniJDBCStatement paramUniJDBCStatement) throws SQLException;
  
  void reexecuteCursor() throws SQLException;
  
  UniJDBCFetchBuffer fetchNextBuffer() throws SQLException;
  
  boolean moveRow(int paramInt1, int paramInt2) throws SQLException;
  
  int getCurrentRow() throws SQLException;
  
  boolean testRowPosition(int paramInt) throws SQLException;
  
  void setRowData(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, int paramInt);
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCProtocol.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */