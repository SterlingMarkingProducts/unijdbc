/*     */ package asjava.unirpc;
/*     */ 
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InterruptedIOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.util.logging.Level;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniRPCPProxyHeader
/*     */   extends UniRPC
/*     */ {
/*  64 */   private byte[] proxyHeaderBuffer = new byte[24];
/*  65 */   private int hdrSequenceNumber = 0;
/*     */   
/*     */   public UniRPCPProxyHeader() {
/*  68 */     for (byte b = 0; b < 24; b++)
/*     */     {
/*  70 */       this.proxyHeaderBuffer[b] = 0;
/*     */     }
/*     */     
/*  73 */     this.proxyHeaderBuffer[0] = 108;
/*     */     
/*  75 */     this.proxyHeaderBuffer[1] = (byte)(this.currentVersion >>> 0 & 0xFF);
/*     */     
/*  77 */     this.proxyHeaderBuffer[4] = 2;
/*     */     
/*  79 */     this.proxyHeaderBuffer[6] = 0;
/*  80 */     this.proxyHeaderBuffer[7] = 24;
/*  81 */     writeHeaderType(0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final byte UNIRPC_PATT_CHECK = 108;
/*     */   
/*     */   private static final int UNIRPC_PROXY_HEADER_SIZE = 24;
/*     */ 
/*     */   
/*     */   public void dump() {
/*  92 */     if (!this.logger.isLoggable(Level.FINEST)) {
/*     */       return;
/*     */     }
/*  95 */     StringWriter stringWriter = new StringWriter();
/*  96 */     PrintWriter printWriter = new PrintWriter(stringWriter, true);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     printWriter.println("Proxy Packet Header Detail:");
/*     */ 
/*     */     
/* 104 */     printWriter.print(" proxyHeaderBuffer=0x"); byte b;
/* 105 */     for (b = 0; b < this.proxyHeaderBuffer.length; b++) {
/*     */       
/* 107 */       String str = Integer.toHexString(this.proxyHeaderBuffer[b] & 0xFF);
/* 108 */       if (str.length() == 1) {
/*     */         
/* 110 */         printWriter.print("0" + str);
/*     */       }
/* 112 */       else if (str.length() == 2) {
/*     */         
/* 114 */         printWriter.print(str);
/*     */       }
/*     */       else {
/*     */         
/* 118 */         printWriter.print("(" + str + ")");
/*     */       } 
/* 120 */       if ((b + 1) % 4 == 0)
/*     */       {
/* 122 */         printWriter.print(" ");
/*     */       }
/*     */     } 
/* 125 */     printWriter.println();
/*     */     
/* 127 */     printWriter.print(" VersionInHex=0x");
/* 128 */     for (b = 0; b < 2; b++) {
/*     */       
/* 130 */       String str = Integer.toHexString(this.proxyHeaderBuffer[b] & 0xFF);
/* 131 */       if (str.length() == 1) {
/*     */         
/* 133 */         printWriter.print("0" + str);
/*     */       }
/*     */       else {
/*     */         
/* 137 */         printWriter.print(str);
/*     */       } 
/* 139 */       if ((b + 1) % 4 == 0)
/*     */       {
/* 141 */         printWriter.print(" ");
/*     */       }
/*     */     } 
/* 144 */     printWriter.println();
/* 145 */     printWriter.println(" Sequence=" + (((this.proxyHeaderBuffer[2] & 0xFF) << 8) + ((this.proxyHeaderBuffer[3] & 0xFF) << 0)));
/*     */ 
/*     */     
/* 148 */     printWriter.println(" Highest Supported Version=" + ((this.proxyHeaderBuffer[4] & 0xFF) << 0));
/*     */     
/* 150 */     printWriter.println(" Future Use=0x" + 
/* 151 */         Integer.toHexString(this.proxyHeaderBuffer[5] & 0xFF));
/* 152 */     printWriter.println(" Proxy Header length=" + (((this.proxyHeaderBuffer[6] & 0xFF) << 8) + ((this.proxyHeaderBuffer[7] & 0xFF) << 0)));
/*     */ 
/*     */     
/* 155 */     printWriter.println(" Header Type=" + (((this.proxyHeaderBuffer[8] & 0xFF) << 24) + ((this.proxyHeaderBuffer[9] & 0xFF) << 16) + ((this.proxyHeaderBuffer[10] & 0xFF) << 8) + ((this.proxyHeaderBuffer[11] & 0xFF) << 0)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 160 */     printWriter.println(" ConnectionID=" + (((this.proxyHeaderBuffer[12] & 0xFF) << 24) + ((this.proxyHeaderBuffer[13] & 0xFF) << 16) + ((this.proxyHeaderBuffer[14] & 0xFF) << 8) + ((this.proxyHeaderBuffer[15] & 0xFF) << 0)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     printWriter.println(" Length=" + (((this.proxyHeaderBuffer[16] & 0xFF) << 24) + ((this.proxyHeaderBuffer[17] & 0xFF) << 16) + ((this.proxyHeaderBuffer[18] & 0xFF) << 8) + ((this.proxyHeaderBuffer[19] & 0xFF) << 0)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 172 */     printWriter.close();
/* 173 */     this.logger.finest("{0}", new Object[] { stringWriter, "dump" });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLength() {
/* 184 */     return ((this.proxyHeaderBuffer[16] & 0xFF) << 24) + ((this.proxyHeaderBuffer[17] & 0xFF) << 16) + ((this.proxyHeaderBuffer[18] & 0xFF) << 8) + ((this.proxyHeaderBuffer[19] & 0xFF) << 0);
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
/*     */   public int getSize() {
/* 201 */     return 24;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int readConnection() {
/* 212 */     return ((this.proxyHeaderBuffer[12] & 0xFF) << 24) + ((this.proxyHeaderBuffer[13] & 0xFF) << 16) + ((this.proxyHeaderBuffer[14] & 0xFF) << 8) + ((this.proxyHeaderBuffer[15] & 0xFF) << 0);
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
/*     */   public int readHeaderType() {
/* 227 */     return ((this.proxyHeaderBuffer[8] & 0xFF) << 24) + ((this.proxyHeaderBuffer[9] & 0xFF) << 16) + ((this.proxyHeaderBuffer[10] & 0xFF) << 8) + ((this.proxyHeaderBuffer[11] & 0xFF) << 0);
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
/*     */   public int readHeaderVersion() {
/* 242 */     return (this.proxyHeaderBuffer[1] & 0xFF) << 0;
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
/*     */   public int readHeaderVersionHighest() {
/* 254 */     return (this.proxyHeaderBuffer[4] & 0xFF) << 0;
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
/*     */   public void receive(DataInputStream paramDataInputStream) throws UniRPCPacketException {
/* 269 */     if (paramDataInputStream == null)
/*     */     {
/* 271 */       throw new UniRPCPacketException("The DataInputStream is dead.", 81002);
/*     */     }
/*     */     
/*     */     try {
/* 275 */       paramDataInputStream.readFully(this.proxyHeaderBuffer);
/* 276 */       dump();
/*     */     }
/* 278 */     catch (InterruptedIOException interruptedIOException) {
/*     */       
/* 280 */       throw new UniRPCPacketException(interruptedIOException.getMessage(), 81015);
/*     */     }
/* 282 */     catch (IOException iOException) {
/*     */       
/* 284 */       throw new UniRPCPacketException(iOException.getMessage(), 81009);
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
/*     */   public void send(DataOutputStream paramDataOutputStream) throws UniRPCPacketException {
/* 299 */     if (paramDataOutputStream == null)
/*     */     {
/* 301 */       throw new UniRPCPacketException("The DataOutputStream is dead.", 81002);
/*     */     }
/* 303 */     dump();
/*     */     
/*     */     try {
/* 306 */       paramDataOutputStream.write(this.proxyHeaderBuffer);
/*     */     }
/* 308 */     catch (IOException iOException) {
/*     */       
/* 310 */       throw new UniRPCPacketException(iOException.getMessage(), 81009);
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
/*     */   public void setLength(int paramInt) {
/* 322 */     this.proxyHeaderBuffer[16] = (byte)(paramInt >>> 24 & 0xFF);
/* 323 */     this.proxyHeaderBuffer[17] = (byte)(paramInt >>> 16 & 0xFF);
/* 324 */     this.proxyHeaderBuffer[18] = (byte)(paramInt >>> 8 & 0xFF);
/* 325 */     this.proxyHeaderBuffer[19] = (byte)(paramInt >>> 0 & 0xFF);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeConnection(int paramInt) {
/* 336 */     this.proxyHeaderBuffer[12] = (byte)(paramInt >>> 24 & 0xFF);
/* 337 */     this.proxyHeaderBuffer[13] = (byte)(paramInt >>> 16 & 0xFF);
/* 338 */     this.proxyHeaderBuffer[14] = (byte)(paramInt >>> 8 & 0xFF);
/* 339 */     this.proxyHeaderBuffer[15] = (byte)(paramInt >>> 0 & 0xFF);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeHeaderType(int paramInt) {
/* 350 */     this.proxyHeaderBuffer[8] = (byte)(paramInt >>> 24 & 0xFF);
/* 351 */     this.proxyHeaderBuffer[9] = (byte)(paramInt >>> 16 & 0xFF);
/* 352 */     this.proxyHeaderBuffer[10] = (byte)(paramInt >>> 8 & 0xFF);
/* 353 */     this.proxyHeaderBuffer[11] = (byte)(paramInt >>> 0 & 0xFF);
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
/*     */   private void clear() {
/* 366 */     for (byte b = 0; b < this.proxyHeaderBuffer.length; b++)
/*     */     {
/* 368 */       this.proxyHeaderBuffer[b] = 0;
/*     */     }
/*     */     
/* 371 */     this.proxyHeaderBuffer[0] = 108;
/*     */     
/* 373 */     this.proxyHeaderBuffer[1] = (byte)(this.currentVersion >>> 0 & 0xFF);
/*     */     
/* 375 */     this.proxyHeaderBuffer[4] = 2;
/*     */     
/* 377 */     this.proxyHeaderBuffer[6] = 0;
/* 378 */     this.proxyHeaderBuffer[7] = 24;
/* 379 */     writeHeaderType(0);
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\unirpc\UniRPCPProxyHeader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */