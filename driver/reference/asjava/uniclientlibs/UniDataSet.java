/*      */ package asjava.uniclientlibs;
/*      */ 
/*      */ import asjava.uniobjects.UniJava;
/*      */ import java.io.Serializable;
/*      */ import java.util.NoSuchElementException;
/*      */ import java.util.Vector;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class UniDataSet
/*      */   implements Serializable
/*      */ {
/*      */   private static final long serialVersionUID = 2811056869500396258L;
/*      */   private static final int DEFAULT_FORMAT = 0;
/*      */   private static final int NOT_FOUND = -1;
/*      */   private int currentRow;
/*      */   private int LAST_ROW;
/*      */   protected int formatType;
/*      */   protected Vector rowSet;
/*      */   protected UniConnection uniConnection;
/*      */   
/*      */   public UniDataSet(Object paramObject) {
/*      */     this(paramObject, UniTokens.AT_FM);
/*      */   }
/*      */   
/*      */   public UniDataSet(Object paramObject, String paramString) {
/*      */     this();
/*      */     String str;
/*      */     if (paramObject == null) {
/*      */       str = new String();
/*      */     } else {
/*      */       str = paramObject.toString();
/*      */     } 
/*      */     UniStringTokenizer uniStringTokenizer = new UniStringTokenizer(str, paramString);
/*      */     int i = uniStringTokenizer.countTokens();
/*      */     for (byte b = 0; b < i; b++) {
/*      */       UniRecord uniRecord = new UniRecord(uniStringTokenizer.nextToken());
/*      */       append(uniRecord);
/*      */     } 
/*      */   }
/*      */   
/*      */   public UniDataSet() {
/* 1036 */     this.currentRow = 0;
/*      */     
/* 1038 */     this.LAST_ROW = 0;
/*      */     
/* 1040 */     this.formatType = 0;
/*      */     
/* 1042 */     this.rowSet = new Vector();
/*      */     
/* 1044 */     this.uniConnection = null; this.formatType = 0; } public UniDataSet(UniConnection paramUniConnection) { this.currentRow = 0; this.LAST_ROW = 0; this.formatType = 0; this.rowSet = new Vector(); this.uniConnection = null; this.formatType = 0; this.uniConnection = paramUniConnection; } public UniDataSet(UniDynArray paramUniDynArray) { this.currentRow = 0; this.LAST_ROW = 0; this.formatType = 0; this.rowSet = new Vector(); this.uniConnection = null; int i = paramUniDynArray.dcount(); this.uniConnection = paramUniDynArray.uniConnection; for (byte b = 0; b < i; b++) { UniRecord uniRecord = new UniRecord(paramUniDynArray.extract(b + 1)); append(uniRecord); }  } public UniDataSet(UniDataSet paramUniDataSet, UniDynArray paramUniDynArray1, UniDynArray paramUniDynArray2, UniDynArray paramUniDynArray3, int paramInt) { this.currentRow = 0; this.LAST_ROW = 0; this.formatType = 0; this.rowSet = new Vector(); this.uniConnection = null;
/*      */     this.formatType = paramUniDataSet.formatType;
/*      */     this.uniConnection = paramUniDataSet.uniConnection;
/*      */     if (paramUniDynArray1 == null)
/*      */       paramUniDynArray1 = new UniDynArray(paramUniDataSet.uniConnection); 
/*      */     if (paramUniDynArray2 == null)
/*      */       paramUniDynArray2 = new UniDynArray(paramUniDataSet.uniConnection); 
/*      */     if (paramUniDynArray3 == null)
/*      */       paramUniDynArray3 = new UniDynArray(paramUniDataSet.uniConnection); 
/*      */     UniDynArray uniDynArray = paramUniDataSet.getIDSetUniDynArray();
/*      */     byte b = paramUniDynArray1.getMarkByte(0);
/*      */     UniByteArrayTokenizer uniByteArrayTokenizer1 = new UniByteArrayTokenizer(uniDynArray.getBytes(), b);
/*      */     UniByteArrayTokenizer uniByteArrayTokenizer2 = new UniByteArrayTokenizer(paramUniDynArray1.getBytes(), b);
/*      */     UniByteArrayTokenizer uniByteArrayTokenizer3 = new UniByteArrayTokenizer(paramUniDynArray2.getBytes(), b);
/*      */     UniByteArrayTokenizer uniByteArrayTokenizer4 = new UniByteArrayTokenizer(paramUniDynArray3.getBytes(), b);
/*      */     int i = paramUniDataSet.getRowCount();
/*      */     for (byte b1 = 0; b1 < i; b1++) {
/*      */       try {
/*      */         UniString uniString = new UniString(this.uniConnection, uniByteArrayTokenizer3.nextToken());
/*      */         int k = Integer.parseInt(uniString.toString());
/*      */         uniString = new UniString(this.uniConnection, uniByteArrayTokenizer4.nextToken());
/*      */         int j = Integer.parseInt(uniString.toString());
/*      */         uniString = new UniString(this.uniConnection, uniByteArrayTokenizer2.nextToken());
/*      */         UniRecord uniRecord = new UniRecord(new UniString(this.uniConnection, uniByteArrayTokenizer1.nextToken()), uniString, j);
/*      */         uniRecord.setReturnCode(k);
/*      */         append(uniRecord);
/*      */       } catch (NoSuchElementException noSuchElementException) {
/*      */         UniRecord uniRecord = new UniRecord("", "", -1);
/*      */         append(uniRecord);
/*      */       } 
/*      */     }  }
/*      */ 
/*      */   
/*      */   public boolean absolute(int paramInt) {
/*      */     if (paramInt < 0) {
/*      */       this.currentRow = getRowCount() + paramInt;
/*      */     } else {
/*      */       this.currentRow = paramInt;
/*      */     } 
/*      */     if (this.currentRow < 0) {
/*      */       first();
/*      */       return false;
/*      */     } 
/*      */     if (this.currentRow >= getRowCount()) {
/*      */       afterLast();
/*      */       return false;
/*      */     } 
/*      */     return true;
/*      */   }
/*      */   
/*      */   public void afterLast() {
/*      */     this.currentRow = getRowCount();
/*      */   }
/*      */   
/*      */   public boolean append(Object paramObject) {
/*      */     return append(paramObject, "");
/*      */   }
/*      */   
/*      */   public boolean append(Object paramObject1, Object paramObject2) {
/*      */     UniRecord uniRecord = new UniRecord(paramObject1, paramObject2);
/*      */     return append(uniRecord);
/*      */   }
/*      */   
/*      */   public boolean append(UniRecord paramUniRecord) {
/*      */     return insert(getRowCount() + 1, paramUniRecord);
/*      */   }
/*      */   
/*      */   public void close() {
/*      */     first();
/*      */     this.formatType = 0;
/*      */     this.LAST_ROW = 0;
/*      */     this.rowSet.removeAllElements();
/*      */   }
/*      */   
/*      */   public boolean deleteRow() {
/*      */     return deleteRow(this.currentRow);
/*      */   }
/*      */   
/*      */   public boolean deleteRow(int paramInt) {
/*      */     if (getRowCount() == 0)
/*      */       return false; 
/*      */     if (paramInt < 0)
/*      */       paramInt = 0; 
/*      */     if (paramInt >= getRowCount())
/*      */       paramInt = getRowCount() - 1; 
/*      */     this.rowSet.removeElementAt(paramInt);
/*      */     this.LAST_ROW--;
/*      */     return true;
/*      */   }
/*      */   
/*      */   public boolean deleteRow(String paramString) {
/*      */     int i = findRow(paramString);
/*      */     if (i < 0)
/*      */       return false; 
/*      */     return deleteRow(i);
/*      */   }
/*      */   
/*      */   public int findRow(String paramString) {
/*      */     byte b;
/*      */     for (b = 0; b < getRowCount(); b++) {
/*      */       UniRecord uniRecord = this.rowSet.elementAt(b);
/*      */       UniDynArray uniDynArray = uniRecord.getRecordID();
/*      */       if (uniDynArray.equals(paramString))
/*      */         break; 
/*      */     } 
/*      */     if (b >= getRowCount())
/*      */       return -1; 
/*      */     return b;
/*      */   }
/*      */   
/*      */   public void first() {
/*      */     this.currentRow = 0;
/*      */   }
/*      */   
/*      */   public int getCurrentRow() {
/*      */     return this.currentRow;
/*      */   }
/*      */   
/*      */   public String getDataSet() {
/*      */     StringBuffer stringBuffer = new StringBuffer();
/*      */     int i = getRowCount();
/*      */     for (byte b = 0; b < i; b++) {
/*      */       UniRecord uniRecord = this.rowSet.elementAt(b);
/*      */       stringBuffer.append(uniRecord.getRecord());
/*      */       if (b != i - 1)
/*      */         stringBuffer.append(UniTokens.AT_IM); 
/*      */     } 
/*      */     return stringBuffer.toString();
/*      */   }
/*      */   
/*      */   public UniDynArray getDataSetUniDynArray() {
/*      */     UniDynArray uniDynArray = new UniDynArray(this.uniConnection);
/*      */     int i = getRowCount();
/*      */     for (byte b = 0; b < i; b++) {
/*      */       UniRecord uniRecord = this.rowSet.elementAt(b);
/*      */       uniDynArray.append(uniRecord.getRecord());
/*      */       if (b != i - 1)
/*      */         uniDynArray.append(uniDynArray.getMarkByte(0)); 
/*      */     } 
/*      */     return uniDynArray;
/*      */   }
/*      */   
/*      */   public String getIDSet() {
/*      */     StringBuffer stringBuffer = new StringBuffer();
/*      */     int i = getRowCount();
/*      */     for (byte b = 0; b < i; b++) {
/*      */       UniRecord uniRecord = this.rowSet.elementAt(b);
/*      */       stringBuffer.append(uniRecord.getRecordID());
/*      */       if (b != i - 1)
/*      */         stringBuffer.append(UniTokens.AT_IM); 
/*      */     } 
/*      */     return stringBuffer.toString();
/*      */   }
/*      */   
/*      */   public UniDynArray getIDSetUniDynArray() {
/*      */     UniDynArray uniDynArray = new UniDynArray(this.uniConnection);
/*      */     int i = getRowCount();
/*      */     for (byte b = 0; b < i; b++) {
/*      */       UniRecord uniRecord = this.rowSet.elementAt(b);
/*      */       uniDynArray.append(uniRecord.getRecordID());
/*      */       if (b != i - 1)
/*      */         uniDynArray.append(uniDynArray.getMarkByte(0)); 
/*      */     } 
/*      */     return uniDynArray;
/*      */   }
/*      */   
/*      */   String getString() {
/*      */     return getString(this.currentRow);
/*      */   }
/*      */   
/*      */   public String getString(int paramInt) {
/*      */     if (paramInt < 0)
/*      */       paramInt = 0; 
/*      */     if (paramInt >= getRowCount())
/*      */       paramInt = getRowCount() - 1; 
/*      */     UniRecord uniRecord = this.rowSet.elementAt(this.currentRow);
/*      */     return uniRecord.toString();
/*      */   }
/*      */   
/*      */   public String getString(String paramString) {
/*      */     int i = findRow(paramString);
/*      */     return getString(i);
/*      */   }
/*      */   
/*      */   public UniDynArray getUniDynArray() {
/*      */     return getUniDynArray(this.currentRow);
/*      */   }
/*      */   
/*      */   public UniDynArray getUniDynArray(int paramInt) {
/*      */     if (paramInt < 0)
/*      */       paramInt = 0; 
/*      */     if (paramInt >= getRowCount())
/*      */       paramInt = getRowCount() - 1; 
/*      */     UniRecord uniRecord = this.rowSet.elementAt(paramInt);
/*      */     return uniRecord.toUniDynArray();
/*      */   }
/*      */   
/*      */   public UniDynArray getUniDynArray(String paramString) {
/*      */     int i = findRow(paramString);
/*      */     return getUniDynArray(i);
/*      */   }
/*      */   
/*      */   public UniRecord getUniRecord() {
/*      */     return getUniRecord(this.currentRow);
/*      */   }
/*      */   
/*      */   public UniRecord getUniRecord(int paramInt) {
/*      */     if (paramInt < 0)
/*      */       paramInt = 0; 
/*      */     if (paramInt >= getRowCount())
/*      */       paramInt = getRowCount() - 1; 
/*      */     return this.rowSet.elementAt(paramInt);
/*      */   }
/*      */   
/*      */   public UniRecord getUniRecord(String paramString) {
/*      */     int i = findRow(paramString);
/*      */     return getUniRecord(i);
/*      */   }
/*      */   
/*      */   public UniString getUniString() {
/*      */     return getUniString(this.currentRow);
/*      */   }
/*      */   
/*      */   public UniString getUniString(int paramInt) {
/*      */     if (paramInt < 0)
/*      */       paramInt = 0; 
/*      */     if (paramInt >= getRowCount())
/*      */       paramInt = getRowCount() - 1; 
/*      */     UniRecord uniRecord = this.rowSet.elementAt(paramInt);
/*      */     return uniRecord.toUniString();
/*      */   }
/*      */   
/*      */   public UniString getUniString(String paramString) {
/*      */     int i = findRow(paramString);
/*      */     return getUniString(i);
/*      */   }
/*      */   
/*      */   public int getRowCount() {
/*      */     return this.LAST_ROW;
/*      */   }
/*      */   
/*      */   public boolean insert(Object paramObject) {
/*      */     return insert(this.currentRow, paramObject);
/*      */   }
/*      */   
/*      */   public boolean insert(int paramInt, Object paramObject) {
/*      */     return insert(paramInt, paramObject, "");
/*      */   }
/*      */   
/*      */   public boolean insert(Object paramObject1, Object paramObject2) {
/*      */     return insert(this.currentRow, paramObject1, paramObject2);
/*      */   }
/*      */   
/*      */   public boolean insert(int paramInt, Object paramObject1, Object paramObject2) {
/*      */     UniRecord uniRecord = new UniRecord(paramObject1, paramObject2);
/*      */     return insert(paramInt, uniRecord);
/*      */   }
/*      */   
/*      */   public boolean insert(UniRecord paramUniRecord) {
/*      */     return insert(this.currentRow, paramUniRecord);
/*      */   }
/*      */   
/*      */   public boolean insert(int paramInt, UniRecord paramUniRecord) {
/*      */     if (paramInt < 0)
/*      */       paramInt = 0; 
/*      */     UniJava.uniLog("UniDynArray Set Indexer and Set Value is " + paramUniRecord.toString());
/*      */     if (paramInt > getRowCount()) {
/*      */       this.rowSet.addElement(paramUniRecord);
/*      */     } else {
/*      */       this.rowSet.insertElementAt(paramUniRecord, paramInt);
/*      */     } 
/*      */     this.LAST_ROW++;
/*      */     return true;
/*      */   }
/*      */   
/*      */   public boolean isAfterLast() {
/*      */     if (this.currentRow >= getRowCount())
/*      */       return true; 
/*      */     return false;
/*      */   }
/*      */   
/*      */   public boolean isBeforeFirst() {
/*      */     if (this.currentRow < 0)
/*      */       return true; 
/*      */     return false;
/*      */   }
/*      */   
/*      */   public boolean isFirst() {
/*      */     if (this.currentRow == 0)
/*      */       return true; 
/*      */     return false;
/*      */   }
/*      */   
/*      */   public boolean isLast() {
/*      */     if (this.currentRow == getRowCount() - 1)
/*      */       return true; 
/*      */     return false;
/*      */   }
/*      */   
/*      */   public void last() {
/*      */     this.currentRow = getRowCount() - 1;
/*      */   }
/*      */   
/*      */   public boolean next() {
/*      */     this.currentRow++;
/*      */     if (this.currentRow >= getRowCount()) {
/*      */       afterLast();
/*      */       return false;
/*      */     } 
/*      */     return true;
/*      */   }
/*      */   
/*      */   public boolean previous() {
/*      */     this.currentRow--;
/*      */     if (this.currentRow < 0) {
/*      */       first();
/*      */       return false;
/*      */     } 
/*      */     return true;
/*      */   }
/*      */   
/*      */   public boolean relative(int paramInt) {
/*      */     this.currentRow += paramInt;
/*      */     if (this.currentRow < 0) {
/*      */       first();
/*      */       return false;
/*      */     } 
/*      */     if (this.currentRow >= getRowCount()) {
/*      */       afterLast();
/*      */       return false;
/*      */     } 
/*      */     return true;
/*      */   }
/*      */   
/*      */   public boolean setIndex(int paramInt) {
/*      */     if (paramInt < 0 || paramInt >= getRowCount())
/*      */       return false; 
/*      */     this.currentRow = paramInt;
/*      */     return true;
/*      */   }
/*      */   
/*      */   public String toString() {
/*      */     StringBuffer stringBuffer = new StringBuffer();
/*      */     int i = getRowCount();
/*      */     for (byte b = 0; b < i; b++) {
/*      */       UniRecord uniRecord = this.rowSet.elementAt(b);
/*      */       stringBuffer.append(uniRecord.toString());
/*      */     } 
/*      */     return stringBuffer.toString();
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniDataSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */