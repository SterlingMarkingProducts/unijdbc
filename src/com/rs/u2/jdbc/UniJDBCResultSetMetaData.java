package com.rs.u2.jdbc;

import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public interface UniJDBCResultSetMetaData extends ResultSetMetaData {
  UniJDBCColumnDesc getColumnInfo(int paramInt) throws SQLException;
  
  UniJDBCColumnDesc getColumnInfo(String paramString) throws SQLException;
  
  int getColumnIndex(String paramString) throws SQLException;
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCResultSetMetaData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */