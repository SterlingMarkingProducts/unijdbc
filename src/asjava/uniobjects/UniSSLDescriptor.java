/*    */ package asjava.uniobjects;
/*    */ 
/*    */ import javax.net.ssl.SSLSession;
/*    */ import javax.net.ssl.SSLSocketFactory;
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
/*    */ public class UniSSLDescriptor
/*    */ {
/*    */   SSLSocketFactory sslSf;
/*    */   String[] cipherSuites;
/* 21 */   SSLSession sslsession = null;
/*    */ 
/*    */ 
/*    */   
/*    */   boolean isHostnameToVerify = false;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public UniSSLDescriptor() {
/* 31 */     this.sslSf = null;
/* 32 */     this.sslsession = null;
/* 33 */     this.cipherSuites = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public UniSSLDescriptor(SSLSocketFactory paramSSLSocketFactory, String[] paramArrayOfString) {
/* 38 */     this.sslSf = paramSSLSocketFactory;
/* 39 */     this.cipherSuites = paramArrayOfString;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setSSLSocketFactory(SSLSocketFactory paramSSLSocketFactory) {
/* 44 */     this.sslSf = paramSSLSocketFactory;
/*    */   }
/*    */ 
/*    */   
/*    */   public SSLSocketFactory getSSLSocketFactory() {
/* 49 */     return this.sslSf;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setEnabledCipherSuites(String[] paramArrayOfString) {
/* 54 */     this.cipherSuites = paramArrayOfString;
/*    */   }
/*    */ 
/*    */   
/*    */   public String[] getEnabledCipherSuites() {
/* 59 */     return this.cipherSuites;
/*    */   }
/*    */ 
/*    */   
/*    */   public SSLSession getSSLSession() {
/* 64 */     return this.sslsession;
/*    */   }
/*    */ 
/*    */   
/*    */   void setSSLSession(SSLSession paramSSLSession) {
/* 69 */     this.sslsession = paramSSLSession;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setHostnameToVerify(boolean paramBoolean) {
/* 74 */     this.isHostnameToVerify = paramBoolean;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isHostnameToVerify() {
/* 79 */     return this.isHostnameToVerify;
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniSSLDescriptor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */