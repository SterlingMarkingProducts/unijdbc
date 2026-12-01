/*     */ package asjava.uniclientlibs;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniRecord
/*     */   extends UniDynArray
/*     */   implements Serializable
/*     */ {
/*     */   UniDynArray recID;
/*     */   UniDynArray recData;
/*     */   
/*     */   public UniRecord() {
/*  49 */     this("");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniRecord(Object paramObject) {
/*  60 */     this(paramObject, "");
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
/*     */   public UniRecord(Object paramObject1, Object paramObject2) {
/*  72 */     this(paramObject1, paramObject2, 0);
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
/*     */   
/*     */   public UniRecord(Object paramObject1, Object paramObject2, int paramInt) {
/*  87 */     super(paramObject2);
/*  88 */     setRecordID(paramObject1);
/*  89 */     setRecord(paramObject2);
/*  90 */     setStatus(paramInt);
/*  91 */     this.uniReturnCode = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected UniRecord(UniString paramUniString) {
/*  99 */     this(paramUniString, (UniString)null, 0);
/* 100 */     this.uniConnection = paramUniString.uniConnection;
/* 101 */     if (this.uniConnection != null) {
/* 102 */       setMarks(this.uniConnection.getByteMarks());
/* 103 */       setEncoding(this.uniConnection.getEncoding());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected UniRecord(UniString paramUniString1, UniString paramUniString2) {
/* 110 */     this(paramUniString1, paramUniString2, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public UniRecord(UniString paramUniString1, UniString paramUniString2, int paramInt) {
/* 115 */     super(paramUniString2);
/* 116 */     setRecordID(paramUniString1);
/* 117 */     setRecord(paramUniString2);
/* 118 */     setStatus(paramInt);
/* 119 */     this.uniReturnCode = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniDynArray getRecordID() {
/* 130 */     return this.recID;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniDynArray getRecord() {
/* 141 */     return this.recData;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int returnCode() {
/* 152 */     return this.uniReturnCode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int status() {
/* 163 */     return this.uniStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRecordID(Object paramObject) {
/* 174 */     if (paramObject != null)
/*     */     {
/* 176 */       if (paramObject instanceof UniString) {
/* 177 */         setRecordID(new UniDynArray((UniString)paramObject));
/*     */       } else {
/* 179 */         this.recID = new UniDynArray(paramObject.toString());
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRecordID(UniDynArray paramUniDynArray) {
/* 191 */     if (paramUniDynArray != null) {
/* 192 */       this.recID = new UniDynArray(paramUniDynArray);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRecord(Object paramObject) {
/* 203 */     if (paramObject != null)
/*     */     {
/* 205 */       if (paramObject instanceof UniString) {
/* 206 */         setRecord(new UniDynArray((UniString)paramObject));
/*     */       } else {
/* 208 */         String str = paramObject.toString();
/*     */         
/* 210 */         setValue(str);
/* 211 */         this.recData = new UniDynArray(str);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRecord(UniDynArray paramUniDynArray) {
/* 224 */     if (paramUniDynArray != null) {
/*     */       
/* 226 */       setValue(paramUniDynArray);
/* 227 */       this.recData = new UniDynArray(paramUniDynArray);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRecord(String paramString) {
/* 239 */     if (paramString != null) {
/*     */       
/* 241 */       setValue(paramString);
/* 242 */       this.recData = new UniDynArray(paramString);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setReturnCode(int paramInt) {
/* 254 */     this.uniReturnCode = paramInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatus(int paramInt) {
/* 265 */     this.uniStatus = paramInt;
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
/*     */   public String toString() {
/* 277 */     return toUniString().toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniDynArray toUniDynArray() {
/* 288 */     return new UniDynArray(toUniString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UniString toUniString() {
/* 299 */     UniString uniString = new UniString(this.recID);
/* 300 */     uniString.append(uniString.getMarkByte(0));
/* 301 */     uniString.append(this.recData);
/* 302 */     return uniString;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniRecord.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */