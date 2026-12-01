/*    */ package asjava.uniclientlibs;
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
/*    */ public class UniDynArrayException
/*    */   extends UniException
/*    */ {
/*    */   UniDynArrayException() {
/* 45 */     this.errorType = 2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   UniDynArrayException(int paramInt) {
/* 56 */     super(paramInt);
/* 57 */     this.errorType = 2;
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
/*    */   UniDynArrayException(String paramString, int paramInt) {
/* 69 */     super(paramString, paramInt);
/* 70 */     this.errorType = 2;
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
/*    */   UniDynArrayException(int paramInt, String paramString) {
/* 82 */     super(paramInt, paramString);
/* 83 */     this.errorType = 2;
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
/*    */   UniDynArrayException(String paramString1, String paramString2, int paramInt) {
/* 96 */     super(paramString1, paramString2, paramInt);
/* 97 */     this.errorType = 2;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniDynArrayException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */