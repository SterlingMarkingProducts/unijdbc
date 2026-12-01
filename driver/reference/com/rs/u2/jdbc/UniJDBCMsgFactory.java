/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.SQLException;
/*     */ import java.sql.SQLWarning;
/*     */ import java.text.MessageFormat;
/*     */ import java.util.Locale;
/*     */ import java.util.ResourceBundle;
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
/*     */ public class UniJDBCMsgFactory
/*     */ {
/*  25 */   private static String MESSAGE_PROPERTY = "com.rs.u2.jdbc.UniJDBCErrorMessage";
/*  26 */   private static String SQLSTATE_PROPERTY = "com.rs.u2.jdbc.UniJDBCSQLState";
/*     */   
/*     */   private ResourceBundle mMessageResource;
/*  29 */   private static ResourceBundle mStateResource = ResourceBundle.getBundle(SQLSTATE_PROPERTY);
/*     */ 
/*     */ 
/*     */   
/*     */   private Locale mLocale;
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCMsgFactory() {
/*  38 */     this.mMessageResource = ResourceBundle.getBundle(MESSAGE_PROPERTY);
/*  39 */     this.mLocale = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCMsgFactory(Locale paramLocale) {
/*     */     try {
/*  49 */       if (paramLocale != null) {
/*  50 */         this.mMessageResource = ResourceBundle.getBundle(MESSAGE_PROPERTY, paramLocale);
/*     */       } else {
/*  52 */         this.mMessageResource = ResourceBundle.getBundle(MESSAGE_PROPERTY);
/*     */       } 
/*  54 */       this.mLocale = paramLocale;
/*  55 */     } catch (Exception exception) {
/*     */       
/*  57 */       this.mMessageResource = ResourceBundle.getBundle(MESSAGE_PROPERTY);
/*  58 */       this.mLocale = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Locale getLocale() {
/*  67 */     return this.mLocale;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String getLocalString(int paramInt) {
/*  73 */     String str = (new Integer(paramInt)).toString();
/*     */     
/*     */     try {
/*  76 */       return this.mMessageResource.getString(str);
/*  77 */     } catch (Throwable throwable) {
/*  78 */       return "'" + paramInt + "':unable to localize the message.";
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private String getSQLState(int paramInt) {
/*  84 */     String str = (new Integer(paramInt)).toString();
/*     */     
/*     */     try {
/*  87 */       return mStateResource.getString(str);
/*  88 */     } catch (Throwable throwable) {
/*  89 */       return "10000";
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
/*     */   public SQLException createException(String paramString1, String paramString2, int paramInt) {
/* 101 */     return new SQLException(paramString1, paramString2, paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SQLException createException(int paramInt) {
/* 109 */     return new SQLException(getLocalString(paramInt), getSQLState(paramInt), paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   public SQLException createException(int paramInt, Exception paramException) {
/* 114 */     return new SQLException(getLocalString(paramInt) + ":" + paramException.getMessage(), getSQLState(paramInt), paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   public SQLException createException(int paramInt, String paramString) {
/* 119 */     return new SQLException(paramString, getSQLState(paramInt), paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   public SQLException createException(int paramInt, Object[] paramArrayOfObject) {
/* 124 */     String str = MessageFormat.format(getLocalString(paramInt), paramArrayOfObject);
/*     */     
/* 126 */     return new SQLException(str, getSQLState(paramInt), paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SQLWarning createWarning(String paramString) {
/* 135 */     return new SQLWarning(paramString);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SQLWarning createWarning(int paramInt) {
/* 144 */     return new SQLWarning(getLocalString(paramInt), getSQLState(paramInt), paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   public SQLWarning createWarning(String paramString1, String paramString2, int paramInt) {
/* 149 */     return new SQLWarning(paramString1, paramString2, paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SQLWarning createWarning(int paramInt, Exception paramException) {
/* 155 */     return new SQLWarning(getLocalString(paramInt) + ":" + paramException.getMessage(), getSQLState(paramInt), paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   public SQLWarning createWarning(int paramInt, Object[] paramArrayOfObject) {
/* 160 */     String str = MessageFormat.format(getLocalString(paramInt), paramArrayOfObject);
/*     */     
/* 162 */     return new SQLWarning(str, getSQLState(paramInt), paramInt);
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCMsgFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */