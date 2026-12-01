package com.rs.u2.jdbc;

public class UniJDBCTokens {
  public static final int SQL_PARAM_INPUT = 1;
  
  public static final int SQL_PARAM_INPUT_OUTPUT = 2;
  
  public static final int SQL_PARAM_OUTPUT = 4;
  
  public static final int SQL_CHAR = 1;
  
  public static final int SQL_NUMERIC = 2;
  
  public static final int SQL_DECIMAL = 3;
  
  public static final int SQL_INTEGER = 4;
  
  public static final int SQL_SMALLINT = 5;
  
  public static final int SQL_FLOAT = 6;
  
  public static final int SQL_REAL = 7;
  
  public static final int SQL_DOUBLE = 8;
  
  public static final int SQL_DATE = 9;
  
  public static final int SQL_TIME = 10;
  
  public static final int SQL_TIMESTAMP = 11;
  
  public static final int SQL_VARCHAR = 12;
  
  public static final int SQL_STRING = 13;
  
  public static final int SQL_LONGVARCHAR = -1;
  
  public static final int SQL_BINARY = -2;
  
  public static final int SQL_VARBINARY = -3;
  
  public static final int SQL_LONGVARBINARY = -4;
  
  public static final int SQL_BIGINT = -5;
  
  public static final int SQL_TINYINT = -6;
  
  public static final int SQL_BIT = -7;
  
  public static final int SQL_WCHAR = -8;
  
  public static final int SQL_WVARCHAR = -9;
  
  public static final int SQL_WLONGVARCHAR = -10;
  
  public static final int SQL_C_DEFAULT = 99;
  
  public static final int SQL_UV_DEFAULT_PARAMETER = 0;
  
  public static final int SQL_UNDEFINED_TYPE = -9999999;
  
  public static final int SQL_UNDEFINED_SCALE = -1;
  
  public static final int Windows = 0;
  
  public static final int UNIX = 1;
  
  public static final int SQL_OS_UID = 996;
  
  public static final int SQL_OS_PWD = 995;
  
  public static final String UD_UCI_SERVICE = "udserver";
  
  public static final String UV_UCI_SERVICE = "uvserver";
  
  public static final int DEFAULT_TIMEOUT = 0;
  
  public static final int UCI_RPC_VERSION = 4;
  
  public static final int UCI_CLIENT_VERSION = 10;
  
  public static final int UVSRV_ASSOCIATE = 0;
  
  public static final int UVSRV_BIND = 1;
  
  public static final int UVSRV_CANCEL = 2;
  
  public static final int UVSRV_CLOSE = 3;
  
  public static final int UVSRV_COMMIT = 4;
  
  public static final int UVSRV_CONNECT = 5;
  
  public static final int UVSRV_DEFINE = 6;
  
  public static final int UVSRV_DISCONNECT = 7;
  
  public static final int UVSRV_ERRORMESSAGE = 8;
  
  public static final int UVSRV_EXEC = 9;
  
  public static final int UVSRV_FETCH = 10;
  
  public static final int UVSRV_LOGOFF = 11;
  
  public static final int UVSRV_LOGON = 12;
  
  public static final int UVSRV_OPEN = 13;
  
  public static final int UVSRV_ROLLBACK = 14;
  
  public static final int UVSRV_TXBEGIN = 15;
  
  public static final int UVSRV_nDESCRIBE = 16;
  
  public static final int UVSRV_OUTPARAMS = 17;
  
  public static final int UVSRV_CONNECTOPTS = 18;
  
  public static final int UVSRV_GETINFO = 19;
  
  public static final int UVSRV_DEFBINDEXEC = 20;
  
  public static final int UVSRVMAXMESSNO = 20;
  
  public static final int STATE0 = 0;
  
  public static final int STATE1 = 1;
  
  public static final int STATE2 = 2;
  
  public static final int STATE3 = 3;
  
  public static final int STATE4 = 4;
  
  public static final int SQL_ERROR = -1;
  
  public static final int SQL_SUCCESS = 0;
  
  public static final int SQL_SUCCESS_WITH_INFO = 1;
  
  public static final int SQL_NEED_DATA = 99;
  
  public static final int SQL_NO_DATA_FOUND = 100;
  
  public static final int SQL_AUTOCOMMIT = 102;
  
  public static final int SQL_TXN_ISOLATION = 108;
  
  public static final int TX_NO_ISOLATION = 0;
  
  public static final int TX_READ_UNCOMMITTED = 1;
  
  public static final int TX_READ_COMMITTED = 2;
  
  public static final int TX_REPEATABLE_READ = 3;
  
  public static final int TX_SERIALIZABLE = 4;
  
  public static final int TX_CURRENT_ISOLATION = 42;
  
  public static final int SQL_COMMIT = 1;
  
  public static final int SQL_ROLLBACK = 2;
  
  public static final int SQL_BEGIN_TRANSACTION = 3;
  
  public static final int SQL_TXN_READ_UNCOMMITTED = 1;
  
  public static final int SQL_TXN_READ_COMMITTED = 2;
  
  public static final int SQL_TXN_REPEATABLE_READ = 4;
  
  public static final int SQL_TXN_SERIALIZABLE = 8;
  
  public static final int SQL_TXN_VERSIONING = 16;
  
  public static final int SQL_TXN_CURRENT = 42;
  
  public static final int OPTS_EMPTY_NULL = 1;
  
  public static final int OPTS_TX_PRIVATE = 2;
  
  public static final int SQL_MAX_ROWSIZE = 1001;
  
  public static final int SQL_DATA_MODEL = 1002;
  
  public static final int SQL_1NF_MODE_ON = 1;
  
  public static final int SQL_1NF_MODE_OFF = 0;
  
  public static final int SQL_EMPTY_NULL = 1003;
  
  public static final int SQL_EMPTY_NULL_ON = 1;
  
  public static final int SQL_EMPTY_NULL_OFF = 0;
  
  public static final int SQL_TX_PRIVATE = 1004;
  
  public static final int SQL_TX_PRIVATE_ON = 1;
  
  public static final int SQL_TX_PRIVATE_OFF = 0;
  
  public static final int SQL_UVNLS_MAP = 1005;
  
  public static final int SQL_UVNLS_LOCALE = 1006;
  
  public static final int SQL_UVNLS_LC_TIME = 1007;
  
  public static final int SQL_UVNLS_LC_NUMERIC = 1008;
  
  public static final int SQL_UVNLS_LC_MONETARY = 1009;
  
  public static final int SQL_UVNLS_LC_CTYPE = 1010;
  
  public static final int SQL_UVNLS_LC_COLLATE = 1011;
  
  public static final int SQL_UVNLS_LC_ALL = 1012;
  
  public static final int SQL_UVNLS_SQL_NULL = 1013;
  
  public static final int SQL_UVNLS_TEXT_MARK = 1014;
  
  public static final int SQL_UVNLS_SUBVALUE_MARK = 1015;
  
  public static final int SQL_UVNLS_VALUE_MARK = 1016;
  
  public static final int SQL_UVNLS_FIELD_MARK = 1017;
  
  public static final int SQL_UVNLS_ITEM_MARK = 1018;
  
  public static final int SQL_LIC_DEV_SUBKEY = 1019;
  
  public static final int SQL_INTERNAL1 = 1020;
  
  public static final int SQL_INTERNAL2 = 1021;
  
  public static final int SQL_EUROCODE = 1022;
  
  public static final int MAXSUBKEYLEN = 24;
  
  public static final int MINMDILEN = 37;
  
  public static final int SENDDEVINFO = 0;
  
  public static final int DONTSENDDEVINFO = 1;
  
  public static final int UVODBC_CLIENT = 2;
  
  public static final int UDODBC_CLIENT = 4;
  
  public static final int OLEDB_CLIENT = 8;
}


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCTokens.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */