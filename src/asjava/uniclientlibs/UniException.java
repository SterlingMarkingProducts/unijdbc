/*     */ package asjava.uniclientlibs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniException
/*     */   extends Exception
/*     */ {
/*     */   public static final int UNICLIENTLIBS_EXCEPTION = 0;
/*     */   public static final int UNISTRING_EXCEPTION = 1;
/*     */   public static final int UNIDYNARRAY_EXCEPTION = 2;
/*     */   public static final int UNICOMMAND_EXCEPTION = 3;
/*     */   public static final int UNIFILE_EXCEPTION = 4;
/*     */   public static final int UNINLS_EXCEPTION = 5;
/*     */   public static final int UNISELECTLIST_EXCEPTION = 6;
/*     */   public static final int UNISEQUENTIALFILE_EXCEPTION = 7;
/*     */   public static final int UNISESSION_EXCEPTION = 8;
/*     */   public static final int UNISUBROUTINE_EXCEPTION = 9;
/*     */   public static final int UNITRANSACTION_EXCEPTION = 10;
/*     */   public static final int UNICONNECTION_EXCEPTION = 11;
/*     */   public static final int UNIDATASET_EXCEPTION = 12;
/*     */   public static final int UNIXML_EXCEPTION = 13;
/*     */   private static final String U2_BANNER = "[ROCKET U2]";
/*     */   private static final String UNIOBJECT_BANNER = "[UniObjects for Java]";
/*     */   
/*     */   public UniException() {}
/*     */   
/*     */   public UniException(int paramInt) {
/*  58 */     super(UniErrorMessage.getErrorMessage(paramInt));
/*  59 */     this.errorCode = paramInt;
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
/*     */   public UniException(String paramString, int paramInt) {
/*  72 */     super(paramString);
/*  73 */     this.errorCode = paramInt;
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
/*     */   public UniException(int paramInt, String paramString) {
/*  87 */     super(UniErrorMessage.getErrorMessage(paramInt, paramString));
/*  88 */     this.errorCode = paramInt;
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
/*     */   public UniException(String paramString1, String paramString2, int paramInt) {
/* 101 */     this(paramString2, paramInt);
/* 102 */     this.uniClassName = paramString1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getErrorCode() {
/* 113 */     return this.errorCode;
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
/*     */   public String getExtendedMessage() {
/* 125 */     return "[ROCKET U2][UniObjects for Java][" + 
/* 126 */       getErrorTypeText() + "][ErrorCode: " + 
/* 127 */       getErrorCode() + "]" + 
/* 128 */       getMessage();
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
/*     */   public int getErrorType() {
/* 140 */     return this.errorType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getErrorTypeText() {
/* 151 */     switch (getErrorType()) {
/*     */       
/*     */       case 0:
/* 154 */         return new String("UniClientLibs Generic Exception");
/*     */       case 1:
/* 156 */         return new String("UniString Exception");
/*     */       case 2:
/* 158 */         return new String("UniDynArray Exception");
/*     */       case 3:
/* 160 */         return new String("UniCommand Exception");
/*     */       case 4:
/* 162 */         return new String("UniFile Exception");
/*     */       case 5:
/* 164 */         return new String("UniNLS Exception");
/*     */       case 6:
/* 166 */         return new String("UniSelectList Exception");
/*     */       case 7:
/* 168 */         return new String("UniSequentialFile Exception");
/*     */       case 8:
/* 170 */         return new String("UniSession Exception");
/*     */       case 9:
/* 172 */         return new String("UniSubroutine Exception");
/*     */       case 10:
/* 174 */         return new String("UniTransaction Exception");
/*     */       case 11:
/* 176 */         return new String("UniConnection Exception");
/*     */       case 12:
/* 178 */         return new String("UniDataSet Exception");
/*     */       case 13:
/* 180 */         return new String("UniXML Exception");
/*     */     } 
/* 182 */     return new String("Unknown Error Type");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 204 */   private int errorCode = 0;
/* 205 */   private String uniClassName = null;
/* 206 */   protected int errorType = 0;
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */