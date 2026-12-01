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
/*    */ public class UniByteArrayTokenizer
/*    */ {
/*    */   byte[] bytes;
/*    */   byte delimiter;
/*    */   int curPos;
/*    */   int maxPos;
/*    */   
/*    */   public UniByteArrayTokenizer(byte[] paramArrayOfbyte, byte paramByte) {
/* 71 */     this.bytes = null;
/*    */     
/* 73 */     this.delimiter = 32;
/*    */     
/* 75 */     this.curPos = 0;
/*    */     
/* 77 */     this.maxPos = 0;
/*    */     this.bytes = paramArrayOfbyte;
/*    */     this.delimiter = paramByte;
/*    */     this.maxPos = paramArrayOfbyte.length;
/*    */   }
/*    */   
/*    */   public int countTokens() {
/*    */     byte b1 = 0;
/*    */     byte b2 = 1;
/*    */     while (b1 < this.maxPos) {
/*    */       if (this.bytes[b1++] == this.delimiter)
/*    */         b2++; 
/*    */     } 
/*    */     return b2;
/*    */   }
/*    */   
/*    */   public boolean hasMoreTokens() {
/*    */     if (this.curPos == -1)
/*    */       return false; 
/*    */     return (this.curPos <= this.maxPos);
/*    */   }
/*    */   
/*    */   public byte[] nextToken() {
/*    */     if (!hasMoreTokens())
/*    */       return null; 
/*    */     int i = this.curPos;
/*    */     while (this.curPos < this.maxPos && this.bytes[this.curPos] != this.delimiter)
/*    */       this.curPos++; 
/*    */     byte[] arrayOfByte = UniString.subByteArray(this.bytes, i, this.curPos);
/*    */     this.curPos++;
/*    */     return arrayOfByte;
/*    */   }
/*    */   
/*    */   public void resetTokenizer() {
/*    */     this.curPos = 0;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniByteArrayTokenizer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */