/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.sql.ResultSetMetaData;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Vector;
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
/*     */ public class UniJDBCClientResultSet
/*     */   extends UniJDBCResultSetImpl
/*     */ {
/*     */   private UniJDBCResultSetMetaData mRsMetaData;
/*     */   private Vector mRows;
/*     */   private int mColumnCount;
/*     */   private int mCurrentIndex;
/*     */   private UniJDBCObject[] mCurrentRow;
/*     */   
/*     */   public UniJDBCClientResultSet(UniJDBCConnection paramUniJDBCConnection, UniJDBCResultSetMetaData paramUniJDBCResultSetMetaData) throws SQLException {
/*  32 */     super(paramUniJDBCConnection);
/*  33 */     this.mRsMetaData = paramUniJDBCResultSetMetaData;
/*     */     
/*  35 */     this.mRows = new Vector();
/*  36 */     this.mColumnCount = this.mRsMetaData.getColumnCount();
/*  37 */     this.mCurrentIndex = -1;
/*  38 */     this.mCurrentRow = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCObject[] createRow() {
/*  44 */     UniJDBCObject[] arrayOfUniJDBCObject = new UniJDBCObject[this.mColumnCount];
/*  45 */     this.mRows.addElement(arrayOfUniJDBCObject);
/*     */     
/*  47 */     return arrayOfUniJDBCObject;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/*  53 */     super.reset();
/*  54 */     this.mCurrentRow = null;
/*  55 */     this.mCurrentIndex = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean next() throws SQLException {
/*  62 */     if (this.mCurrentIndex + 1 >= this.mRows.size()) {
/*  63 */       this.mCurrentRow = null;
/*  64 */       return false;
/*     */     } 
/*  66 */     this.mCurrentIndex++;
/*     */     
/*  68 */     this.mCurrentRow = this.mRows.elementAt(this.mCurrentIndex);
/*     */     
/*  70 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void getColumnValue(int paramInt) throws SQLException {
/*  77 */     if (this.mCurrentRow == null)
/*     */     {
/*  79 */       throw this.mMsgFactory.createException(951050);
/*     */     }
/*  81 */     if (paramInt < 1 || paramInt > this.mColumnCount)
/*     */     {
/*  83 */       throw this.mMsgFactory.createException(951052);
/*     */     }
/*     */     
/*  86 */     this.mLastColumn = this.mCurrentRow[paramInt - 1];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void getColumnValue(String paramString) throws SQLException {
/*  93 */     int i = this.mRsMetaData.getColumnIndex(paramString);
/*  94 */     getColumnValue(i);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ResultSetMetaData getMetaData() throws SQLException {
/* 100 */     return this.mRsMetaData;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCClientResultSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */