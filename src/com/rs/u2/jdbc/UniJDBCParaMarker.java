/*     */ package com.rs.u2.jdbc;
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
/*     */ 
/*     */ public class UniJDBCParaMarker
/*     */ {
/*     */   public UniJDBCParaMarker() {
/* 174 */     this.truncated = false;
/* 175 */     this.bindMvCol = false;
/* 176 */     this.bindMvPara = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     this.prec = 0;
/* 185 */     this.scale = 0;
/*     */     clear();
/*     */   }
/*     */   
/*     */   public void clear() {
/*     */     this.dataType = 99;
/*     */     this.prec = 0;
/*     */     this.scale = 0;
/*     */     this.paraType = 1;
/*     */     this.regSqlType = -9999999;
/*     */     this.regScale = -1;
/*     */     this.mValue = null;
/*     */   }
/*     */   
/*     */   public void setValue(UniJDBCObject paramUniJDBCObject) {
/*     */     this.mValue = paramUniJDBCObject;
/*     */     this.dataType = paramUniJDBCObject.getDataType();
/*     */     this.sqlType = paramUniJDBCObject.getUniJDBCType();
/*     */   }
/*     */   
/*     */   public UniJDBCObject getValue() {
/*     */     return this.mValue;
/*     */   }
/*     */   
/*     */   public boolean hasBeenSet() {
/*     */     if (isInput())
/*     */       return (this.mValue != null); 
/*     */     return true;
/*     */   }
/*     */   
/*     */   public boolean isInput() {
/*     */     return (this.paraType == 1 || this.paraType == 2);
/*     */   }
/*     */   
/*     */   public boolean isOutput() {
/*     */     return (this.paraType == 4 || this.paraType == 2);
/*     */   }
/*     */   
/*     */   public int getSQLType() {
/*     */     return this.sqlType;
/*     */   }
/*     */   
/*     */   public void setSQLType(int paramInt) {
/*     */     this.sqlType = paramInt;
/*     */   }
/*     */   
/*     */   public int getDataType() {
/*     */     return this.dataType;
/*     */   }
/*     */   
/*     */   public void setDataType(int paramInt) {
/*     */     this.dataType = paramInt;
/*     */   }
/*     */   
/*     */   public int getParaType() {
/*     */     return this.paraType;
/*     */   }
/*     */   
/*     */   public void setParaType(int paramInt) {
/*     */     this.paraType = paramInt;
/*     */   }
/*     */   
/*     */   private static final String EMPTY_STRING = new String();
/*     */   private static final byte[] EMPTY_BYTES = new byte[0];
/*     */   private boolean truncated;
/*     */   private boolean bindMvCol;
/*     */   private boolean bindMvPara;
/*     */   private int sqlType;
/*     */   private int dataType;
/*     */   private int paraType;
/*     */   private int prec;
/*     */   private int scale;
/*     */   private int regSqlType;
/*     */   private int regScale;
/*     */   private UniJDBCObject mValue;
/*     */   
/*     */   public String getString() {
/*     */     if (this.mValue != null)
/*     */       return this.mValue.toString(); 
/*     */     return EMPTY_STRING;
/*     */   }
/*     */   
/*     */   public byte[] getDatabaseValue() {
/*     */     if (this.mValue != null)
/*     */       return this.mValue.toDatabase(); 
/*     */     return EMPTY_BYTES;
/*     */   }
/*     */   
/*     */   public int getPrec() {
/*     */     return this.prec;
/*     */   }
/*     */   
/*     */   public int getScale() {
/*     */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setRegSQLType(int paramInt) {
/*     */     this.regSqlType = paramInt;
/*     */   }
/*     */   
/*     */   public int getRegSQLType() {
/*     */     return this.regSqlType;
/*     */   }
/*     */   
/*     */   public void setRegScale(int paramInt) {
/*     */     this.regScale = paramInt;
/*     */   }
/*     */   
/*     */   public int getRegScale() {
/*     */     return this.regScale;
/*     */   }
/*     */   
/*     */   public UniJDBCParaMarker duplicate() {
/*     */     UniJDBCParaMarker uniJDBCParaMarker = new UniJDBCParaMarker();
/*     */     uniJDBCParaMarker.truncated = this.truncated;
/*     */     uniJDBCParaMarker.bindMvCol = this.bindMvCol;
/*     */     uniJDBCParaMarker.bindMvPara = this.bindMvPara;
/*     */     uniJDBCParaMarker.sqlType = this.sqlType;
/*     */     uniJDBCParaMarker.dataType = this.dataType;
/*     */     uniJDBCParaMarker.paraType = this.paraType;
/*     */     uniJDBCParaMarker.prec = this.prec;
/*     */     uniJDBCParaMarker.scale = this.scale;
/*     */     uniJDBCParaMarker.regSqlType = this.regSqlType;
/*     */     uniJDBCParaMarker.regScale = this.regScale;
/*     */     uniJDBCParaMarker.mValue = this.mValue;
/*     */     return uniJDBCParaMarker;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCParaMarker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */