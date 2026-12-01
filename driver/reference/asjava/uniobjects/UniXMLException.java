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
/*    */ public class UniXMLException
/*    */   extends UniException
/*    */ {
/*    */   UniXMLException() {
/* 46 */     this.errorType = 13;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   UniXMLException(int paramInt) {
/* 57 */     super(paramInt);
/* 58 */     this.errorType = 13;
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
/*    */   UniXMLException(String paramString, int paramInt) {
/* 70 */     super(paramString, paramInt);
/* 71 */     this.errorType = 13;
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
/*    */   UniXMLException(int paramInt, String paramString) {
/* 83 */     super(paramInt, paramString);
/* 84 */     this.errorType = 13;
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
/*    */   UniXMLException(String paramString1, String paramString2, int paramInt) {
/* 97 */     super(paramString1, paramString2, paramInt);
/* 98 */     this.errorType = 13;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniXMLException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */