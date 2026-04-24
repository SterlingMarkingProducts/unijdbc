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
/*     */ public class UniStringTokenizer
/*     */ {
/*     */   String uniString;
/*     */   String delimiter;
/*     */   int curPos;
/*     */   int maxPos;
/*     */   
/*     */   public UniStringTokenizer(Object paramObject) {
/*  43 */     this(paramObject, " ");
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
/*     */   public UniStringTokenizer(Object paramObject1, Object paramObject2) {
/* 139 */     this.uniString = "";
/* 140 */     this.delimiter = "";
/* 141 */     this.curPos = 0;
/* 142 */     this.maxPos = 0;
/*     */     resetTokenizer();
/*     */     if (paramObject1 != null) {
/*     */       this.uniString = paramObject1.toString();
/*     */     } else {
/*     */       this.uniString = new String();
/*     */     } 
/*     */     if (paramObject2 == null) {
/*     */       this.delimiter = new String(" ");
/*     */     } else {
/*     */       this.delimiter = paramObject2.toString();
/*     */     } 
/*     */     this.maxPos = this.uniString.length();
/*     */   }
/*     */   
/*     */   public int countTokens() {
/*     */     byte b1 = 0;
/*     */     byte b2 = 1;
/*     */     while (b1 < this.maxPos) {
/*     */       if (this.delimiter.indexOf(this.uniString.charAt(b1)) >= 0)
/*     */         b2++; 
/*     */       b1++;
/*     */     } 
/*     */     return b2;
/*     */   }
/*     */   
/*     */   public boolean hasMoreTokens() {
/*     */     if (this.curPos == -1)
/*     */       return false; 
/*     */     return (this.curPos <= this.maxPos);
/*     */   }
/*     */   
/*     */   public String nextToken() {
/*     */     if (!hasMoreTokens())
/*     */       return null; 
/*     */     int i = this.curPos;
/*     */     while (this.curPos < this.maxPos && this.delimiter.indexOf(this.uniString.charAt(this.curPos)) < 0)
/*     */       this.curPos++; 
/*     */     String str = this.uniString.substring(i, this.curPos);
/*     */     this.curPos++;
/*     */     return str;
/*     */   }
/*     */   
/*     */   public void resetTokenizer() {
/*     */     this.curPos = 0;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniStringTokenizer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */