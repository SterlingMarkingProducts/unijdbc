/*    */ package com.rs.u2.jdbcx;
/*    */ 
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.util.Hashtable;
/*    */ import javax.naming.Context;
/*    */ import javax.naming.Name;
/*    */ import javax.naming.RefAddr;
/*    */ import javax.naming.Reference;
/*    */ import javax.naming.spi.ObjectFactory;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UniJDBCConnectionPoolDataSourceFactory
/*    */   implements ObjectFactory
/*    */ {
/*    */   public Object getObjectInstance(Object paramObject, Name paramName, Context paramContext, Hashtable paramHashtable) throws Exception {
/* 40 */     if (paramObject instanceof Reference) {
/*    */       
/* 42 */       Reference reference = (Reference)paramObject;
/* 43 */       if (reference.getClassName().equals(UniJDBCConnectionPoolDataSource.class
/* 44 */           .getName())) {
/*    */         
/* 46 */         RefAddr refAddr = reference.get("CPDSProperties");
/* 47 */         if (refAddr != null) {
/*    */           
/* 49 */           String str = (String)refAddr.getContent();
/*    */           
/* 51 */           ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
/*    */           
/* 53 */           UniJDBCConnectionPoolDataSource uniJDBCConnectionPoolDataSource = new UniJDBCConnectionPoolDataSource();
/*    */           
/* 55 */           uniJDBCConnectionPoolDataSource.readProperties(byteArrayInputStream);
/*    */           
/* 57 */           uniJDBCConnectionPoolDataSource.initLocals();
/*    */           
/* 59 */           return uniJDBCConnectionPoolDataSource;
/*    */         } 
/*    */       } 
/*    */     } 
/* 63 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCConnectionPoolDataSourceFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */