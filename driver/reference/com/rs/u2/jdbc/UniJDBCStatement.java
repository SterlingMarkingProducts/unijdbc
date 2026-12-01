package com.rs.u2.jdbc;

import java.sql.SQLException;
import java.sql.Statement;

public interface UniJDBCStatement extends Statement {
  public static final int STATEMENT = 0;
  
  public static final int PREPAREDSTATEMENT = 1;
  
  public static final int CALLABLESTATEMENT = 2;
  
  public static final int STMTTYPE_CALL = 1;
  
  public static final int STMTTYPE_SELECT = 2;
  
  public static final int STMTTYPE_DATAM = 3;
  
  String getCommandString();
  
  UniJDBCConnection getUniJDBCConnection();
  
  void markInternalStatement(boolean paramBoolean);
  
  boolean isInternalStatement();
  
  UniJDBCProtocol getUniJDBCProtocol();
  
  int getqmarks();
  
  void setqmarks(int paramInt);
  
  int getStatementType();
  
  String getCursorName();
  
  boolean isCursorOpen();
  
  void closeCursor() throws SQLException;
  
  void setRSType(int paramInt);
  
  int getRSType();
  
  void setRSConcurrency(int paramInt);
  
  int getRSConcurrency();
  
  boolean isUseUd72ColumnLabel();
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCStatement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */