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
/*     */ public class UniJDBCDATE
/*     */   extends UniJDBCObject
/*     */ {
/*     */   private Date mValue;
/*     */   private static final int U_BASE_DATE = 718796;
/*     */   
/*     */   public UniJDBCDATE(UniJDBCConnection paramUniJDBCConnection) {
/*  21 */     initialize(paramUniJDBCConnection, 9);
/*  22 */     this.mValue = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromDatabase(byte[] paramArrayOfbyte) {
/*  27 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/*  28 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/*  29 */       if (str != null) {
/*     */         
/*     */         try {
/*     */           
/*  33 */           int i = (int)Double.parseDouble(str);
/*  34 */           this.mValue = convertFromInternal(i);
/*  35 */           unnullify();
/*     */           return;
/*  37 */         } catch (Exception exception) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  42 */     nullify();
/*  43 */     this.mValue = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] toDatabase() {
/*  48 */     if (isNull()) {
/*  49 */       return this.mConnection.getNullDatabaseValue();
/*     */     }
/*     */     
/*  52 */     if (!this.mConnection.isUniverse()) {
/*  53 */       return this.mConnection.encodeString(toString());
/*     */     }
/*     */     
/*  56 */     int i = convertToInternal(this.mValue);
/*     */     
/*  58 */     return this.mConnection.encodeString((new Long(i)).toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  63 */     if (isNull()) {
/*  64 */       return this.mConnection.getNullDisplay();
/*     */     }
/*     */
/*     */     // Ported from 5.4.3.1000: honor the JDBC "convertDateFormat" connection property.
/*     */     if (this.mConnection instanceof UniJDBCConnectionImpl) {
/*     */       UniJDBCConnectionImpl uniJDBCConnectionImpl = (UniJDBCConnectionImpl)this.mConnection;
/*     */       UniJDBCConnectionCfg uniJDBCConnectionCfg = uniJDBCConnectionImpl.getConnectionCfg();
/*     */       if (uniJDBCConnectionCfg != null && uniJDBCConnectionCfg.getDateFormatter() != null &&
/*     */           !uniJDBCConnectionCfg.getDateFormatter().isDefaultFormat()) {
/*     */         String str = uniJDBCConnectionCfg.getDateFormatter().formatDate(this.mValue);
/*     */         if (str != null) return str;
/*     */       }
/*     */     }
/*     */
/*  91 */     return this.mValue.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date toDate() {
/*  98 */     return this.mValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Time toTime() {
/* 104 */     return new Time(this.mValue.getTime());
/*     */   }
/*     */
/*     */   // The vendor driver never implemented the JDBC Calendar variants or the
/*     */   // cross-type conversions, so ResultSet.getDate(int, Calendar) -- which
/*     */   // Lucee's DateCast uses -- fell through to the base class and threw
/*     */   // "Can not convert to : Date object". UV dates are timezone-less day
/*     */   // counts; reinterpreting them through the caller's Calendar would shift
/*     */   // the day, so the Calendar is deliberately ignored, consistent with the
/*     */   // timezone-naive behavior of the rest of the driver.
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
/* 109 */     return toDate();
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromString(String paramString) {
/* 114 */     this.mValue = Date.valueOf(paramString);
/* 115 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(long paramLong) throws SQLException {
/* 125 */     this.mValue = new Date(paramLong);
/* 126 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromLong(Long paramLong) throws SQLException {
/* 136 */     this.mValue = new Date(paramLong.longValue());
/* 137 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDate(Date paramDate) throws SQLException {
/* 148 */     this.mValue = paramDate;
/* 149 */     unnullify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fromDate(Date paramDate, Calendar paramCalendar) throws SQLException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 165 */   private static final int[] dmsize1 = new int[] { 0, 0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334, 365 };
/*     */ 
/*     */ 
/*     */   
/* 169 */   private static final int[] dmsize = new int[] { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Date convertFromInternal(int paramInt) throws Exception {
/* 177 */     int i = 0; byte b = 0; int j = 0;
/*     */     
/* 179 */     int k = paramInt + 718796;
/* 180 */     int m = k / 365;
/* 181 */     int n = m - 1;
/*     */ 
/*     */     
/* 184 */     int i1 = n / 100;
/* 185 */     i = m - ((n >> 2) - i1 + (i1 >> 2)) / 365;
/*     */     
/* 187 */     int i2 = DateToInternal(i, 1, 1);
/* 188 */     if (i2 > k) {
/*     */       
/* 190 */       i--;
/* 191 */       i2 -= 365 + leapyear(i);
/*     */     }
/* 193 */     else if (i2 + 365 + leapyear(i) < k) {
/*     */       
/* 195 */       throw new Exception("Bad internal date");
/*     */     } 
/*     */     
/* 198 */     int i3 = k - i2;
/*     */     
/* 200 */     if (leapyear(i) == 1) {
/* 201 */       for (b = 2; b < 14; b++) {
/* 202 */         if (b == 3) {
/* 203 */           i3--;
/*     */         }
/* 205 */         if (i3 < dmsize1[b]) {
/* 206 */           b--;
/* 207 */           j = i3 - dmsize1[b] + 1;
/*     */           break;
/*     */         } 
/*     */       } 
/* 211 */       if (b == 2) {
/* 212 */         j++;
/*     */       }
/*     */     } else {
/* 215 */       for (b = 2; b < 14; b++) {
/* 216 */         if (i3 < dmsize1[b]) {
/* 217 */           b--;
/* 218 */           j = i3 - dmsize1[b] + 1;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 224 */     if (b >= 14) {
/* 225 */       throw new Exception("Bad internal date.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 236 */     return Date.valueOf(toDateString(i, b, j));
/*     */   }
/*     */ 
/*     */   
/*     */   private String toDateString(int paramInt1, int paramInt2, int paramInt3) {
/* 241 */     StringBuffer stringBuffer = new StringBuffer();
/*     */     
/* 243 */     stringBuffer.append(paramInt1).append("-");
/*     */     
/* 245 */     if (paramInt2 < 10) {
/* 246 */       stringBuffer.append("0").append(paramInt2);
/*     */     } else {
/* 248 */       stringBuffer.append(paramInt2);
/*     */     } 
/* 250 */     stringBuffer.append("-");
/*     */     
/* 252 */     if (paramInt3 < 10) {
/* 253 */       stringBuffer.append("0").append(paramInt3);
/*     */     } else {
/* 255 */       stringBuffer.append(paramInt3);
/*     */     } 
/*     */     
/* 258 */     return stringBuffer.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int DateToInternal(int paramInt1, int paramInt2, int paramInt3) {
/* 264 */     int k = paramInt1 - 1;
/*     */     
/* 266 */     int j = k / 100;
/* 267 */     int i = paramInt1 * 365 + (k >> 2) - j + (j >> 2) + paramInt3;
/* 268 */     i += dmsize1[paramInt2];
/*     */     
/* 270 */     if (leapyear(paramInt1) == 1 && paramInt2 > 2) {
/* 271 */       i++;
/*     */     }
/* 273 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private int leapyear(int paramInt) {
/* 278 */     return ((paramInt % 4 == 0 && paramInt % 100 != 0) || paramInt % 400 == 0) ? 1 : 0;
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
/*     */   private int convertToInternal(Date paramDate) {
/* 290 */     String str = paramDate.toString();
/* 291 */     int k = Integer.parseInt(str.substring(0, 4));
/* 292 */     int m = Integer.parseInt(str.substring(5, 7));
/* 293 */     int n = Integer.parseInt(str.substring(8, 10));
/*     */     
/* 295 */     int j = dmsize[m - 1];
/* 296 */     if (leapyear(k) == 1 && m == 2) {
/* 297 */       j++;
/*     */     }
/*     */     
/* 300 */     int i = DateToInternal(k, m, n);
/*     */     
/* 302 */     return i - 718796;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCDATE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */