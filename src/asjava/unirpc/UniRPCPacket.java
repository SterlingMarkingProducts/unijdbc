/*     */ package asjava.unirpc;
/*     */ 
/*     */ import asjava.uniclientlibs.UniString;
/*     */ import asjava.uniobjects.UniJava;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.Writer;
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
/*     */ public class UniRPCPacket
/*     */   extends UniRPC
/*     */ {
/*     */   public static final int UNIRPC_INT = 0;
/*     */   public static final int UNIRPC_DOUBLE = 1;
/*     */   public static final int UNIRPC_CHAR = 2;
/*     */   public static final int UNIRPC_STRING = 3;
/*     */   public static final int UNIRPC_INT_PTR = 4;
/*     */   public static final int UNIRPC_DOUBLE_PTR = 5;
/*     */   public static final int UNIRPC_FUNCNAME = 6;
/*     */   private boolean isProxyPacket;
/*     */   private int currentVersionProxy;
/*     */   private UniRPCConnection currentConnection;
/*     */   private UniRPCPProxyHeader proxyHeaderObject;
/*     */   private UniRPCPMessage messageObject;
/*     */   
/*     */   public UniRPCPacket() {
/* 810 */     this.currentVersionProxy = 1; this.logger.finer("Enter", new Object[] { "<init>" }); UniJava.uniLog("Enter UniRPCPacket::UniRPCPacket()"); this.isProxyPacket = false; this.messageObject = new UniRPCPMessage(); UniJava.uniLog("Exit UniRPCPacket::UniRPCPacket()"); this.logger.finer("Exit", new Object[] { "<init>" }); } public UniRPCPacket(UniRPCConnection paramUniRPCConnection) throws UniRPCPacketException { this.currentVersionProxy = 1;
/*     */     this.logger.finer("Enter: UniRPCPacket::UniRPCPacket( UniRPCConnection aConnection)", new Object[] { "<init>" });
/*     */     UniJava.uniLog("Enter UniRPCPacket::UniRPCPacket( UniRPCConnection aConnection)");
/*     */     if (paramUniRPCConnection == null || !paramUniRPCConnection.isConnected()) {
/*     */       UniRPCPacketException uniRPCPacketException = new UniRPCPacketException("An open connection is required for this constructor.", 81002);
/*     */       String str = "UniRPCPacket::UniRPCPacket( UniRPCConnection aConnection) " + uniRPCPacketException.getMessage();
/*     */       UniJava.uniLog(str);
/*     */       throw uniRPCPacketException;
/*     */     } 
/*     */     this.currentConnection = paramUniRPCConnection;
/*     */     this.debugLevel = paramUniRPCConnection.getDebugLevel();
/*     */     this.debugWriter = paramUniRPCConnection.getDebugWriter();
/*     */     this.currentVersion = paramUniRPCConnection.getVersionCurrent();
/*     */     this.currentVersionProxy = paramUniRPCConnection.getVersionCurrentProxy();
/*     */     if (paramUniRPCConnection.isProxyConnection() && paramUniRPCConnection.getSSLMode() != 1 && paramUniRPCConnection.getSSLMode() != 3) {
/*     */       this.logger.finest("It's a proxy connection.", new Object[] { "<init>" });
/*     */       this.proxyHeaderObject = new UniRPCPProxyHeader();
/*     */       this.proxyHeaderObject.setDebugLevel(this.debugLevel);
/*     */       this.proxyHeaderObject.setDebugWriter(this.debugWriter);
/*     */       this.proxyHeaderObject.setVersionCurrentProxy(this.currentVersionProxy);
/*     */       this.isProxyPacket = true;
/*     */     } else {
/*     */       this.logger.finest("It's not a proxy connection, isProxyPacket = false.", new Object[] { "<init>" });
/*     */       this.isProxyPacket = false;
/*     */     } 
/*     */     this.messageObject = new UniRPCPMessage();
/*     */     this.messageObject.setDebugLevel(this.debugLevel);
/*     */     this.messageObject.setDebugWriter(this.debugWriter);
/*     */     this.messageObject.setVersionCurrent(this.currentVersion);
/*     */     setCompressionThreshold(paramUniRPCConnection.getCompressionThreshold());
/*     */     this.logger.finer("Exit", new Object[] { "<init>" });
/*     */     UniJava.uniLog("Exit UniRPCPacket::UniRPCPacket( UniRPCConnection aConnection)"); }
/*     */ 
/*     */   
/*     */   public void dump() {
/*     */     this.logger.finer("Enter", new Object[] { "dump" });
/*     */     if (this.isProxyPacket) {
/*     */       this.logger.finest("ProxyPacket dump", new Object[] { "dump" });
/*     */       this.proxyHeaderObject.dump();
/*     */     } 
/*     */     this.messageObject.dump();
/*     */     this.logger.finer("Exit", new Object[] { "dump" });
/*     */   }
/*     */   
/*     */   public int getArgumentCount() {
/*     */     return this.messageObject.getArgumentCount();
/*     */   }
/*     */   
/*     */   public int getCompressionThreshold() {
/*     */     return this.messageObject.getCompressionThreshold();
/*     */   }
/*     */   
/*     */   public UniRPCConnection getConnection() {
/*     */     return this.currentConnection;
/*     */   }
/*     */   
/*     */   public byte getEncryptionType() {
/*     */     return this.messageObject.readEncryptionMask();
/*     */   }
/*     */   
/*     */   public UniRPCPMessage getMessage() {
/*     */     return this.messageObject;
/*     */   }
/*     */   
/*     */   public int getMessageType() {
/*     */     return this.messageObject.readMessageType();
/*     */   }
/*     */   
/*     */   public UniRPCPProxyHeader getProxyHeader() {
/*     */     return this.proxyHeaderObject;
/*     */   }
/*     */   
/*     */   public int getSize() {
/*     */     int i = 0;
/*     */     if (this.isProxyPacket)
/*     */       i += this.proxyHeaderObject.getSize(); 
/*     */     i += this.messageObject.getSize();
/*     */     return i;
/*     */   }
/*     */   
/*     */   public char[] readCharArray(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readCharArray(paramInt);
/*     */   }
/*     */   
/*     */   public double readDouble(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readDouble(paramInt);
/*     */   }
/*     */   
/*     */   public double[] readDoubleArray(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readDoubleArray(paramInt);
/*     */   }
/*     */   
/*     */   public int readInteger(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readInteger(paramInt);
/*     */   }
/*     */   
/*     */   public int[] readIntegerArray(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readIntegerArray(paramInt);
/*     */   }
/*     */   
/*     */   public String readString(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readString(paramInt);
/*     */   }
/*     */   
/*     */   public byte[] readBytes(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readBytes(paramInt);
/*     */   }
/*     */   
/*     */   public int readType(int paramInt) throws UniRPCPacketException {
/*     */     return this.messageObject.readType(paramInt);
/*     */   }
/*     */   
/*     */   public void receive(DataInputStream paramDataInputStream) throws UniRPCPacketException {
/*     */     this.logger.finer("Enter", new Object[] { "receive" });
/*     */     if (this.isProxyPacket) {
/*     */       this.logger.finest("ProxyHeader receive", new Object[] { "receive" });
/*     */       this.proxyHeaderObject.receive(paramDataInputStream);
/*     */     } 
/*     */     try {
/*     */       this.messageObject.receive(paramDataInputStream);
/*     */     } catch (UniRPCPacketException uniRPCPacketException) {
/*     */       if (this.currentConnection != null)
/*     */         this.currentConnection.setRPCError(true); 
/*     */       throw uniRPCPacketException;
/*     */     } 
/*     */     this.logger.finer("Exit", new Object[] { "receive" });
/*     */   }
/*     */   
/*     */   public void send(DataOutputStream paramDataOutputStream, byte paramByte, int paramInt) throws UniRPCPacketException {
/*     */     this.logger.finer("Enter: anEncryptionMask = {0}, aConnectionID = {1}", new Object[] { Byte.valueOf(paramByte), Integer.valueOf(paramInt), "send" });
/*     */     if (this.isProxyPacket) {
/*     */       this.logger.finest("It's a proxy package.", new Object[] { "send" });
/*     */       this.proxyHeaderObject.setLength(this.messageObject.getLength(paramByte));
/*     */       this.proxyHeaderObject.writeConnection(paramInt);
/*     */       this.proxyHeaderObject.send(paramDataOutputStream);
/*     */     } 
/*     */     try {
/*     */       this.messageObject.send(paramDataOutputStream, paramByte);
/*     */     } catch (UniRPCPacketException uniRPCPacketException) {
/*     */       if (this.currentConnection != null)
/*     */         this.currentConnection.setRPCError(true); 
/*     */       throw uniRPCPacketException;
/*     */     } 
/*     */     try {
/*     */       paramDataOutputStream.flush();
/*     */     } catch (IOException iOException) {
/*     */       throw new UniRPCPacketException(iOException.getMessage(), 81009);
/*     */     } 
/*     */     this.logger.finer("Exit", new Object[] { "send" });
/*     */   }
/*     */   
/*     */   public void setCompressionThreshold(int paramInt) throws UniRPCPacketException {
/*     */     this.messageObject.setCompressionThreshold(paramInt);
/*     */   }
/*     */   
/*     */   public void setDebugLevel(int paramInt) {
/*     */     super.setDebugLevel(paramInt);
/*     */     if (this.isProxyPacket)
/*     */       this.proxyHeaderObject.setDebugLevel(paramInt); 
/*     */     this.messageObject.setDebugLevel(paramInt);
/*     */   }
/*     */   
/*     */   public void setDebugWriter(Writer paramWriter) {
/*     */     super.setDebugWriter(paramWriter);
/*     */     if (this.isProxyPacket)
/*     */       this.proxyHeaderObject.setDebugWriter(paramWriter); 
/*     */     this.messageObject.setDebugWriter(paramWriter);
/*     */   }
/*     */   
/*     */   public void setMessage(UniRPCPMessage paramUniRPCPMessage) {
/*     */     this.messageObject = paramUniRPCPMessage;
/*     */     this.messageObject.setDebugLevel(this.debugLevel);
/*     */     this.messageObject.setDebugWriter(this.debugWriter);
/*     */     this.messageObject.setVersionCurrent(this.currentVersion);
/*     */   }
/*     */   
/*     */   public void setMessageType(int paramInt) {
/*     */     this.messageObject.writeMessageType(paramInt);
/*     */   }
/*     */   
/*     */   public void setProxyHeader(UniRPCPProxyHeader paramUniRPCPProxyHeader) {
/*     */     this.proxyHeaderObject = paramUniRPCPProxyHeader;
/*     */     this.proxyHeaderObject.setDebugLevel(this.debugLevel);
/*     */     this.proxyHeaderObject.setDebugWriter(this.debugWriter);
/*     */     this.proxyHeaderObject.setVersionCurrentProxy(this.currentVersionProxy);
/*     */     this.isProxyPacket = true;
/*     */   }
/*     */   
/*     */   public void unsetProxyHeader() {
/*     */     this.isProxyPacket = false;
/*     */     this.proxyHeaderObject = null;
/*     */   }
/*     */   
/*     */   public void write(int paramInt, char[] paramArrayOfchar) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramArrayOfchar);
/*     */   }
/*     */   
/*     */   public void write(int paramInt, double paramDouble) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramDouble);
/*     */   }
/*     */   
/*     */   public void write(int paramInt, double[] paramArrayOfdouble) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramArrayOfdouble);
/*     */   }
/*     */   
/*     */   public void write(int paramInt1, int paramInt2) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt1, paramInt2);
/*     */   }
/*     */   
/*     */   public void write(int paramInt, Integer paramInteger) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramInteger.intValue());
/*     */   }
/*     */   
/*     */   public void write(int paramInt, int[] paramArrayOfint) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramArrayOfint);
/*     */   }
/*     */   
/*     */   public void write(int paramInt, String paramString) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramString);
/*     */   }
/*     */   
/*     */   public void write(int paramInt, byte[] paramArrayOfbyte) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramArrayOfbyte);
/*     */   }
/*     */   
/*     */   public void writeChars(int paramInt, byte[] paramArrayOfbyte) throws UniRPCPacketException {
/*     */     this.messageObject.writeChars(paramInt, paramArrayOfbyte);
/*     */   }
/*     */   
/*     */   protected void write(int paramInt, UniString paramUniString) throws UniRPCPacketException {
/*     */     this.messageObject.write(paramInt, paramUniString);
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\unirpc\UniRPCPacket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */