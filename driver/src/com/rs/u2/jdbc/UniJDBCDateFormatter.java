/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.Date;
/*     */ import java.sql.Time;
/*     */ import java.sql.Timestamp;
/*     */ import java.text.SimpleDateFormat;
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
/*     */ public class UniJDBCDateFormatter
/*     */ {
/*     */   public static final int FORMAT_DEFAULT = 0;
/*     */   public static final int FORMAT_CUSTOM = 1;
/*     */   public static final int FORMAT_EPOCH = 2;
/*     */   public static final int FORMAT_EPOCH_MILLIS = 3;
/*  38 */   private int formatType = 0;
/*  39 */   private String pattern = null;
/*  40 */   private SimpleDateFormat dateFormatter = null;
/*  41 */   private SimpleDateFormat timeFormatter = null;
/*  42 */   private SimpleDateFormat timestampFormatter = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCDateFormatter(String paramString) {
/*  52 */     if (paramString == null || paramString.trim().isEmpty()) {
/*  53 */       this.formatType = 0;
/*     */       
/*     */       return;
/*     */     } 
/*  57 */     String str = paramString.trim();
/*     */ 
/*     */     
/*  60 */     if ("true".equalsIgnoreCase(str) || "false".equalsIgnoreCase(str)) {
/*  61 */       this.formatType = 0;
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  66 */     if ("epoch".equalsIgnoreCase(str)) {
/*  67 */       this.formatType = 2;
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  72 */     if ("epochMillis".equalsIgnoreCase(str) || "epochmillis".equalsIgnoreCase(str)) {
/*  73 */       this.formatType = 3;
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  78 */     this.formatType = 1;
/*  79 */     this.pattern = str;
/*     */ 
/*     */     
/*     */     try {
/*  83 */       this.dateFormatter = new SimpleDateFormat(getDatePattern(this.pattern));
/*  84 */       this.dateFormatter.setLenient(false);
/*     */ 
/*     */       
/*  87 */       String str1 = getTimePattern(this.pattern);
/*  88 */       if (str1 != null && !str1.isEmpty()) {
/*  89 */         this.timeFormatter = new SimpleDateFormat(str1);
/*  90 */         this.timeFormatter.setLenient(false);
/*     */       } 
/*     */ 
/*     */       
/*  94 */       this.timestampFormatter = new SimpleDateFormat(this.pattern);
/*  95 */       this.timestampFormatter.setLenient(false);
/*     */     }
/*  97 */     catch (IllegalArgumentException illegalArgumentException) {
/*     */       
/*  99 */       this.formatType = 0;
/* 100 */       this.dateFormatter = null;
/* 101 */       this.timeFormatter = null;
/* 102 */       this.timestampFormatter = null;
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
/*     */   private String getDatePattern(String paramString) {
/* 116 */     return paramString;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getTimePattern(String paramString) {
/* 127 */     if (paramString.matches(".*[HhmsS].*")) {
/* 128 */       return paramString;
/*     */     }
/*     */     
/* 131 */     return "HH:mm:ss";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String formatDate(Date paramDate) {
/* 141 */     if (paramDate == null) {
/* 142 */       return null;
/*     */     }
/*     */     
/* 145 */     switch (this.formatType) {
/*     */       
/*     */       case 2:
/* 148 */         return String.valueOf(paramDate.getTime() / 1000L);
/*     */ 
/*     */       
/*     */       case 3:
/* 152 */         return String.valueOf(paramDate.getTime());
/*     */       
/*     */       case 1:
/* 155 */         if (this.dateFormatter != null) {
/* 156 */           synchronized (this.dateFormatter) {
/* 157 */             return this.dateFormatter.format(paramDate);
/*     */           } 
/*     */         }
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 165 */     return paramDate.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String formatTime(Time paramTime) {
/* 176 */     if (paramTime == null) {
/* 177 */       return null;
/*     */     }
/*     */     
/* 180 */     switch (this.formatType) {
/*     */       
/*     */       case 2:
/* 183 */         return String.valueOf(paramTime.getTime() / 1000L);
/*     */ 
/*     */       
/*     */       case 3:
/* 187 */         return String.valueOf(paramTime.getTime());
/*     */       
/*     */       case 1:
/* 190 */         if (this.timeFormatter != null) {
/* 191 */           synchronized (this.timeFormatter) {
/* 192 */             return this.timeFormatter.format(paramTime);
/*     */           } 
/*     */         }
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 200 */     return paramTime.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String formatTimestamp(Timestamp paramTimestamp) {
/* 211 */     if (paramTimestamp == null) {
/* 212 */       return null;
/*     */     }
/*     */     
/* 215 */     switch (this.formatType) {
/*     */       
/*     */       case 2:
/* 218 */         return String.valueOf(paramTimestamp.getTime() / 1000L);
/*     */ 
/*     */       
/*     */       case 3:
/* 222 */         return String.valueOf(paramTimestamp.getTime());
/*     */       
/*     */       case 1:
/* 225 */         if (this.timestampFormatter != null) {
/* 226 */           synchronized (this.timestampFormatter) {
/* 227 */             return this.timestampFormatter.format(paramTimestamp);
/*     */           } 
/*     */         }
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 235 */     return paramTimestamp.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDefaultFormat() {
/* 245 */     return (this.formatType == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFormatType() {
/* 254 */     return this.formatType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPattern() {
/* 263 */     return this.pattern;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\lib\5.4.3.100\\uni-jdbc-5.4.3.1000.jar!\com\r\\u2\jdbc\UniJDBCDateFormatter.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */