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
/*    */ public class UniStringException
/*    */   extends UniException
/*    */ {
/*    */   UniStringException() {
/* 45 */     this.errorType = 1;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   UniStringException(int paramInt) {
/* 56 */     super(paramInt);
/* 57 */     this.errorType = 1;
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
/*    */   UniStringException(String paramString, int paramInt) {
/* 69 */     super(paramString, paramInt);
/* 70 */     this.errorType = 1;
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
/*    */   UniStringException(int paramInt, String paramString) {
/* 82 */     super(paramInt, paramString);
/* 83 */     this.errorType = 1;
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
/*    */   UniStringException(String paramString1, String paramString2, int paramInt) {
/* 96 */     super(paramString1, paramString2, paramInt);
/* 97 */     this.errorType = 1;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniStringException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */