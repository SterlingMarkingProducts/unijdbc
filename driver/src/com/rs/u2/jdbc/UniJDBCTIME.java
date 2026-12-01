/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Time;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.Calendar;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCTIME
/*     */   extends UniJDBCObject
/*     */ {
/*     */   private Time mValue;
/*     */   
/*     */   public UniJDBCTIME(UniJDBCConnection paramUniJDBCConnection) {
/*  21 */     initialize(paramUniJDBCConnection, 10);
/*     */     
/*  23 */     this.mValue = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  28 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  29 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/*  30 */       if (str != null) {
/*     */         
/*     */         try {
/*     */           
/*  34 */           int i = (int)Double.parseDouble(str);
/*     */           
/*  36 */           int j = i / 3600;
/*  37 */           int k = i % 3600 / 60;
/*  38 */           int m = i % 3600 % 60;
/*     */           
/*  40 */           String str1 = timeToString(j, k, m);
/*     */           
/*  42 */           this.mValue = Time.valueOf(str1);
/*     */           
/*  44 */           unnullify();
/*     */           return;
/*  46 */         } catch (NumberFormatException numberFormatException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  51 */     nullify();
/*  52 */     this.mValue = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  57 */     if (isNull()) {
/*  58 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*     */     
/*  61 */     String str1 = toString();
/*     */     
/*  63 */     if (!this.mConnection.isUniverse()) {
/*  64 */       return this.mConnection.encodeString(str1);
/*     */     }
/*     */     
/*  67 */     int i = Integer.parseInt(str1.substring(0, 2));
/*  68 */     int j = Integer.parseInt(str1.substring(3, 5));
/*  69 */     int k = Integer.parseInt(str1.substring(6, 8));
/*     */     
/*  71 */     int m = i * 3600 + j * 60 + k;
/*     */     
/*  73 */     String str2 = (new Integer(m)).toString();
/*     */     
/*  75 */     return this.mConnection.encodeString(str2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  81 */     if (isNull()) {
/*  82 */       return this.mConnection.getNullDisplay();
/*     */     }
/*     */     // Ported from 5.4.3.1000: honor the JDBC "convertDateFormat" connection property.
/*     */     if (this.mConnection instanceof UniJDBCConnectionImpl) {
/*     */       UniJDBCConnectionImpl uniJDBCConnectionImpl = (UniJDBCConnectionImpl)this.mConnection;
/*     */       UniJDBCConnectionCfg uniJDBCConnectionCfg = uniJDBCConnectionImpl.getConnectionCfg();
/*     */       if (uniJDBCConnectionCfg != null && uniJDBCConnectionCfg.getDateFormatter() != null &&
/*     */           !uniJDBCConnectionCfg.getDateFormatter().isDefaultFormat()) {
/*     */         String str = uniJDBCConnectionCfg.getDateFormatter().formatTime(this.mValue);
/*     */         if (str != null) return str;
/*     */       }
/*     */     }
/*  84 */     return this.mValue.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   private String timeToString(int paramInt1, int paramInt2, int paramInt3) {
/*  89 */     StringBuffer stringBuffer = new StringBuffer(16);
/*  90 */     if (paramInt1 < 10) {
/*  91 */       stringBuffer.append("0").append(paramInt1);
/*     */     } else {
/*  93 */       stringBuffer.append(paramInt1);
/*     */     } 
/*     */     
/*  96 */     stringBuffer.append(":");
/*     */     
/*  98 */     if (paramInt2 < 10) {
/*  99 */       stringBuffer.append("0").append(paramInt2);
/*     */     } else {
/* 101 */       stringBuffer.append(paramInt2);
/*     */     } 
/* 103 */     stringBuffer.append(":");
/*     */     
/* 105 */     if (paramInt3 < 10) {
/* 106 */       stringBuffer.append("0").append(paramInt3);
/*     */     } else {
/* 108 */       stringBuffer.append(paramInt3);
/*     */     } 
/*     */     
/* 111 */     return stringBuffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public Date toDate() {
/* 116 */     return new Date(this.mValue.getTime());
/*     */   }
/*     */ 
/*     */   
/*     */   public Time toTime() {
/* 121 */     return this.mValue;
/*     */   }
/*     */
/*     */   // JDBC Calendar variants and timestamp conversion were never implemented by
/*     */   // the vendor (base class threw). Calendar deliberately ignored -- see
/*     */   // UniJDBCDATE for rationale.
/*     */   public Date toDate(Calendar paramCalendar) {
/*     */     return toDate();
/*     */   }
/*     */
/*     */   public Time toTime(Calendar paramCalendar) {
/*     */     return toTime();
/*     */   }
/*     */
/*     */   public Timestamp toTimestamp() {
/*     */     if (isNull()) {
/*     */       return null;
/*     */     }
/*     */     return new Timestamp(this.mValue.getTime());
/*     */   }
/*     */
/*     */   public Timestamp toTimestamp(Calendar paramCalendar) {
/*     */     return toTimestamp();
/*     */   }
/*     */
/*     */   public Object toObject() {
/* 126 */     return toTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) {
/* 131 */     this.mValue = Time.valueOf(paramString);
/* 132 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 138 */     this.mValue = new Time(paramLong);
/* 139 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 145 */     this.mValue = new Time(paramLong.longValue());
/* 146 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTime(Time paramTime) throws SQLException {
/* 152 */     this.mValue = (Time)paramTime.clone();
/* 153 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromTime(Time paramTime, Calendar paramCalendar) throws SQLException {
/* 164 */     this.mValue = (Time)paramTime.clone();
/* 165 */     unnullify();
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCTIME.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */