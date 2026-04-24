/*    */ package asjava.uniobjects;
/*    */ 
/*    */ import asjava.uniclientlibs.UniException;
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
/*    */ public class UniSequentialFileException
/*    */   extends UniException
/*    */ {
/*    */   UniSequentialFileException() {
/* 47 */     this.errorType = 7;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   UniSequentialFileException(int paramInt) {
/* 58 */     super(paramInt);
/* 59 */     this.errorType = 7;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   UniSequentialFileException(String paramString, int paramInt) {
/* 71 */     super(paramString, paramInt);
/* 72 */     this.errorType = 7;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   UniSequentialFileException(int paramInt, String paramString) {
/* 84 */     super(paramInt, paramString);
/* 85 */     this.errorType = 7;
/*    */   }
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
/*    */   UniSequentialFileException(String paramString1, String paramString2, int paramInt) {
/* 98 */     super(paramString1, paramString2, paramInt);
/* 99 */     this.errorType = 7;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniSequentialFileException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */