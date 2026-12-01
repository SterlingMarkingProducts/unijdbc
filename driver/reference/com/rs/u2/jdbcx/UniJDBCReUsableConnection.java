package com.rs.u2.jdbcx;

import java.sql.SQLException;

public interface UniJDBCReUsableConnection {
  void close() throws SQLException;
  
  void hardClose() throws SQLException;
  
  boolean IsSocketAlive();
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCReUsableConnection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */