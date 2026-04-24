package com.rs.u2.jdbc;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.Vector;

public interface UniJDBCCallableStatement extends UniJDBCPreparedStatement, CallableStatement {
  void UniRegisterOutParameter(int paramInt1, int paramInt2) throws SQLException;
  
  void UniRegisterOutParameter(int paramInt1, int paramInt2, String paramString) throws SQLException;
  
  void UniRegisterOutParameter(int paramInt1, int paramInt2, int paramInt3) throws SQLException;
  
  boolean hasOutParameter();
  
  Vector getOutParameters();
  
  void UniSetNull(int paramInt1, int paramInt2) throws SQLException;
  
  void UniSetNull(int paramInt1, int paramInt2, String paramString) throws SQLException;
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCCallableStatement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */