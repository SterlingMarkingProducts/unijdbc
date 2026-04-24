/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniString;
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
/*     */ public class UniDictionary
/*     */   extends UniFile
/*     */ {
/*     */   public UniDictionary() throws UniFileException {
/*  42 */     throw new UniFileException(88889);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public UniDictionary(UniSession paramUniSession, Object paramObject, int paramInt) throws UniFileException {
/*  48 */     super(paramUniSession, paramObject, paramInt);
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
/*     */   
/*     */   public UniString getAssoc() throws UniFileException {
/*  61 */     return getIndexedField(getRecordID(), 7);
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
/*     */ 
/*     */   
/*     */   public UniString getAssoc(Object paramObject) throws UniFileException {
/*  75 */     return getIndexedField(paramObject, 7);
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
/*     */   
/*     */   public void setAssoc(Object paramObject) throws UniFileException {
/*  88 */     setIndexedField(getRecordID(), paramObject, 7);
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
/*     */ 
/*     */   
/*     */   public void setAssoc(Object paramObject1, Object paramObject2) throws UniFileException {
/* 102 */     setIndexedField(paramObject1, paramObject2, 7);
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
/*     */   
/*     */   public UniString getConv() throws UniFileException {
/* 115 */     return getIndexedField(getRecordID(), 3);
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
/*     */ 
/*     */   
/*     */   public UniString getConv(Object paramObject) throws UniFileException {
/* 129 */     return getIndexedField(paramObject, 3);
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
/*     */   
/*     */   public void setConv(Object paramObject) throws UniFileException {
/* 142 */     setIndexedField(getRecordID(), paramObject, 3);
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
/*     */ 
/*     */   
/*     */   public void setConv(Object paramObject1, Object paramObject2) throws UniFileException {
/* 156 */     setIndexedField(paramObject1, paramObject2, 3);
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
/*     */   
/*     */   public UniString getFormat() throws UniFileException {
/* 169 */     return getIndexedField(getRecordID(), 5);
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
/*     */ 
/*     */   
/*     */   public UniString getFormat(Object paramObject) throws UniFileException {
/* 183 */     return getIndexedField(paramObject, 5);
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
/*     */   
/*     */   public void setFormat(Object paramObject) throws UniFileException {
/* 196 */     setIndexedField(getRecordID(), paramObject, 5);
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
/*     */ 
/*     */   
/*     */   public void setFormat(Object paramObject1, Object paramObject2) throws UniFileException {
/* 210 */     setIndexedField(paramObject1, paramObject2, 5);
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
/*     */   
/*     */   public UniString getLoc() throws UniFileException {
/* 223 */     return getIndexedField(getRecordID(), 2);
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
/*     */ 
/*     */   
/*     */   public UniString getLoc(Object paramObject) throws UniFileException {
/* 237 */     return getIndexedField(paramObject, 2);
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
/*     */   
/*     */   public void setLoc(Object paramObject) throws UniFileException {
/* 250 */     setIndexedField(getRecordID(), paramObject, 2);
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
/*     */ 
/*     */   
/*     */   public void setLoc(Object paramObject1, Object paramObject2) throws UniFileException {
/* 264 */     setIndexedField(paramObject1, paramObject2, 2);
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
/*     */   
/*     */   public UniString getName() throws UniFileException {
/* 277 */     return getIndexedField(getRecordID(), 4);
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
/*     */ 
/*     */   
/*     */   public UniString getName(Object paramObject) throws UniFileException {
/* 291 */     return getIndexedField(paramObject, 4);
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
/*     */   
/*     */   public void setName(Object paramObject) throws UniFileException {
/* 304 */     setIndexedField(getRecordID(), paramObject, 4);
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
/*     */ 
/*     */   
/*     */   public void setName(Object paramObject1, Object paramObject2) throws UniFileException {
/* 318 */     setIndexedField(paramObject1, paramObject2, 4);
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
/*     */   
/*     */   public UniString getSM() throws UniFileException {
/* 331 */     return getIndexedField(getRecordID(), 6);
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
/*     */ 
/*     */   
/*     */   public UniString getSM(Object paramObject) throws UniFileException {
/* 345 */     return getIndexedField(paramObject, 6);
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
/*     */   
/*     */   public void setSM(Object paramObject) throws UniFileException {
/* 358 */     setIndexedField(getRecordID(), paramObject, 6);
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
/*     */ 
/*     */   
/*     */   public void setSM(Object paramObject1, Object paramObject2) throws UniFileException {
/* 372 */     setIndexedField(paramObject1, paramObject2, 6);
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
/*     */ 
/*     */   
/*     */   public UniString getSQLType() throws UniFileException {
/* 386 */     return getIndexedField(getRecordID(), 8);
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
/*     */ 
/*     */   
/*     */   public UniString getSQLType(Object paramObject) throws UniFileException {
/* 400 */     return getIndexedField(paramObject, 8);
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
/*     */   
/*     */   public void setSQLType(Object paramObject) throws UniFileException {
/* 413 */     setIndexedField(getRecordID(), paramObject, 8);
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
/*     */ 
/*     */   
/*     */   public void setSQLType(Object paramObject1, Object paramObject2) throws UniFileException {
/* 427 */     setIndexedField(paramObject1, paramObject2, 8);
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
/*     */   
/*     */   public UniString getType() throws UniFileException {
/* 440 */     return getIndexedField(getRecordID(), 1);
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
/*     */ 
/*     */   
/*     */   public UniString getType(Object paramObject) throws UniFileException {
/* 454 */     return getIndexedField(paramObject, 1);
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
/*     */   
/*     */   public void setType(Object paramObject) throws UniFileException {
/* 467 */     setIndexedField(getRecordID(), paramObject, 1);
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
/*     */ 
/*     */   
/*     */   public void setType(Object paramObject1, Object paramObject2) throws UniFileException {
/* 481 */     setIndexedField(paramObject1, paramObject2, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private UniString getIndexedField(Object paramObject, int paramInt) throws UniFileException {
/* 487 */     return readField(paramObject, paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setIndexedField(Object paramObject1, Object paramObject2, int paramInt) throws UniFileException {
/* 492 */     writeField(paramObject1, paramObject2, paramInt);
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniDictionary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */