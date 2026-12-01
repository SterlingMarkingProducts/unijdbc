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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniConnectionException
/*     */   extends UniException
/*     */ {
/*     */   private static final long serialVersionUID = -1463708666533275315L;
/*     */   
/*     */   UniConnectionException() {
/*  50 */     this.errorType = 11;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   UniConnectionException(int paramInt) {
/*  61 */     super(paramInt);
/*  62 */     this.errorType = 11;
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
/*     */   UniConnectionException(String paramString, int paramInt) {
/*  74 */     super(paramString, paramInt);
/*  75 */     this.errorType = 11;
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
/*     */   UniConnectionException(int paramInt, String paramString) {
/*  87 */     super(paramInt, paramString);
/*  88 */     this.errorType = 11;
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
/*     */   UniConnectionException(String paramString1, String paramString2, int paramInt) {
/* 101 */     super(paramString1, paramString2, paramInt);
/* 102 */     this.errorType = 11;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniConnectionException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */