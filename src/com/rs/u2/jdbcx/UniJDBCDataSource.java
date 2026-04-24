/*     */ package com.rs.u2.jdbcx;
/*     */ 
/*     */ import com.rs.u2.jdbc.UniJDBCConnectionImpl;
/*     */ import com.rs.u2.jdbc.UniJDBCTrace;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.SQLFeatureNotSupportedException;
/*     */ import java.util.Properties;
/*     */ import java.util.logging.Logger;
/*     */ import javax.naming.Context;
/*     */ import javax.naming.InitialContext;
/*     */ import javax.naming.NamingException;
/*     */ import javax.naming.Reference;
/*     */ import javax.naming.Referenceable;
/*     */ import javax.naming.StringRefAddr;
/*     */ import javax.sql.DataSource;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCDataSource
/*     */   extends UniJDBCCoreDataSource
/*     */   implements DataSource, Referenceable
/*     */ {
/*     */   private UniJDBCConnectionPoolManager cpm;
/*  30 */   private Connection conn = null;
/*  31 */   private Context initCtx = null;
/*     */ 
/*     */   
/*     */   private String cpdsName;
/*     */   
/*     */   private String tuser;
/*     */   
/*     */   private String tpassword;
/*     */   
/*  40 */   private Constructor cons = null;
/*     */   
/*  42 */   private UniJDBCTrace trace = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCDataSource() throws SQLException {
/*  51 */     this.cpm = null;
/*  52 */     this.cpdsName = null;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  57 */       this.initCtx = new InitialContext();
/*     */     }
/*  59 */     catch (Exception exception) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  64 */       throw this.mMsgFactory.createException(951101, new Object[] { exception.toString() });
/*     */     } 
/*     */   }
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
/*     */   public UniJDBCDataSource(UniJDBCConnectionPoolDataSource paramUniJDBCConnectionPoolDataSource) throws SQLException {
/*  83 */     this.cpdsName = null;
/*  84 */     this.cpm = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Connection getConnection() throws SQLException {
/*  96 */     if (this.cpm == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 103 */       if (this.user == null || this.password == null)
/*     */       {
/*     */ 
/*     */         
/* 107 */         throw this.mMsgFactory.createException(951033);
/*     */       }
/* 109 */       return getSqliConnection();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 114 */     return this.cpm.getConnection();
/*     */   }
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
/*     */   public Connection getConnection(String paramString1, String paramString2) throws SQLException {
/* 129 */     if (this.cpm == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 134 */       checkUserAndPasswd(paramString1, paramString2);
/* 135 */       return getSqliConnection();
/*     */     } 
/*     */ 
/*     */     
/* 139 */     return this.cpm.getConnection(paramString1, paramString2);
/*     */   }
/*     */   
/*     */   private Connection getSqliConnection() throws SQLException {
/*     */     UniJDBCConnectionImpl uniJDBCConnectionImpl;
/* 144 */     String str = "";
/* 145 */     Object object1 = null;
/* 146 */     Object object2 = null;
/* 147 */     Object object3 = null;
/*     */ 
/*     */ 
/*     */     
/* 151 */     Properties properties = getDsProperties();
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
/*     */     try {
/* 180 */       uniJDBCConnectionImpl = new UniJDBCConnectionImpl(str, properties);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 186 */     catch (Exception exception) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 192 */       throw this.mMsgFactory.createException(951104, new Object[] { exception.toString() });
/*     */     } 
/*     */ 
/*     */     
/* 196 */     this.trace = uniJDBCConnectionImpl.getTrace();
/*     */     
/* 198 */     if (this.trace.mLevel >= 1) {
/* 199 */       this.trace.writeTrace("UniJDBCDataSource: This has NO Connection Pool");
/* 200 */       this.trace.writeTrace("UniJDBCDataSource: getSqliConnection() exited");
/*     */     } 
/* 202 */     return (Connection)uniJDBCConnectionImpl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void getCPM() throws SQLException {
/*     */     try {
/* 214 */       this.cpdsName = getDataSourceName();
/* 215 */       if (this.cpdsName != null) {
/*     */         
/* 217 */         this.cpm = new UniJDBCConnectionPoolManager(this.cpdsName);
/* 218 */         this.cpm.startPoolService();
/*     */       } else {
/*     */         
/* 221 */         this.cpm = null;
/*     */       } 
/* 223 */     } catch (SQLException sQLException) {
/*     */       
/* 225 */       throw sQLException;
/*     */     }
/* 227 */     catch (Exception exception) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 232 */       throw this.mMsgFactory.createException(951101, new Object[] { exception.toString() });
/*     */     } 
/*     */   }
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
/*     */   public Reference getReference() throws NamingException {
/* 251 */     ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/*     */ 
/*     */     
/*     */     try {
/* 255 */       writeProperties(byteArrayOutputStream);
/*     */       
/* 257 */       return new Reference(UniJDBCDataSource.class.getName(), new StringRefAddr("DSProperties", byteArrayOutputStream
/* 258 */             .toString()), UniJDBCDataSourceFactory.class
/* 259 */           .getName(), null);
/*     */     }
/* 261 */     catch (Exception exception) {
/*     */       
/* 263 */       return null;
/*     */     } 
/*     */   }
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
/*     */   public int getCPMFreeCount() {
/* 286 */     if (this.cpm != null)
/* 287 */       return this.cpm.getFreeCount(); 
/* 288 */     return 0;
/*     */   }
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
/*     */   public UniJDBCConnectionPoolDataSource getCPDS() {
/* 302 */     if (this.cpm != null)
/* 303 */       return this.cpm.getCPDS(); 
/* 304 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T unwrap(Class<T> paramClass) throws SQLException {
/* 310 */     if (paramClass.isAssignableFrom(getClass()))
/*     */     {
/* 312 */       return (T)this;
/*     */     }
/* 314 */     throw new SQLException("Cannot unwrap to " + paramClass.getName());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWrapperFor(Class<?> paramClass) throws SQLException {
/* 319 */     return paramClass.isAssignableFrom(getClass());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Logger getParentLogger() throws SQLFeatureNotSupportedException {
/* 325 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCDataSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */