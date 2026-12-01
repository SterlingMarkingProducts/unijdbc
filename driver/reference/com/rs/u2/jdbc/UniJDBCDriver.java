/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.Driver;
/*     */ import java.sql.DriverManager;
/*     */ import java.sql.DriverPropertyInfo;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.SQLFeatureNotSupportedException;
/*     */ import java.util.Properties;
/*     */ import java.util.StringTokenizer;
/*     */ import java.util.logging.Logger;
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
/*     */ public class UniJDBCDriver
/*     */   implements Driver
/*     */ {
/*     */   static final int majorVersion = 2;
/*     */   static final int minorVersion = 200;
/*     */   private static UniJDBCMsgFactory mMsgFactory;
/*     */   
/*     */   static {
/*     */     try {
/*  32 */       DriverManager.registerDriver(new UniJDBCDriver());
/*  33 */       mMsgFactory = new UniJDBCMsgFactory();
/*  34 */     } catch (SQLException sQLException) {
/*     */       
/*  36 */       System.out.println(sQLException.getMessage());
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
/*     */   public Connection connect(String paramString, Properties paramProperties) throws SQLException {
/*  76 */     Properties properties = checkURL(paramString);
/*     */ 
/*     */     
/*  79 */     if (properties != null) {
/*  80 */       Properties properties1 = new Properties();
/*     */       
/*  82 */       properties1.putAll(properties);
/*  83 */       properties1.putAll(paramProperties);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  89 */       String str1 = properties1.getProperty("user");
/*  90 */       String str2 = properties1.getProperty("password");
/*     */       
/*  92 */       if (str1 == null || str2 == null)
/*     */       {
/*  94 */         throw mMsgFactory.createException(951033);
/*     */       }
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
/* 113 */       return new UniJDBCConnectionImpl(paramString, properties1);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 118 */     throw mMsgFactory.createException(951032);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean acceptsURL(String paramString) throws SQLException {
/* 124 */     return (checkURL(paramString) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public DriverPropertyInfo[] getPropertyInfo(String paramString, Properties paramProperties) throws SQLException {
/* 130 */     String[] arrayOfString = { "user", "password" };
/*     */     
/* 132 */     DriverPropertyInfo[] arrayOfDriverPropertyInfo = new DriverPropertyInfo[arrayOfString.length];
/*     */     
/* 134 */     for (byte b = 0; b < arrayOfString.length; b++) {
/* 135 */       arrayOfDriverPropertyInfo[b] = new DriverPropertyInfo(arrayOfString[b].toLowerCase(), null);
/*     */     }
/* 137 */     return arrayOfDriverPropertyInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMajorVersion() {
/* 142 */     return 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinorVersion() {
/* 147 */     return 200;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getMajorMinorVersion() {
/* 152 */     return 400;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean jdbcCompliant() {
/* 157 */     return true;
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
/*     */   private Properties checkIpv6URL(String paramString) throws SQLException {
/* 169 */     Properties properties = new Properties();
/* 170 */     int i = -1;
/* 171 */     String str1 = null;
/*     */     
/* 173 */     if (!stringUtil.startsWithIgnoreCase(paramString, "jdbc:rs-u2://"))
/*     */     {
/* 175 */       return null;
/*     */     }
/*     */     
/* 178 */     int j = paramString.indexOf('[');
/* 179 */     int k = paramString.indexOf(']');
/*     */     
/* 181 */     String str2 = paramString.substring(j, k + 1);
/*     */     
/* 183 */     if (paramString.charAt(k + 1) != ':')
/*     */     {
/*     */       
/* 186 */       throw mMsgFactory.createException(951037);
/*     */     }
/*     */ 
/*     */     
/* 190 */     int m = paramString.indexOf('?');
/* 191 */     if (m < 0) {
/* 192 */       m = paramString.indexOf(';');
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 197 */     if (m > 0) {
/* 198 */       stringTokenizer = new StringTokenizer(paramString.substring(k + 2, m), ":");
/*     */     } else {
/* 200 */       stringTokenizer = new StringTokenizer(paramString.substring(k + 2), ":");
/*     */     } 
/*     */     
/* 203 */     String str3 = stringTokenizer.nextToken();
/*     */     
/* 205 */     int n = str3.indexOf('/');
/* 206 */     if (n < 0)
/*     */     {
/* 208 */       throw mMsgFactory.createException(951038);
/*     */     }
/*     */     
/* 211 */     String str4 = str3.substring(0, n);
/*     */     
/*     */     try {
/* 214 */       i = Integer.parseInt(str4);
/* 215 */     } catch (NumberFormatException numberFormatException) {
/*     */       
/* 217 */       throw mMsgFactory.createException(951039);
/*     */     } 
/*     */     
/* 220 */     str1 = str3.substring(n + 1);
/*     */     
/* 222 */     while (stringTokenizer.hasMoreTokens()) {
/* 223 */       str1 = str1 + ":" + stringTokenizer.nextToken();
/*     */     }
/*     */     
/* 226 */     properties.put("host", str2);
/*     */     
/* 228 */     if (i >= 0) {
/* 229 */       properties.put("port", (new Integer(i)).toString());
/*     */     }
/*     */     
/* 232 */     properties.put("account", str1);
/*     */ 
/*     */     
/* 235 */     if (m < 0) {
/* 236 */       return properties;
/*     */     }
/*     */     
/* 239 */     StringTokenizer stringTokenizer = new StringTokenizer(paramString.substring(m + 1), ";");
/*     */     
/* 241 */     while (stringTokenizer.hasMoreTokens()) {
/* 242 */       String str = stringTokenizer.nextToken();
/*     */       
/* 244 */       int i1 = str.indexOf('=');
/*     */       
/* 246 */       if (i1 > 0) {
/* 247 */         String str5 = str.substring(0, i1);
/* 248 */         String str6 = str.substring(i1 + 1);
/*     */         
/* 250 */         properties.put(str5.toLowerCase(), str6);
/*     */       } 
/*     */     } 
/*     */     
/* 254 */     return properties;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Properties checkURL(String paramString) throws SQLException {
/* 265 */     if (paramString.indexOf(':') == -1) {
/* 266 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 270 */     if (paramString.indexOf('[') != -1 && paramString.indexOf(']') != -1)
/*     */     {
/* 272 */       return checkIpv6URL(paramString);
/*     */     }
/*     */ 
/*     */     
/* 276 */     int i = paramString.indexOf('?');
/* 277 */     if (i < 0) {
/* 278 */       i = paramString.indexOf(';');
/*     */     }
/*     */ 
/*     */     
/* 282 */     if (i > 0) {
/* 283 */       stringTokenizer = new StringTokenizer(paramString.substring(0, i), ":");
/*     */     } else {
/* 285 */       stringTokenizer = new StringTokenizer(paramString, ":");
/*     */     } 
/*     */ 
/*     */     
/* 289 */     String str1 = stringTokenizer.nextToken();
/* 290 */     if (!str1.equalsIgnoreCase("jdbc")) {
/* 291 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 295 */     if (!stringTokenizer.hasMoreTokens()) {
/* 296 */       return null;
/*     */     }
/*     */     
/* 299 */     String str2 = stringTokenizer.nextToken();
/* 300 */     if (!str2.equalsIgnoreCase("rs-u2")) {
/* 301 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 305 */     if (!stringTokenizer.hasMoreTokens())
/*     */     {
/* 307 */       throw mMsgFactory.createException(951036);
/*     */     }
/*     */     
/* 310 */     String str3 = null;
/* 311 */     String str4 = null;
/* 312 */     int j = -1;
/* 313 */     String str5 = null;
/*     */     
/* 315 */     String str6 = stringTokenizer.nextToken();
/* 316 */     if (str6.startsWith("//")) {
/* 317 */       str4 = str6.substring(2);
/* 318 */       str6 = str4;
/*     */     } else {
/* 320 */       str3 = str6;
/*     */     } 
/*     */     
/* 323 */     int k = str6.indexOf('/');
/*     */     
/* 325 */     if (k < 0) {
/*     */       
/* 327 */       if (!stringTokenizer.hasMoreTokens())
/*     */       {
/* 329 */         throw mMsgFactory.createException(951037);
/*     */       }
/* 331 */       str6 = stringTokenizer.nextToken();
/*     */       
/* 333 */       k = str6.indexOf('/');
/* 334 */       if (k < 0)
/*     */       {
/* 336 */         throw mMsgFactory.createException(951038);
/*     */       }
/* 338 */       String str = str6.substring(0, k);
/*     */       try {
/* 340 */         j = Integer.parseInt(str);
/* 341 */       } catch (NumberFormatException numberFormatException) {
/*     */         
/* 343 */         throw mMsgFactory.createException(951039);
/*     */       } 
/* 345 */       str5 = str6.substring(k + 1);
/*     */     } else {
/*     */       
/* 348 */       if (str4 != null) {
/* 349 */         str4 = str6.substring(0, k);
/*     */       } else {
/* 351 */         str3 = str6.substring(0, k);
/*     */       } 
/* 353 */       str5 = str6.substring(k + 1);
/*     */     } 
/*     */     
/* 356 */     while (stringTokenizer.hasMoreTokens()) {
/* 357 */       str5 = str5 + ":" + stringTokenizer.nextToken();
/*     */     }
/*     */     
/* 360 */     Properties properties = new Properties();
/*     */     
/* 362 */     if (str4 != null) {
/* 363 */       properties.put("host", str4);
/*     */     } else {
/* 365 */       properties.put("odbcdsn", str3);
/*     */     } 
/* 367 */     if (j >= 0) {
/* 368 */       properties.put("port", (new Integer(j)).toString());
/*     */     }
/* 370 */     properties.put("account", str5);
/*     */ 
/*     */     
/* 373 */     if (i < 0) {
/* 374 */       return properties;
/*     */     }
/*     */     
/* 377 */     StringTokenizer stringTokenizer = new StringTokenizer(paramString.substring(i + 1), ";");
/*     */     
/* 379 */     while (stringTokenizer.hasMoreTokens()) {
/* 380 */       String str = stringTokenizer.nextToken();
/*     */       
/* 382 */       int m = str.indexOf('=');
/*     */       
/* 384 */       if (m > 0) {
/* 385 */         String str7 = str.substring(0, m);
/* 386 */         String str8 = str.substring(m + 1);
/*     */         
/* 388 */         properties.put(str7.toLowerCase(), str8);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 393 */     properties.put("nlsmap", "NONE");
/*     */ 
/*     */     
/* 396 */     return properties;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Logger getParentLogger() throws SQLFeatureNotSupportedException {
/* 402 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCDriver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */