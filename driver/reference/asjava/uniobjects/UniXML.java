/*     */ package asjava.uniobjects;
/*     */ 
/*     */ import asjava.uniclientlibs.UniErrorMessage;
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
/*     */ public class UniXML
/*     */   extends UniBase
/*     */ {
/*     */   public UniXML() throws UniXMLException {
/*  46 */     throw new UniXMLException(88889);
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
/*     */   public UniXML(UniSession paramUniSession) throws UniXMLException {
/*  59 */     this; this.logger.finer("Enter", new Object[] { "<init>" });
/*     */     
/*  61 */     if (paramUniSession == null)
/*  62 */       throw new UniXMLException(39120); 
/*  63 */     this.uniParentSession = paramUniSession;
/*  64 */     this.uniConnection = this.uniParentSession.connection;
/*     */     
/*  66 */     this; this.logger.finer("Exit", new Object[] { "<init>" });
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
/*     */   public String getXML() {
/*  78 */     this.logger.finer("Enter", new Object[] { "getXML" });
/*  79 */     this.logger.finer("Exit: xml = {0}", new Object[] { strXml, "getXML" });
/*  80 */     return strXml;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setXML(String paramString) {
/*  90 */     this.logger.finer("Enter: axml = {0}", new Object[] { paramString, "setXML" });
/*  91 */     strXml = paramString;
/*  92 */     this.logger.finer("Exit", new Object[] { "setXML" });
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
/*     */   public String getXsd() {
/* 105 */     this.logger.finer("Enter", new Object[] { "getXsd" });
/* 106 */     this.logger.finer("Exit: strXsd = {0}", new Object[] { strXsd, "getXsd" });
/* 107 */     return strXsd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setXsd(String paramString) {
/* 117 */     this.logger.finer("Enter: axsd = {0}", new Object[] { paramString, "setXsd" });
/* 118 */     strXsd = paramString;
/* 119 */     this.logger.finer("Exit", new Object[] { "setXsd" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getErrmsg() {
/* 128 */     this.logger.finer("Enter", new Object[] { "getErrmsg" });
/* 129 */     this.logger.finer("Exit: errString = {0}", new Object[] { errString, "getErrmsg" });
/* 130 */     return errString;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getErrcode() {
/* 139 */     this.logger.finer("Enter", new Object[] { "getErrcode" });
/* 140 */     this.logger.finer("Exit: errorCode = {0}", new Object[] { Integer.valueOf(this.errorCode), "getErrcode" });
/* 141 */     return this.errorCode;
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
/*     */   public void generateXML(String paramString) throws UniXMLException, UniSessionException {
/* 155 */     this.logger.finer("Enter: cmd = {0}", new Object[] { paramString, "generateXML" });
/* 156 */     String str = "";
/*     */     
/* 158 */     generateXML(paramString, str);
/* 159 */     this.logger.finer("Exit", new Object[] { "generateXML" });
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
/*     */   public void generateXML(String paramString1, String paramString2) throws UniXMLException, UniSessionException {
/* 173 */     this.logger.finer("Enter: cmd = {0}, options = {1}", new Object[] { paramString1, paramString2, "generateXML" });
/*     */ 
/*     */     
/* 176 */     synchronized (this) {
/*     */ 
/*     */       
/*     */       try {
/* 180 */         UniSubroutine uniSubroutine = this.uniParentSession.subroutine("*GETXMLSUB", 6);
/*     */         
/* 182 */         uniSubroutine.setArg(0, paramString1);
/* 183 */         uniSubroutine.setArg(1, paramString2);
/* 184 */         uniSubroutine.call();
/* 185 */         errString = uniSubroutine.getArg(4);
/* 186 */         this.errorCode = Integer.parseInt(errString.toString());
/* 187 */         if (this.errorCode == 0)
/*     */         {
/* 189 */           strXml = uniSubroutine.getArg(2);
/* 190 */           strXsd = uniSubroutine.getArg(3);
/*     */ 
/*     */         
/*     */         }
/*     */         else
/*     */         {
/*     */           
/* 197 */           errString = uniSubroutine.getArg(5);
/*     */           
/* 199 */           UniXMLException uniXMLException = new UniXMLException(errString, this.errorCode);
/* 200 */           String str = uniXMLException.getMessage() + " Source: " + uniXMLException.getCause() + " Method: UniXML::generateXML(String cmd,String options)";
/* 201 */           UniJava.uniLog(str);
/* 202 */           throw uniXMLException;
/*     */         }
/*     */       
/*     */       }
/* 206 */       catch (UniSubroutineException uniSubroutineException) {
/*     */         
/* 208 */         String str = uniSubroutineException.getMessage() + UniErrorMessage.getErrorMessage(82003);
/* 209 */         UniJava.uniLog(str);
/* 210 */         throw new UniXMLException(str, uniSubroutineException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 215 */     this.logger.finer("Exit", new Object[] { "generateXML" });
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
/*     */   public void generateXMLUsingXmap(String paramString) throws UniXMLException, UniSessionException {
/* 230 */     this.logger.finer("Enter: Xmapname = {0}", new Object[] { paramString, "generateXMLUsingXmap" });
/* 231 */     String str = "";
/*     */ 
/*     */     
/* 234 */     synchronized (this) {
/*     */ 
/*     */       
/*     */       try {
/* 238 */         UniSubroutine uniSubroutine = this.uniParentSession.subroutine("*DBTOXMLXMAP", 5);
/*     */         
/* 240 */         uniSubroutine.setArg(0, paramString);
/* 241 */         uniSubroutine.setArg(1, str);
/* 242 */         uniSubroutine.call();
/* 243 */         errString = uniSubroutine.getArg(3);
/* 244 */         this.errorCode = Integer.parseInt(errString.toString());
/* 245 */         if (this.errorCode == 0) {
/* 246 */           strXml = uniSubroutine.getArg(2);
/* 247 */           strXsd = "";
/*     */         
/*     */         }
/*     */         else {
/*     */ 
/*     */           
/* 253 */           errString = uniSubroutine.getArg(4);
/*     */           
/* 255 */           UniXMLException uniXMLException = new UniXMLException(errString, this.errorCode);
/* 256 */           String str1 = uniXMLException.getMessage() + " Source: " + uniXMLException.getCause() + " Method: UniXML::generateXMLUsingXmap(String Xmapname)";
/* 257 */           UniJava.uniLog(str1);
/* 258 */           throw uniXMLException;
/*     */         }
/*     */       
/*     */       }
/* 262 */       catch (UniSubroutineException uniSubroutineException) {
/*     */         
/* 264 */         String str1 = uniSubroutineException.getMessage() + UniErrorMessage.getErrorMessage(82003);
/* 265 */         UniJava.uniLog(str1);
/* 266 */         throw new UniXMLException(str1, uniSubroutineException.getErrorCode());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 271 */     this.logger.finer("Exit", new Object[] { "generateXMLUsingXmap" });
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
/*     */   public void updateDataUsingXmap(String paramString) throws UniXMLException, UniSessionException {
/* 290 */     this.logger.finer("Enter: xmapName = {0}", new Object[] { paramString, "updateDataUsingXmap" });
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 295 */       UniSubroutine uniSubroutine = this.uniParentSession.subroutine("*XMLTODBXMAP", 4);
/*     */       
/* 297 */       uniSubroutine.setArg(0, paramString);
/* 298 */       uniSubroutine.setArg(1, strXml);
/* 299 */       uniSubroutine.setArg(2, "1");
/* 300 */       uniSubroutine.call();
/* 301 */       errString = uniSubroutine.getArg(2);
/* 302 */       this.errorCode = Integer.parseInt(errString.toString());
/* 303 */       if (this.errorCode == 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 308 */         this.logger.finer("Exit: errorCode = 0", new Object[] { "updateDataUsingXmap" });
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */ 
/*     */       
/* 315 */       errString = uniSubroutine.getArg(3);
/*     */       
/* 317 */       UniXMLException uniXMLException = new UniXMLException(errString, this.errorCode);
/* 318 */       String str = uniXMLException.getMessage() + " Source: " + uniXMLException.getCause() + "Method: UniXML::updateDataUsingXmap(String xmapName)";
/*     */       
/* 320 */       UniJava.uniLog(str);
/* 321 */       throw uniXMLException;
/*     */     
/*     */     }
/* 324 */     catch (UniSubroutineException uniSubroutineException) {
/*     */       
/* 326 */       String str = uniSubroutineException.getMessage() + UniErrorMessage.getErrorMessage(82003);
/* 327 */       UniJava.uniLog(str);
/* 328 */       throw new UniXMLException(str, uniSubroutineException.getErrorCode());
/*     */     } 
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
/*     */   public void updateDataUsingXmap(String paramString1, String paramString2) throws UniXMLException, UniSessionException {
/* 352 */     this.logger.finer("Enter: xmapName = {0}, xmlName = {1}", new Object[] { paramString1, paramString2, "updateDataUsingXmap" });
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 357 */       UniSubroutine uniSubroutine = this.uniParentSession.subroutine("*XMLTODBXMAP", 4);
/*     */       
/* 359 */       uniSubroutine.setArg(0, paramString1);
/* 360 */       uniSubroutine.setArg(1, paramString2);
/* 361 */       uniSubroutine.setArg(2, "0");
/* 362 */       uniSubroutine.call();
/* 363 */       errString = uniSubroutine.getArg(2);
/* 364 */       this.errorCode = Integer.parseInt(errString.toString());
/* 365 */       if (this.errorCode == 0) {
/*     */ 
/*     */ 
/*     */         
/* 369 */         this.logger.finer("Exit: errorCode = 0", new Object[] { "updateDataUsingXmap" });
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */ 
/*     */       
/* 376 */       UniXMLException uniXMLException = new UniXMLException(this.errorCode);
/* 377 */       String str = uniXMLException.getMessage() + " Source: " + uniXMLException.getCause() + " Method: UniXML::updateDataUsingXmap(String xmapName,String xmlName)";
/*     */       
/* 379 */       UniJava.uniLog(str);
/*     */       
/* 381 */       throw uniXMLException;
/*     */     
/*     */     }
/* 384 */     catch (UniSubroutineException uniSubroutineException) {
/*     */       
/* 386 */       String str = uniSubroutineException.getMessage() + UniErrorMessage.getErrorMessage(82003);
/* 387 */       UniJava.uniLog(str);
/* 388 */       throw new UniXMLException(str, uniSubroutineException.getErrorCode());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 396 */   private static String className = "UniXML";
/* 397 */   private static String strXml = "";
/* 398 */   private static String strXsd = "";
/* 399 */   private static String errString = "";
/* 400 */   private int errorCode = 0;
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniobjects\UniXML.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */