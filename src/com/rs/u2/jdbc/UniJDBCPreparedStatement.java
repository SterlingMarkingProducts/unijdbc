package com.rs.u2.jdbc;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public interface UniJDBCPreparedStatement extends UniJDBCStatement, PreparedStatement {
  void setInput(int paramInt, UniJDBCObject paramUniJDBCObject) throws SQLException;
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCPreparedStatement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */