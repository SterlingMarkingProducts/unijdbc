/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.SQLException;
/*     */ import java.util.MissingResourceException;
/*     */ import java.util.ResourceBundle;
/*     */ import java.util.StringTokenizer;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCResultSetMetaDataImpl
/*     */   implements UniJDBCResultSetMetaData
/*     */ {
/*     */   private Vector mColumnList;
/*     */   private int mNumberOfColumns;
/*     */   private boolean mUseUd72ColumnLabel;
/*     */   private UniJDBCConnection mConnection;
/*     */   private UniJDBCMsgFactory mMsgFactory;
/*     */   private UniJDBCObjectBuilder mObjectBuilder;
/*     */   
/*     */   public UniJDBCResultSetMetaDataImpl(UniJDBCConnection paramUniJDBCConnection, Vector paramVector) {
/*  46 */     this.mConnection = paramUniJDBCConnection;
/*  47 */     this.mMsgFactory = paramUniJDBCConnection.getMsgFactory();
/*  48 */     this.mObjectBuilder = paramUniJDBCConnection.getObjectBuilder();
/*  49 */     this.mUseUd72ColumnLabel = paramUniJDBCConnection.isUseUd72ColumnLabel();
/*     */     
/*  51 */     this.mColumnList = paramVector;
/*  52 */     this.mNumberOfColumns = paramVector.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCResultSetMetaDataImpl(UniJDBCConnection paramUniJDBCConnection, String paramString) throws SQLException {
/*  61 */     this.mConnection = paramUniJDBCConnection;
/*  62 */     this.mMsgFactory = paramUniJDBCConnection.getMsgFactory();
/*  63 */     this.mObjectBuilder = paramUniJDBCConnection.getObjectBuilder();
/*     */     try {
/*  65 */       ResourceBundle resourceBundle = ResourceBundle.getBundle(paramString);
/*     */       
/*  67 */       loadColumns(resourceBundle);
/*     */     }
/*  69 */     catch (MissingResourceException missingResourceException) {
/*     */       
/*  71 */       throw this.mMsgFactory.createException(951072, new Object[] { paramString });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadColumns(ResourceBundle paramResourceBundle) throws SQLException {
/*  78 */     Vector<UniJDBCColumnDesc> vector = new Vector();
/*     */     
/*     */     try {
/*  81 */       String str = paramResourceBundle.getString("columns");
/*     */       
/*  83 */       StringTokenizer stringTokenizer = new StringTokenizer(str, ", ;");
/*     */       
/*  85 */       while (stringTokenizer.hasMoreTokens()) {
/*  86 */         String str1 = stringTokenizer.nextToken();
/*     */         
/*  88 */         UniJDBCColumnDesc uniJDBCColumnDesc = new UniJDBCColumnDesc(paramResourceBundle, str1);
/*  89 */         vector.addElement(uniJDBCColumnDesc);
/*     */       }
/*     */     
/*  92 */     } catch (MissingResourceException missingResourceException) {
/*     */       
/*  94 */       throw this.mMsgFactory.createException(951073);
/*     */     } 
/*     */     
/*  97 */     this.mColumnList = vector;
/*  98 */     this.mNumberOfColumns = vector.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCColumnDesc getColumnInfo(int paramInt) throws SQLException {
/* 107 */     if (paramInt < 1 || paramInt > this.mNumberOfColumns)
/*     */     {
/* 109 */       throw this.mMsgFactory.createException(951054, new Object[] { new Integer(paramInt) });
/*     */     }
/* 111 */     return this.mColumnList.elementAt(paramInt - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCColumnDesc getColumnInfo(String paramString) throws SQLException {
/* 120 */     for (byte b = 0; b < this.mNumberOfColumns; b++) {
/* 121 */       UniJDBCColumnDesc uniJDBCColumnDesc = this.mColumnList.elementAt(b);
/* 122 */       if (uniJDBCColumnDesc.name.equals(paramString)) {
/* 123 */         return uniJDBCColumnDesc;
/*     */       }
/*     */     } 
/*     */     
/* 127 */     throw this.mMsgFactory.createException(951055, new Object[] { paramString });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getColumnIndex(String paramString) throws SQLException {
/* 136 */     for (byte b = 0; b < this.mNumberOfColumns; b++) {
/* 137 */       UniJDBCColumnDesc uniJDBCColumnDesc = this.mColumnList.elementAt(b);
/* 138 */       if (uniJDBCColumnDesc.name.equals(paramString)) {
/* 139 */         return b + 1;
/*     */       }
/*     */     } 
/*     */     
/* 143 */     throw this.mMsgFactory.createException(951055, new Object[] { paramString });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getColumnCount() throws SQLException {
/* 151 */     return this.mNumberOfColumns;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAutoIncrement(int paramInt) throws SQLException {
/* 158 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/* 159 */     return (uniJDBCColumnDesc.autoInc != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCaseSensitive(int paramInt) throws SQLException {
/* 166 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 168 */     return this.mObjectBuilder.isLocalTypeCaseSensitive(uniJDBCColumnDesc.sqlType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isSearchable(int paramInt) throws SQLException {
/* 175 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/* 176 */     return (uniJDBCColumnDesc.searchable != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCurrency(int paramInt) throws SQLException {
/* 183 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/* 184 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int isNullable(int paramInt) throws SQLException {
/* 191 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 193 */     return uniJDBCColumnDesc.nullable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isSigned(int paramInt) throws SQLException {
/* 200 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 202 */     return this.mObjectBuilder.isLocalTypeSigned(uniJDBCColumnDesc.sqlType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getColumnDisplaySize(int paramInt) throws SQLException {
/* 209 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 211 */     return uniJDBCColumnDesc.displaySize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getColumnLabel(int paramInt) throws SQLException {
/* 218 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 220 */     if (this.mUseUd72ColumnLabel) {
/* 221 */       return uniJDBCColumnDesc.name;
/*     */     }
/* 223 */     return uniJDBCColumnDesc.label;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getColumnName(int paramInt) throws SQLException {
/* 230 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 232 */     return uniJDBCColumnDesc.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSchemaName(int paramInt) throws SQLException {
/* 239 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */ 
/*     */     
/* 242 */     return "SCHEM";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPrecision(int paramInt) throws SQLException {
/* 249 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 251 */     return uniJDBCColumnDesc.precision;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getScale(int paramInt) throws SQLException {
/* 259 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 261 */     if (uniJDBCColumnDesc.scale < 0) {
/* 262 */       int i = this.mObjectBuilder.getLocalTypeScale(uniJDBCColumnDesc.sqlType);
/* 263 */       if (i > 0) {
/* 264 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 268 */     return uniJDBCColumnDesc.scale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTableName(int paramInt) throws SQLException {
/* 275 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 277 */     return uniJDBCColumnDesc.table;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCatalogName(int paramInt) throws SQLException {
/* 284 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 286 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getColumnType(int paramInt) throws SQLException {
/* 293 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 295 */     return this.mObjectBuilder.toSQLType(uniJDBCColumnDesc.sqlType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getColumnTypeName(int paramInt) throws SQLException {
/* 302 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 304 */     return this.mObjectBuilder.getLocalTypeName(uniJDBCColumnDesc.sqlType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isReadOnly(int paramInt) throws SQLException {
/* 311 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 313 */     return (uniJDBCColumnDesc.updatable == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isWritable(int paramInt) throws SQLException {
/* 320 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 322 */     return (uniJDBCColumnDesc.updatable != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDefinitelyWritable(int paramInt) throws SQLException {
/* 329 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 331 */     return (uniJDBCColumnDesc.updatable != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getColumnClassName(int paramInt) throws SQLException {
/*     */     UnidataObjectBuilder unidataObjectBuilder;
/* 338 */     UniJDBCColumnDesc uniJDBCColumnDesc = getColumnInfo(paramInt);
/*     */     
/* 340 */     if (this.mConnection.isUniverse()) {
/* 341 */       UniverseObjectBuilder universeObjectBuilder = new UniverseObjectBuilder(this.mConnection);
/*     */     } else {
/* 343 */       unidataObjectBuilder = new UnidataObjectBuilder(this.mConnection);
/* 344 */     }  String str = "java.lang.String";
/* 345 */     int i = unidataObjectBuilder.toSQLType(uniJDBCColumnDesc.sqlType);
/* 346 */     switch (i) {
/*     */       
/*     */       case -7:
/*     */       case -6:
/*     */       case 4:
/*     */       case 5:
/* 352 */         str = "java.lang.Integer";
/*     */         break;
/*     */       case 3:
/* 355 */         str = "java.math.BigDecimal";
/*     */         break;
/*     */       case 8:
/* 358 */         str = "java.lang.Double";
/*     */         break;
/*     */       case 6:
/* 361 */         str = "java.lang.Float";
/*     */         break;
/*     */       case 91:
/* 364 */         str = "java.sql.Date";
/*     */         break;
/*     */       case 92:
/* 367 */         str = "java.sql.Time";
/*     */         break;
/*     */       case 93:
/* 370 */         str = "java.sql.Timestamp";
/*     */         break;
/*     */     } 
/* 373 */     return str;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Object[] GetColumnList() throws SQLException {
/* 382 */     return this.mColumnList.toArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWrapperFor(Class<?> paramClass) throws SQLException {
/* 387 */     return paramClass.isAssignableFrom(getClass());
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> T unwrap(Class<T> paramClass) throws SQLException {
/* 392 */     if (paramClass.isAssignableFrom(getClass()))
/*     */     {
/* 394 */       return (T)this;
/*     */     }
/* 396 */     throw new SQLException("Cannot unwrap to " + paramClass.getName());
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCResultSetMetaDataImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */