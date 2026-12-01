package com.rs.u2.jdbc;

import java.sql.ResultSet;

public interface UniJDBCResultSet extends ResultSet {
  UniJDBCStatement getUniJDBCStatement();
  
  void reset();
  
  void markClosed();
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCResultSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */