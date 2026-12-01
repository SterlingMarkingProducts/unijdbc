/*     */ package asjava.unirpc;
/*     */ 
/*     */ import asjava.uniclientlibs.UniLogger;
/*     */ import asjava.uniclientlibs.UniUtils;
/*     */ import asjava.uniobjects.UniJava;
/*     */ import asjava.uniobjects.UniSSLDescriptor;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.net.InetAddress;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.Socket;
/*     */ import java.net.SocketException;
/*     */ import java.net.UnknownHostException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.channels.SocketChannel;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniRPCSocket
/*     */ {
/*  59 */   protected UniLogger logger = UniUtils.getLogger(UniRPCSocket.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int referenceCount;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Socket socket;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isSSLSocket;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeSecure(String paramString, int paramInt, UniSSLDescriptor paramUniSSLDescriptor) throws IOException {
/* 189 */     this.socket = UniRPCSSLSocket.makeSecure(this.socket, paramString, paramInt, paramUniSSLDescriptor);
/*     */     
/* 191 */     this.isSSLSocket = true;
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
/*     */   public synchronized void close() throws IOException {
/* 203 */     this.referenceCount--;
/*     */     // Ported from 5.4.3.1000: harden against races/double-close. The old body assumed
/*     */     // non-null, connected, not-yet-shut-down socket; under load that NPE'd or threw
/*     */     // IllegalStateException and left the UniRPCSocket pool in a broken state.
/*     */     if (this.referenceCount < 0) {
/*     */       this.referenceCount = 0;
/*     */     }
/* 204 */     if (this.referenceCount < 1) {
/*     */       try {
/*     */         if (this.socket == null) {
/*     */           return;
/*     */         }
/*     */         if (this.socket.isClosed()) {
/*     */           return;
/*     */         }
/* 207 */         this.socket.setSoLinger(true, 0);
/* 209 */         if (!this.isSSLSocket) {
/*     */           if (this.socket.isConnected() && !this.socket.isOutputShutdown()) {
/* 210 */             this.socket.shutdownOutput();
/*     */           }
/*     */           if (this.socket.isConnected() && !this.socket.isInputShutdown()) {
/* 211 */             this.socket.shutdownInput();
/*     */           }
/*     */         } else {
/* 213 */           SocketChannel socketChannel = this.socket.getChannel();
/* 214 */           if (socketChannel != null) {
/* 215 */             socketChannel.configureBlocking(true);
/*     */           }
/*     */         }
/*     */       } catch (IOException iOException) {
/*     */         UniJava.uniLog("In UniRPCSocket::close() Ignoring IOException...");
/*     */       } catch (Exception exception) {
/*     */         UniJava.uniLog("In UniRPCSocket::close() Ignoring Any Exception...");
/*     */       } finally {
/*     */         try {
/* 217 */           this.socket.close();
/*     */         } catch (Exception exception) {}
/*     */       }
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
/*     */   public int getCount() {
/* 229 */     return this.referenceCount;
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
/*     */   public synchronized UniRPCSocket multiplex() {
/* 241 */     this.referenceCount++;
/* 242 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPort() {
/* 247 */     return this.socket.getPort();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSoLinger() throws SocketException {
/* 252 */     return this.socket.getSoLinger();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getTcpNoDelay() throws SocketException {
/* 258 */     return this.socket.getTcpNoDelay();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSoTimeout() throws SocketException {
/* 263 */     return getSoTimeout();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSoLinger(boolean paramBoolean, int paramInt) throws SocketException {
/* 268 */     this.socket.setSoLinger(paramBoolean, paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTcpNoDelay(boolean paramBoolean) throws SocketException {
/* 273 */     this.socket.setTcpNoDelay(paramBoolean);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSoTimeout(int paramInt) throws SocketException {
/* 278 */     this.socket.setSoTimeout(paramInt);
/*     */   }
/*     */ 
/*     */   
/*     */   public InputStream getInputStream() throws IOException {
/* 283 */     return this.socket.getInputStream();
/*     */   }
/*     */ 
/*     */   
/*     */   public OutputStream getOutputStream() throws IOException {
/* 288 */     return this.socket.getOutputStream();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSSLSocket() {
/* 293 */     return this.isSSLSocket;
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
/*     */   public boolean isServerAlive() {
/* 319 */     this.logger.finer("Enter", new Object[] { "isServerAlive" });
/* 320 */     SocketChannel socketChannel = this.socket.getChannel();
/*     */ 
/*     */     
/* 323 */     if (socketChannel == null) {
/*     */       
/* 325 */       this.logger.finer("Exit:UniRPCSocket::isSocketAlive() called on a non-cp connection, return true", new Object[] { "isServerAlive" });
/* 326 */       UniJava.uniLog("UniRPCSocket::isSocketAlive() called on a non-cp connection, return true");
/* 327 */       return true;
/*     */     } 
/* 329 */     ByteBuffer byteBuffer = ByteBuffer.allocate(1);
/* 330 */     int i = 0;
/*     */     try {
/* 332 */       socketChannel.configureBlocking(false);
/* 333 */       i = socketChannel.read(byteBuffer);
/* 334 */       socketChannel.configureBlocking(true);
/* 335 */     } catch (IOException iOException) {
/* 336 */       this.logger.finer("Exit: UniRPCSocket::isSocketAlive() Send Keep Alive Ping FAILED: {0}", new Object[] { iOException.getMessage(), "isServerAlive" });
/* 337 */       UniJava.uniLog("UniRPCSocket::isSocketAlive() Send Keep Alive Ping FAILED: " + iOException.getMessage());
/* 338 */       return false;
/*     */     } 
/*     */     
/* 341 */     if (i == -1) {
/*     */       
/* 343 */       this.logger.finer("Exit:UniRPCSocket::isSocketAlive() Send Keep Alive Ping OK, return false", new Object[] { "isServerAlive" });
/* 344 */       UniJava.uniLog("UniRPCSocket::isSocketAlive() Send Keep Alive Ping OK, return false");
/* 345 */       return false;
/*     */     } 
/* 347 */     this.logger.finer("Exit: UniRPCSocket::isSocketAlive() Send Keep Alive Ping OK, return true", new Object[] { "isServerAlive" });
/* 348 */     UniJava.uniLog("UniRPCSocket::isSocketAlive() Send Keep Alive Ping OK, return true");
/* 349 */     return true;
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
/*     */   Socket getSocketFromChannel(InetAddress paramInetAddress, int paramInt1, int paramInt2) throws IOException {
/* 361 */     InetSocketAddress inetSocketAddress = new InetSocketAddress(paramInetAddress, paramInt1);
/* 362 */     SocketChannel socketChannel = SocketChannel.open();
/* 363 */     socketChannel.socket().connect(inetSocketAddress, paramInt2);
/* 364 */     socketChannel.configureBlocking(true);
/* 365 */     return socketChannel.socket();
/*     */   }
/*     */   
/*     */   public UniRPCSocket(String paramString, int paramInt) throws UnknownHostException, IOException {
/* 369 */     this.referenceCount = 0;
/* 370 */     this.socket = null;
/* 371 */     this.isSSLSocket = false; this.socket = new Socket(paramString, paramInt); this.referenceCount++; } public UniRPCSocket(InetAddress paramInetAddress, int paramInt1, UniSSLDescriptor paramUniSSLDescriptor, boolean paramBoolean, int paramInt2) throws UnknownHostException, IOException { this.referenceCount = 0; this.socket = null; this.isSSLSocket = false; if (!paramBoolean) { InetSocketAddress inetSocketAddress = new InetSocketAddress(paramInetAddress, paramInt1); this.socket = new Socket(); this.socket.connect(inetSocketAddress, paramInt2); this.referenceCount++; } else { this.socket = UniRPCSSLSocket.createSSLSocket(paramInetAddress, paramInt1, paramUniSSLDescriptor, paramInt2); this.referenceCount++; this.isSSLSocket = true; }  } public UniRPCSocket(InetAddress paramInetAddress, int paramInt1, int paramInt2) throws IOException { this.referenceCount = 0; this.socket = null; this.isSSLSocket = false; if (UniJava.getUOPooling() == true) { this.socket = getSocketFromChannel(paramInetAddress, paramInt1, paramInt2); } else { InetSocketAddress inetSocketAddress = new InetSocketAddress(paramInetAddress, paramInt1); this.socket = new Socket(); this.socket.connect(inetSocketAddress, paramInt2); }  this.referenceCount++; } public UniRPCSocket(String paramString, int paramInt1, InetAddress paramInetAddress, int paramInt2) throws IOException { this.referenceCount = 0; this.socket = null; this.isSSLSocket = false; this.socket = new Socket(paramString, paramInt1, paramInetAddress, paramInt2); this.referenceCount++; } public UniRPCSocket(InetAddress paramInetAddress1, int paramInt1, InetAddress paramInetAddress2, int paramInt2) throws IOException { this.referenceCount = 0; this.socket = null; this.isSSLSocket = false;
/*     */     this.socket = new Socket(paramInetAddress1, paramInt1, paramInetAddress2, paramInt2);
/*     */     this.referenceCount++; }
/*     */ 
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\unirpc\UniRPCSocket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */