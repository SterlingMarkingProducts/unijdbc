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
/*    */ public class UniJDBCDataSourceFactory
/*    */   implements ObjectFactory
/*    */ {
/* 38 */   private static Hashtable DScache = null;
/*    */ 
/*    */ 
/*    */   
/*    */   private static final int MAX_DS_ENTRY = 89;
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getObjectInstance(Object paramObject, Name paramName, Context paramContext, Hashtable paramHashtable) throws Exception {
/* 47 */     if (paramObject instanceof Reference) {
/*    */       
/* 49 */       Reference reference = (Reference)paramObject;
/* 50 */       if (reference.getClassName().equals(UniJDBCDataSource.class.getName())) {
/*    */         
/* 52 */         RefAddr refAddr = reference.get("DSProperties");
/* 53 */         if (refAddr != null) {
/*    */           
/* 55 */           String str = (String)refAddr.getContent();
/*    */           
/* 57 */           ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
/*    */           
/* 59 */           if (DScache == null)
/*    */           {
/*    */ 
/*    */             
/* 63 */             DScache = new Hashtable<>(89);
/*    */           }
/*    */           
/* 66 */           UniJDBCDataSource uniJDBCDataSource = (UniJDBCDataSource)DScache.get(str);
/*    */           
/* 68 */           if (uniJDBCDataSource == null) {
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 73 */             uniJDBCDataSource = new UniJDBCDataSource();
/* 74 */             uniJDBCDataSource.readProperties(byteArrayInputStream);
/* 75 */             uniJDBCDataSource.initLocals();
/* 76 */             uniJDBCDataSource.getCPM();
/*    */ 
/*    */             
/* 79 */             DScache.put(str, uniJDBCDataSource);
/*    */           } 
/* 81 */           return uniJDBCDataSource;
/*    */         } 
/*    */       } 
/*    */     } 
/* 85 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbcx\UniJDBCDataSourceFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */