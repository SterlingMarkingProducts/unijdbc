/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.util.MissingResourceException;
/*     */ import java.util.ResourceBundle;
/*     */ 
/*     */ 
/*     */ public class UniJDBCColumnDesc
/*     */ {
/*     */   boolean printResult;
/*     */   boolean isNullable;
/*     */   boolean multivalued;
/*     */   int descListInt;
/*     */   int sqlType;
/*     */   int precision;
/*     */   int scale;
/*     */   int displaySize;
/*     */   int nullable;
/*     */   int length;
/*     */   int searchable;
/*     */   int updatable;
/*     */   int autoInc;
/*     */   int dbType;
/*     */   int sqlnkType;
/*     */   int size;
/*  25 */   String label = null;
/*  26 */   int labelLen = 0;
/*  27 */   String name = null;
/*  28 */   int nameLen = 0;
/*  29 */   String owner = null;
/*  30 */   int ownerLen = 0;
/*  31 */   String qualifier = null;
/*  32 */   int qualiferLen = 0;
/*  33 */   String table = null;
/*  34 */   int tableLen = 0;
/*  35 */   String typeName = null;
/*  36 */   int typeNameLen = 0;
/*  37 */   String format = null;
/*  38 */   int formatLen = 0;
/*  39 */   String conv = null;
/*  40 */   int convLen = 0;
/*     */   
/*     */   int offset;
/*     */   
/*     */   int width;
/*     */   
/*     */   int valCount;
/*     */   
/*     */   void printMe() {
/*  49 */     System.out.println(" ============================");
/*  50 */     System.out.println(" sqlType     :'" + this.sqlType + "'");
/*  51 */     System.out.println(" precision   :'" + this.precision + "'");
/*  52 */     System.out.println(" scale       :'" + this.scale + "'");
/*  53 */     System.out.println(" displaysize :'" + this.displaySize + "'");
/*  54 */     System.out.println(" nullable    :'" + this.nullable + "'");
/*  55 */     System.out.println(" length      :'" + this.length + "'");
/*  56 */     System.out.println(" searchable  :'" + this.searchable + "'");
/*  57 */     System.out.println(" updatable   :'" + this.updatable + "'");
/*  58 */     System.out.println(" autoInc     :'" + this.autoInc + "'");
/*  59 */     System.out.println(" dbType      :'" + this.dbType + "'");
/*  60 */     System.out.println(" sqlnkType   :'" + this.sqlnkType + "'");
/*  61 */     System.out.println(" size        :'" + this.size + "'");
/*  62 */     System.out.println(" label       :'" + this.label + "'");
/*  63 */     System.out.println(" name        :'" + this.name + "'");
/*  64 */     System.out.println(" owner       :'" + this.owner + "'");
/*  65 */     System.out.println(" qualifier   :'" + this.qualifier + "'");
/*  66 */     System.out.println(" table       :'" + this.table + "'");
/*  67 */     System.out.println(" typeName    :'" + this.typeName + "'");
/*  68 */     System.out.println(" format      :'" + this.format + "'");
/*  69 */     System.out.println(" conv        :'" + this.conv + "'");
/*  70 */     System.out.println("");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCColumnDesc() {}
/*     */ 
/*     */   
/*     */   private boolean getBoolean(ResourceBundle paramResourceBundle, String paramString) {
/*     */     try {
/*  80 */       String str = paramResourceBundle.getString(paramString);
/*  81 */       if (str != null && str.equals("true")) {
/*  82 */         return true;
/*     */       }
/*  84 */       return false;
/*  85 */     } catch (MissingResourceException missingResourceException) {
/*  86 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*  90 */   private static final String EMPTY_STRING = new String();
/*     */ 
/*     */   
/*     */   private String getString(ResourceBundle paramResourceBundle, String paramString) {
/*     */     try {
/*  95 */       String str = paramResourceBundle.getString(paramString);
/*  96 */       if (str != null) {
/*  97 */         return str;
/*     */       }
/*  99 */     } catch (MissingResourceException missingResourceException) {}
/*     */ 
/*     */     
/* 102 */     return EMPTY_STRING;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getInteger(ResourceBundle paramResourceBundle, String paramString) {
/*     */     try {
/* 108 */       String str = paramResourceBundle.getString(paramString);
/* 109 */       if (str != null) {
/* 110 */         return Integer.parseInt(str);
/*     */       }
/* 112 */     } catch (NumberFormatException numberFormatException) {
/*     */     
/* 114 */     } catch (MissingResourceException missingResourceException) {}
/*     */ 
/*     */     
/* 117 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCColumnDesc(ResourceBundle paramResourceBundle, String paramString) {
/* 123 */     this.sqlType = getInteger(paramResourceBundle, paramString + ".sqltype");
/* 124 */     this.name = getString(paramResourceBundle, paramString + ".name");
/* 125 */     this.label = getString(paramResourceBundle, paramString + ".label");
/* 126 */     this.autoInc = getInteger(paramResourceBundle, paramString + ".autoinc");
/* 127 */     this.searchable = getInteger(paramResourceBundle, paramString + ".searchable");
/* 128 */     this.nullable = getInteger(paramResourceBundle, paramString + ".nullable");
/* 129 */     this.updatable = getInteger(paramResourceBundle, paramString + ".updatable");
/* 130 */     this.displaySize = getInteger(paramResourceBundle, paramString + ".displaysize");
/* 131 */     this.precision = getInteger(paramResourceBundle, paramString + ".precision");
/* 132 */     this.scale = getInteger(paramResourceBundle, paramString + ".scale");
/* 133 */     this.table = getString(paramResourceBundle, paramString + ".table");
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCColumnDesc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */