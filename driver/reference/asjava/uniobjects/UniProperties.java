/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Enumeration;
/*     */ import java.util.Properties;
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
/*     */ public final class UniProperties
/*     */ {
/*  37 */   String fileName = "uoj.properties";
/*  38 */   Properties uojProp = new Properties();
/*  39 */   int intRetValue = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniProperties() {
/*     */     try {
/*  49 */       FileInputStream fileInputStream = new FileInputStream(this.fileName);
/*  50 */       this.uojProp.load(fileInputStream);
/*  51 */       fileInputStream.close();
/*  52 */     } catch (IOException iOException) {}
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
/*     */   public int getPropertyInt(String paramString) throws UniSessionException {
/*  64 */     if (this.uojProp == null)
/*  65 */       return -1; 
/*  66 */     Enumeration<?> enumeration = this.uojProp.propertyNames();
/*  67 */     String str1 = "";
/*  68 */     byte b = -1;
/*  69 */     String str2 = "";
/*  70 */     while (enumeration.hasMoreElements()) {
/*  71 */       str1 = (String)enumeration.nextElement();
/*  72 */       if (str1.equals(paramString)) {
/*  73 */         str2 = this.uojProp.getProperty(str1);
/*  74 */         this.intRetValue = Integer.parseInt(str2);
/*     */         break;
/*     */       } 
/*  77 */       this.intRetValue = -1;
/*     */     } 
/*     */     
/*  80 */     return this.intRetValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPropertyString(String paramString) throws UniSessionException {
/*  89 */     if (this.uojProp == null)
/*  90 */       return ""; 
/*  91 */     Enumeration<?> enumeration = this.uojProp.propertyNames();
/*  92 */     String str1 = "";
/*  93 */     String str2 = "";
/*  94 */     while (enumeration.hasMoreElements()) {
/*  95 */       str1 = (String)enumeration.nextElement();
/*  96 */       if (str1.equals(paramString)) {
/*  97 */         str2 = this.uojProp.getProperty(str1);
/*     */         break;
/*     */       } 
/* 100 */       str2 = "";
/*     */     } 
/*     */     
/* 103 */     return str2;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */