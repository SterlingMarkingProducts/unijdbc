/*    */ package com.rs.u2.jdbc;
/*    */ 
/*    */ import java.util.Enumeration;
/*    */ import java.util.Properties;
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
/*    */ public class UniJDBCProperties
/*    */   extends Properties
/*    */ {
/*    */   public UniJDBCProperties() {}
/*    */   
/*    */   public UniJDBCProperties(Properties paramProperties) {
/* 24 */     if (paramProperties != null) {
/* 25 */       Enumeration<Object> enumeration = paramProperties.keys();
/*    */       
/* 27 */       while (enumeration.hasMoreElements()) {
/* 28 */         Object object = enumeration.nextElement();
/*    */ 
/*    */         
/* 31 */         if (object instanceof String) {
/* 32 */           String str = ((String)object).toLowerCase();
/*    */           
/* 34 */           Object object1 = paramProperties.get(object);
/*    */           
/* 36 */           put(str, object1);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getProperty(String paramString) {
/* 44 */     String str = super.getProperty(paramString.toUpperCase());
/* 45 */     if (str == null)
/* 46 */       str = super.getProperty(paramString.toLowerCase()); 
/* 47 */     return str;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */