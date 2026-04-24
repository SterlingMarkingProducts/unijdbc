/*     */ package asjava.unirpc;
/*     */ 
/*     */ import asjava.uniobjects.UniJava;
/*     */ import asjava.uniobjects.UniSSLDescriptor;
/*     */ import java.io.IOException;
/*     */ import java.net.InetAddress;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.Socket;
/*     */ import javax.net.ssl.SSLParameters;
/*     */ import javax.net.ssl.SSLSocket;
/*     */ import javax.net.ssl.SSLSocketFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniRPCSSLSocket
/*     */ {
/*     */   public static Socket createSSLSocket(InetAddress paramInetAddress, int paramInt1, UniSSLDescriptor paramUniSSLDescriptor, int paramInt2) throws IOException {
/*     */     SSLSocketFactory sSLSocketFactory;
/*     */     SSLSocket sSLSocket;
/*  48 */     Socket socket = null;
/*  49 */     if (paramUniSSLDescriptor == null || paramUniSSLDescriptor.getSSLSocketFactory() == null) {
/*     */ 
/*     */ 
/*     */       
/*  53 */       sSLSocketFactory = (SSLSocketFactory)SSLSocketFactory.getDefault();
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  58 */       sSLSocketFactory = paramUniSSLDescriptor.getSSLSocketFactory();
/*     */     } 
/*     */     
/*  61 */     InetSocketAddress inetSocketAddress = new InetSocketAddress(paramInetAddress, paramInt1);
/*  62 */     socket = sSLSocketFactory.createSocket();
/*  63 */     socket.connect(inetSocketAddress, paramInt2);
/*     */ 
/*     */     
/*  66 */     if (paramUniSSLDescriptor != null && paramUniSSLDescriptor.isHostnameToVerify()) {
/*     */       
/*  68 */       SSLParameters sSLParameters = new SSLParameters();
/*  69 */       sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
/*  70 */       sSLSocket = (SSLSocket)socket;
/*  71 */       sSLSocket.setSSLParameters(sSLParameters);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  76 */     if (paramUniSSLDescriptor == null || paramUniSSLDescriptor.getEnabledCipherSuites() == null) {
/*     */       
/*  78 */       sSLSocket = (SSLSocket)socket;
/*  79 */       sSLSocket.setEnabledCipherSuites(sSLSocketFactory.getSupportedCipherSuites());
/*     */     }
/*     */     else {
/*     */       
/*  83 */       sSLSocket = (SSLSocket)socket;
/*  84 */       sSLSocket.setEnabledCipherSuites(paramUniSSLDescriptor.getEnabledCipherSuites());
/*     */     } 
/*     */     
/*  87 */     sSLSocket.startHandshake();
/*     */     
/*  89 */     return socket;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Socket makeSecure(Socket paramSocket, String paramString, int paramInt, UniSSLDescriptor paramUniSSLDescriptor) throws IOException {
/*     */     SSLSocketFactory sSLSocketFactory;
/*     */     SSLSocket sSLSocket;
/* 102 */     Socket socket = null;
/* 103 */     if (paramUniSSLDescriptor == null || paramUniSSLDescriptor.getSSLSocketFactory() == null) {
/*     */ 
/*     */       
/* 106 */       sSLSocketFactory = (SSLSocketFactory)SSLSocketFactory.getDefault();
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 111 */       sSLSocketFactory = paramUniSSLDescriptor.getSSLSocketFactory();
/*     */     } 
/* 113 */     socket = sSLSocketFactory.createSocket(paramSocket, paramString, paramInt, true);
/*     */ 
/*     */     
/* 116 */     if (UniJava.isHostNameToVerify()) {
/*     */       
/* 118 */       SSLParameters sSLParameters = new SSLParameters();
/* 119 */       sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
/* 120 */       sSLSocket = (SSLSocket)socket;
/* 121 */       sSLSocket.setSSLParameters(sSLParameters);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 126 */     if (paramUniSSLDescriptor == null || paramUniSSLDescriptor.getEnabledCipherSuites() == null) {
/*     */       
/* 128 */       sSLSocket = (SSLSocket)socket;
/* 129 */       sSLSocket.setEnabledCipherSuites(sSLSocketFactory.getSupportedCipherSuites());
/*     */     }
/*     */     else {
/*     */       
/* 133 */       sSLSocket = (SSLSocket)socket;
/* 134 */       sSLSocket.setEnabledCipherSuites(paramUniSSLDescriptor.getEnabledCipherSuites());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     sSLSocket.startHandshake();
/* 150 */     return socket;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\unirpc\UniRPCSSLSocket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */