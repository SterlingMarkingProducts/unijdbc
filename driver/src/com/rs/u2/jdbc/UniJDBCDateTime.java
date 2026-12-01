/*    */ package com.rs.u2.jdbc;
/*    */ 
/*    */ import java.sql.Date;
/*    */ import java.sql.SQLException;
/*    */ import java.sql.Time;
/*    */ import java.sql.Timestamp;
/*    */ import java.util.Calendar;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UniJDBCDateTime
/*    */   extends UniJDBCObject
/*    */ {
/*    */   private Timestamp mValue;
/*    */   
/*    */   public UniJDBCDateTime(UniJDBCConnection paramUniJDBCConnection) {
/* 32 */     initialize(paramUniJDBCConnection, 11);
/* 33 */     this.mValue = null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void fromDatabase(byte[] paramArrayOfbyte) {
/* 39 */     if (!this.mConnection.isNullValue(paramArrayOfbyte)) {
/* 40 */       String str = this.mConnection.decodeBytes(paramArrayOfbyte);
/* 41 */       if (str != null) {
/*    */         
/*    */         try {
/*    */           
/* 45 */           long l = Long.parseLong(str);
/* 46 */           this.mValue = new Timestamp(l);
/* 47 */           unnullify();
/*    */           return;
/* 49 */         } catch (Exception exception) {}
/*    */       }
/*    */     } 
/*    */ 
/*    */     
/* 54 */     nullify();
/* 55 */     this.mValue = null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public byte[] toDatabase() {
/* 61 */     if (isNull())
/*    */     {
/* 63 */       return this.mConnection.getNullDatabaseValue();
/*    */     }
/*    */     
/* 66 */     long l = this.mValue.getTime();
/* 67 */     String str = l + "";
/*    */     
/* 69 */     return this.mConnection.encodeString(str);
/*    */   }
/*    */ 
/*    */   
/*    */   public void fromTimestamp(Timestamp paramTimestamp) throws SQLException {
/* 74 */     this.mValue = paramTimestamp;
/* 75 */     unnullify();
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 80 */     if (isNull()) {
/* 81 */       return this.mConnection.getNullDisplay();
/*    */     }
/*    */     // Ported from 5.4.3.1000: honor the JDBC "convertDateFormat" connection property.
/*    */     if (this.mConnection instanceof UniJDBCConnectionImpl) {
/*    */       UniJDBCConnectionImpl uniJDBCConnectionImpl = (UniJDBCConnectionImpl)this.mConnection;
/*    */       UniJDBCConnectionCfg uniJDBCConnectionCfg = uniJDBCConnectionImpl.getConnectionCfg();
/*    */       if (uniJDBCConnectionCfg != null && uniJDBCConnectionCfg.getDateFormatter() != null &&
/*    */           !uniJDBCConnectionCfg.getDateFormatter().isDefaultFormat()) {
/*    */         String str = uniJDBCConnectionCfg.getDateFormatter().formatTimestamp(this.mValue);
/*    */         if (str != null) return str;
/*    */       }
/*    */     }
/* 84 */     return this.mValue.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public Timestamp toTimestamp() {
/* 89 */     return this.mValue;
/*    */   }
/*    */
/*    */   // The vendor class only implemented toString()/toTimestamp(); getDate()/
/*    */   // getTime() on a TIMESTAMP column and every Calendar variant fell through
/*    */   // to the base class and threw. Calendar deliberately ignored -- see
/*    */   // UniJDBCDATE for rationale.
/*    */   public Date toDate() {
/*    */     if (isNull()) {
/*    */       return null;
/*    */     }
/*    */     return new Date(this.mValue.getTime());
/*    */   }
/*    */
/*    */   public Date toDate(Calendar paramCalendar) {
/*    */     return toDate();
/*    */   }
/*    */
/*    */   public Time toTime() {
/*    */     if (isNull()) {
/*    */       return null;
/*    */     }
/*    */     return new Time(this.mValue.getTime());
/*    */   }
/*    */
/*    */   public Time toTime(Calendar paramCalendar) {
/*    */     return toTime();
/*    */   }
/*    */
/*    */   public Timestamp toTimestamp(Calendar paramCalendar) {
/*    */     return toTimestamp();
/*    */   }
/*    */
/*    */   public Object toObject() {
/* 94 */     return toTimestamp();
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCDateTime.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */