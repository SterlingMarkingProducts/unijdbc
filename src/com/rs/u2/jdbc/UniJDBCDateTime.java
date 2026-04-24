/*    */ package com.rs.u2.jdbc;
/*    */ 
/*    */ import java.sql.SQLException;
/*    */ import java.sql.Timestamp;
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
/*    */     
/* 84 */     return this.mValue.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public Timestamp toTimestamp() {
/* 89 */     return this.mValue;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object toObject() {
/* 94 */     return toTimestamp();
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCDateTime.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */