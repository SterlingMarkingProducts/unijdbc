/*    */ package asjava.uniclientlibs;
/*    */ 
/*    */ import asjava.uniobjects.UniSession;
/*    */ 
/*    */ public class UniContext
/*    */ {
/*    */   String hostName;
/*    */   String account;
/*    */   
/*    */   public UniContext(UniSession paramUniSession) {
/* 11 */     this(paramUniSession.getHostName(), paramUniSession.accountPath, paramUniSession.userName);
/*    */   } String userId;
/*    */   public UniContext() {}
/*    */   public UniContext(String paramString1, String paramString2, String paramString3) {
/* 15 */     this.hostName = paramString1;
/* 16 */     this.account = paramString2;
/* 17 */     this.userId = paramString3;
/*    */   }
/*    */   
/*    */   public String getHostName() {
/* 21 */     return this.hostName;
/*    */   }
/*    */   public void setHostName(String paramString) {
/* 24 */     this.hostName = paramString;
/*    */   }
/*    */   public String getAccount() {
/* 27 */     return this.account;
/*    */   }
/*    */   public void setAccount(String paramString) {
/* 30 */     this.account = paramString;
/*    */   }
/*    */   public String getUserId() {
/* 33 */     return this.userId;
/*    */   }
/*    */   public void setUserId(String paramString) {
/* 36 */     this.userId = paramString;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 41 */     return UniUtils.getContextInfo(this);
/*    */   }
/*    */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */