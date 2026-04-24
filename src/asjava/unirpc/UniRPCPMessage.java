/*      */ package asjava.unirpc;
/*      */ 
/*      */ import asjava.uniclientlibs.UniString;
/*      */ import asjava.uniclientlibs.UniTokens;
/*      */ import asjava.uniobjects.UniJava;
/*      */ import java.io.DataInputStream;
/*      */ import java.io.DataOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.PrintWriter;
/*      */ import java.io.StringWriter;
/*      */ import java.util.logging.Level;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ class UniRPCPMessage
/*      */   extends UniRPC
/*      */ {
/*      */   private byte[] headerBuffer;
/*      */   private byte[] dataInfoBuffer;
/*      */   private byte[] dataBuffer;
/*      */   private byte[] dataBufferEncrypted;
/*      */   private byte[] dataBufferCompressed;
/*      */   private int dataOffset;
/*      */   private int currentArgumentCount;
/*      */   private int currentCompressionThreshold;
/*      */   private boolean isCompressed;
/*      */   private boolean isEncrypted;
/*      */   private static final byte UNIRPC_PATT_CHECK = 108;
/*      */   private static final int UNIRPC_HEADER_SIZE = 24;
/*      */   private static final int UNIRPC_DEFAULT_PACKET_TYPE = 0;
/*      */   private static final int UNIRPC_MAX_PACKET_ARGS = 2048;
/*      */   private static final int UNIRPC_DEFAULT_DATA_SIZE = 32768;
/*      */   private static final int UNIRPC_INT_LENGTH = 1;
/*      */   private static final int UNIRPC_DOUBLE_LENGTH = 1;
/*      */   private static final byte UNIRPC_UNCOMPRESSED = 0;
/*      */   private static final byte UNIRPC_COMPRESSED = 1;
/*      */   
/*      */   public UniRPCPMessage() {
/*   95 */     this.logger.finer("Enter", new Object[] { "<init>" });
/*   96 */     UniJava.uniLog("Enter UniRPCPMessage::UniRPCPMessage()");
/*   97 */     this.headerBuffer = new byte[24];
/*   98 */     this.dataInfoBuffer = new byte[16384];
/*   99 */     this.dataBuffer = new byte[32768];
/*      */     
/*  101 */     resetHeader();
/*      */     
/*  103 */     resetData();
/*  104 */     this.currentCompressionThreshold = 0;
/*  105 */     this.logger.finer("Exit", new Object[] { "<init>" });
/*  106 */     UniJava.uniLog("Exit UniRPCPMessage::UniRPCPMessage()");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void dump() {
/*  118 */     if (!this.logger.isLoggable(Level.FINEST)) {
/*      */       return;
/*      */     }
/*  121 */     StringWriter stringWriter = new StringWriter();
/*  122 */     PrintWriter printWriter = new PrintWriter(stringWriter, true);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  127 */     printWriter.println("Packet Header Detail:");
/*      */ 
/*      */ 
/*      */     
/*  131 */     printWriter.print(" headerBuffer=0x"); int i;
/*  132 */     for (i = 0; i < this.headerBuffer.length; i++) {
/*      */       
/*  134 */       String str = Integer.toHexString(this.headerBuffer[i] & 0xFF);
/*  135 */       if (str.length() == 1) {
/*      */         
/*  137 */         printWriter.print("0" + str);
/*      */       }
/*      */       else {
/*      */         
/*  141 */         printWriter.print(str);
/*      */       } 
/*  143 */       if ((i + 1) % 4 == 0)
/*      */       {
/*  145 */         printWriter.print(" ");
/*      */       }
/*      */     } 
/*  148 */     printWriter.println();
/*      */     
/*  150 */     printWriter.println(" Version=" + ((this.headerBuffer[1] & 0xFF) << 0));
/*      */     
/*  152 */     printWriter.println(" Sequence=" + (((this.headerBuffer[2] & 0xFF) << 8) + ((this.headerBuffer[3] & 0xFF) << 0)));
/*      */ 
/*      */     
/*  155 */     if (this.isEncrypted && this.isCompressed) {
/*      */       
/*  157 */       printWriter.print(" Encrypted & Compressed Length=");
/*      */     }
/*  159 */     else if (this.isEncrypted) {
/*      */       
/*  161 */       printWriter.print(" Encrypted Length=");
/*      */     }
/*      */     else {
/*      */       
/*  165 */       printWriter.print(" Data Length=");
/*      */     } 
/*  167 */     printWriter.println(((this.headerBuffer[4] & 0xFF) << 24) + ((this.headerBuffer[5] & 0xFF) << 16) + ((this.headerBuffer[6] & 0xFF) << 8) + ((this.headerBuffer[7] & 0xFF) << 0));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  172 */     printWriter.println(" Type=" + (((this.headerBuffer[8] & 0xFF) << 24) + ((this.headerBuffer[9] & 0xFF) << 16) + ((this.headerBuffer[10] & 0xFF) << 8) + ((this.headerBuffer[11] & 0xFF) << 0)));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  177 */     printWriter.println(" Highest Supported Version=" + ((this.headerBuffer[12] & 0xFF) << 0));
/*      */     
/*  179 */     printWriter.println(" Compression Mask=0x" + 
/*  180 */         Integer.toHexString(this.headerBuffer[13] & 0xFF));
/*  181 */     printWriter.println(" Encryption Mask=0x" + 
/*  182 */         Integer.toHexString(this.headerBuffer[14] & 0xFF));
/*  183 */     printWriter.println(" Return Code=" + (((this.headerBuffer[16] & 0xFF) << 24) + ((this.headerBuffer[17] & 0xFF) << 16) + ((this.headerBuffer[18] & 0xFF) << 8) + ((this.headerBuffer[19] & 0xFF) << 0)));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  188 */     printWriter.println(" Argument Count=" + (((this.headerBuffer[20] & 0xFF) << 8) + ((this.headerBuffer[21] & 0xFF) << 0)));
/*      */ 
/*      */     
/*  191 */     printWriter.println(" Proc Length=" + (((this.headerBuffer[22] & 0xFF) << 8) + ((this.headerBuffer[23] & 0xFF) << 0)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  198 */     printWriter.println("Packet Data Detail:");
/*      */ 
/*      */     
/*  201 */     printWriter.print(" dataInfoBuffer=0x");
/*  202 */     for (i = 0; i < this.currentArgumentCount * 8; i++) {
/*      */       
/*  204 */       String str = Integer.toHexString(this.dataInfoBuffer[i] & 0xFF);
/*  205 */       if (str.length() == 1) {
/*      */         
/*  207 */         printWriter.print("0" + str);
/*      */       }
/*      */       else {
/*      */         
/*  211 */         printWriter.print(str);
/*      */       } 
/*  213 */       if ((i + 1) % 4 == 0)
/*      */       {
/*  215 */         if ((i + 1) % 24 == 0 && i + 1 < this.currentArgumentCount * 8) {
/*      */           
/*  217 */           printWriter.println();
/*  218 */           printWriter.print("                0x");
/*      */         }
/*      */         else {
/*      */           
/*  222 */           printWriter.print(" ");
/*      */         } 
/*      */       }
/*      */     } 
/*  226 */     printWriter.println();
/*  227 */     printWriter.print(" dataBuffer=0x");
/*  228 */     for (i = 0; i < this.dataOffset; i++) {
/*      */       
/*  230 */       String str = Integer.toHexString(this.dataBuffer[i] & 0xFF);
/*  231 */       if (str.length() == 1) {
/*      */         
/*  233 */         printWriter.print("0" + str);
/*      */       }
/*  235 */       else if (str.length() == 2) {
/*      */         
/*  237 */         printWriter.print(str);
/*      */       }
/*      */       else {
/*      */         
/*  241 */         printWriter.print("(" + str + ")");
/*      */       } 
/*  243 */       if ((i + 1) % 4 == 0)
/*      */       {
/*  245 */         if ((i + 1) % 24 == 0) {
/*      */           
/*  247 */           printWriter.println();
/*  248 */           printWriter.print("            0x");
/*      */         }
/*      */         else {
/*      */           
/*  252 */           printWriter.print(" ");
/*      */         } 
/*      */       }
/*      */     } 
/*  256 */     printWriter.println();
/*      */ 
/*      */     
/*  259 */     printWriter.print(" dataBufferEncrypted=0x");
/*  260 */     if (this.dataBufferEncrypted != null)
/*  261 */       for (i = 0; i < this.dataBufferEncrypted.length; i++) {
/*      */         
/*  263 */         String str = Integer.toHexString(this.dataBufferEncrypted[i] & 0xFF);
/*  264 */         if (str.length() == 1) {
/*      */           
/*  266 */           printWriter.print("0" + str);
/*      */         }
/*  268 */         else if (str.length() == 2) {
/*      */           
/*  270 */           printWriter.print(str);
/*      */         }
/*      */         else {
/*      */           
/*  274 */           printWriter.print("(" + str + ")");
/*      */         } 
/*  276 */         if ((i + 1) % 4 == 0)
/*      */         {
/*  278 */           if ((i + 1) % 24 == 0) {
/*      */             
/*  280 */             printWriter.println();
/*  281 */             printWriter.print("                     0x");
/*      */           }
/*      */           else {
/*      */             
/*  285 */             printWriter.print(" ");
/*      */           } 
/*      */         }
/*      */       }  
/*  289 */     printWriter.println();
/*  290 */     printWriter.print(" dataBufferCompressed=0x");
/*  291 */     for (i = 0; i < this.dataBufferCompressed.length; i++) {
/*      */       
/*  293 */       String str = Integer.toHexString(this.dataBufferCompressed[i] & 0xFF);
/*  294 */       if (str.length() == 1) {
/*      */         
/*  296 */         printWriter.print("0" + str);
/*      */       }
/*  298 */       else if (str.length() == 2) {
/*      */         
/*  300 */         printWriter.print(str);
/*      */       }
/*      */       else {
/*      */         
/*  304 */         printWriter.print("(" + str + ")");
/*      */       } 
/*  306 */       if ((i + 1) % 4 == 0)
/*      */       {
/*  308 */         if ((i + 1) % 24 == 0) {
/*      */           
/*  310 */           printWriter.println();
/*  311 */           printWriter.print("                      0x");
/*      */         }
/*      */         else {
/*      */           
/*  315 */           printWriter.print(" ");
/*      */         } 
/*      */       }
/*      */     } 
/*  319 */     printWriter.println();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  324 */     boolean bool = false;
/*  325 */     for (byte b = 0; b < this.currentArgumentCount; b++) {
/*      */       
/*  327 */       printWriter.print(" Argument[" + b + "]");
/*  328 */       int j = ((this.dataInfoBuffer[b * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  333 */       printWriter.print("=Length=" + j);
/*  334 */       i = ((this.dataInfoBuffer[b * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  339 */       printWriter.print("=Type=" + i);
/*  340 */       printWriter.print("=Value="); try {
/*      */         int[] arrayOfInt; byte b1; double[] arrayOfDouble;
/*      */         byte b2;
/*  343 */         switch (i) {
/*      */           
/*      */           case 0:
/*  346 */             printWriter.print(readInteger(b));
/*      */             break;
/*      */           case 1:
/*  349 */             printWriter.print(readDouble(b));
/*      */             break;
/*      */           case 2:
/*  352 */             printWriter.print(readCharArray(b));
/*      */             break;
/*      */           case 4:
/*  355 */             arrayOfInt = readIntegerArray(b);
/*  356 */             for (b1 = 0; b1 < arrayOfInt.length; b1++)
/*      */             {
/*  358 */               printWriter.print(arrayOfInt[b1] + ",");
/*      */             }
/*      */             break;
/*      */           case 5:
/*  362 */             arrayOfDouble = readDoubleArray(b);
/*  363 */             for (b2 = 0; b2 < arrayOfDouble.length; b2++)
/*      */             {
/*  365 */               printWriter.print(arrayOfDouble[b2] + ",");
/*      */             }
/*      */             break;
/*      */           case 3:
/*  369 */             printWriter.print(readString(b));
/*      */             break;
/*      */           default:
/*  372 */             printWriter.print("Unrecognized Data Type");
/*      */             break;
/*      */         } 
/*      */       
/*  376 */       } catch (UniRPCPacketException uniRPCPacketException) {
/*      */         
/*  378 */         printWriter.print("UniRPCMessage.dump():PacketException:" + uniRPCPacketException.getMessage());
/*      */       } 
/*  380 */       printWriter.println();
/*      */     } 
/*  382 */     printWriter.println();
/*      */ 
/*      */     
/*  385 */     printWriter.close();
/*  386 */     stringWriter.flush();
/*      */     
/*  388 */     this.logger.finest("{0}", new Object[] { stringWriter, "dump" });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getArgumentCount() {
/*  399 */     return this.currentArgumentCount;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getCompressionThreshold() {
/*  412 */     return this.currentCompressionThreshold;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLength(byte paramByte) {
/*  431 */     if (!this.isEncrypted) {
/*      */       
/*  433 */       encrypt(paramByte);
/*  434 */       this.isEncrypted = true;
/*      */     } 
/*  436 */     if (!this.isCompressed) {
/*      */       
/*  438 */       compress();
/*  439 */       this.isCompressed = true;
/*      */     } 
/*  441 */     return 24 + this.dataBufferCompressed.length;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getSize() {
/*  454 */     return 24 + this.currentArgumentCount * 8 + this.dataOffset;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public char[] readCharArray(int paramInt) throws UniRPCPacketException {
/*      */     char[] arrayOfChar;
/*  466 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  468 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */ 
/*      */     
/*  472 */     int i = dataItemOffset(paramInt);
/*      */     
/*  474 */     int j = ((this.dataInfoBuffer[paramInt * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  480 */     int k = ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  487 */     if (k == 2) {
/*      */       
/*  489 */       arrayOfChar = (new String(this.dataBuffer, i, j)).toCharArray();
/*      */     }
/*      */     else {
/*      */       
/*  493 */       throw new UniRPCPacketException("The requested item is NOT a character array.", 81004);
/*      */     } 
/*      */     
/*  496 */     return arrayOfChar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte readCompressionMask() {
/*  507 */     return this.headerBuffer[13];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double readDouble(int paramInt) throws UniRPCPacketException {
/*      */     int k, m;
/*  518 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  520 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */ 
/*      */     
/*  524 */     int i = dataItemOffset(paramInt);
/*      */     
/*  526 */     int j = ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  534 */     if (j == 1) {
/*      */ 
/*      */       
/*  537 */       k = ((this.dataBuffer[i++] & 0xFF) << 24) + ((this.dataBuffer[i++] & 0xFF) << 16) + ((this.dataBuffer[i++] & 0xFF) << 8) + ((this.dataBuffer[i++] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  543 */       m = ((this.dataBuffer[i++] & 0xFF) << 24) + ((this.dataBuffer[i++] & 0xFF) << 16) + ((this.dataBuffer[i++] & 0xFF) << 8) + ((this.dataBuffer[i++] & 0xFF) << 0);
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/*  551 */       throw new UniRPCPacketException("The requested item is NOT a double.", 81004);
/*      */     } 
/*      */ 
/*      */     
/*  555 */     return Double.longBitsToDouble((k << 32L) + (m & 0xFFFFFFFFL));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double[] readDoubleArray(int paramInt) throws UniRPCPacketException {
/*  566 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  568 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */ 
/*      */     
/*  572 */     int i = dataItemOffset(paramInt);
/*      */     
/*  574 */     int j = ((this.dataInfoBuffer[paramInt * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  580 */     int k = ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  586 */     double[] arrayOfDouble = new double[j];
/*      */ 
/*      */     
/*  589 */     if (k == 5) {
/*      */       
/*  591 */       for (byte b = 0; b < j; b++)
/*      */       {
/*      */         
/*  594 */         int m = ((this.dataBuffer[i++] & 0xFF) << 24) + ((this.dataBuffer[i++] & 0xFF) << 16) + ((this.dataBuffer[i++] & 0xFF) << 8) + ((this.dataBuffer[i++] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  600 */         int n = ((this.dataBuffer[i++] & 0xFF) << 24) + ((this.dataBuffer[i++] & 0xFF) << 16) + ((this.dataBuffer[i++] & 0xFF) << 8) + ((this.dataBuffer[i++] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  605 */         arrayOfDouble[b] = Double.longBitsToDouble((m << 32L) + (n & 0xFFFFFFFFL));
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  610 */       throw new UniRPCPacketException("The requested item is NOT a double array.", 81004);
/*      */     } 
/*      */ 
/*      */     
/*  614 */     return arrayOfDouble;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte readEncryptionMask() {
/*  625 */     return this.headerBuffer[14];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int readHeaderVersion() {
/*  635 */     return (this.headerBuffer[1] & 0xFF) << 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int readHeaderVersionHighest() {
/*  646 */     return (this.headerBuffer[12] & 0xFF) << 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int readInteger(int paramInt) throws UniRPCPacketException {
/*      */     int k;
/*  657 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  659 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */ 
/*      */     
/*  663 */     int i = dataItemOffset(paramInt);
/*      */     
/*  665 */     int j = ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  672 */     if (j == 0) {
/*      */       
/*  674 */       k = ((this.dataBuffer[i++] & 0xFF) << 24) + ((this.dataBuffer[i++] & 0xFF) << 16) + ((this.dataBuffer[i++] & 0xFF) << 8) + ((this.dataBuffer[i++] & 0xFF) << 0);
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/*  682 */       throw new UniRPCPacketException("The requested item is NOT an integer.", 81004);
/*      */     } 
/*      */     
/*  685 */     return k;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] readIntegerArray(int paramInt) throws UniRPCPacketException {
/*  696 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  698 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */ 
/*      */     
/*  702 */     int i = dataItemOffset(paramInt);
/*      */     
/*  704 */     int j = ((this.dataInfoBuffer[paramInt * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  709 */     int k = ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  714 */     int[] arrayOfInt = new int[j];
/*      */     
/*  716 */     if (k == 4) {
/*      */       
/*  718 */       for (byte b = 0; b < j; b++)
/*      */       {
/*  720 */         arrayOfInt[b] = ((this.dataBuffer[i++] & 0xFF) << 24) + ((this.dataBuffer[i++] & 0xFF) << 16) + ((this.dataBuffer[i++] & 0xFF) << 8) + ((this.dataBuffer[i++] & 0xFF) << 0);
/*      */ 
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/*  729 */       throw new UniRPCPacketException("The requested item is NOT an integer array.", 81004);
/*      */     } 
/*      */ 
/*      */     
/*  733 */     return arrayOfInt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int readMessageType() {
/*  744 */     return ((this.headerBuffer[8] & 0xFF) << 24) + ((this.headerBuffer[9] & 0xFF) << 16) + ((this.headerBuffer[10] & 0xFF) << 8) + ((this.headerBuffer[11] & 0xFF) << 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int readReturnCode() {
/*  759 */     return ((this.headerBuffer[16] & 0xFF) << 24) + ((this.headerBuffer[17] & 0xFF) << 16) + ((this.headerBuffer[18] & 0xFF) << 8) + ((this.headerBuffer[19] & 0xFF) << 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] readBytes(int paramInt) throws UniRPCPacketException {
/*  769 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  771 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */ 
/*      */     
/*  775 */     int i = dataItemOffset(paramInt);
/*      */     
/*  777 */     int j = ((this.dataInfoBuffer[paramInt * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  783 */     int k = ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  791 */     if (k == 3 || k == 2) {
/*      */ 
/*      */       
/*  794 */       byte[] arrayOfByte = new byte[j];
/*  795 */       System.arraycopy(this.dataBuffer, i, arrayOfByte, 0, j);
/*  796 */       return arrayOfByte;
/*      */     } 
/*      */ 
/*      */     
/*  800 */     throw new UniRPCPacketException("The requested item is NOT a UniVerse string.", 81004);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String readString(int paramInt) throws UniRPCPacketException {
/*      */     String str;
/*  814 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  816 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */ 
/*      */     
/*  820 */     int i = dataItemOffset(paramInt);
/*      */     
/*  822 */     int j = ((this.dataInfoBuffer[paramInt * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  828 */     int k = ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  836 */     if (k == 3 || k == 2) {
/*      */ 
/*      */       
/*  839 */       if (clientEncoding == null) {
/*  840 */         str = new String(this.dataBuffer, i, j);
/*      */       } else {
/*      */         
/*      */         try {
/*  844 */           str = new String(this.dataBuffer, i, j, clientEncoding);
/*  845 */         } catch (Exception exception) {
/*  846 */           throw new UniRPCPacketException("In write, encoding conversion error" + exception.getMessage(), 81004);
/*      */         }
/*      */       
/*      */       } 
/*      */     } else {
/*      */       
/*  852 */       throw new UniRPCPacketException("The requested item is NOT a UniVerse string.", 81004);
/*      */     } 
/*      */ 
/*      */     
/*  856 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int readType(int paramInt) throws UniRPCPacketException {
/*  867 */     if (paramInt >= this.currentArgumentCount)
/*      */     {
/*  869 */       throw new UniRPCPacketException("The requested item does NOT exist.", 81004);
/*      */     }
/*      */     
/*  872 */     return ((this.dataInfoBuffer[paramInt * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[paramInt * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[paramInt * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[paramInt * 8 + 7] & 0xFF) << 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString readUniString(int paramInt) throws UniRPCPacketException {
/*  891 */     return new UniString(readString(paramInt));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void receive(DataInputStream paramDataInputStream) throws UniRPCPacketException {
/*  903 */     if (paramDataInputStream == null)
/*      */     {
/*  905 */       throw new UniRPCPacketException("The DataInputStream is dead.", 81002);
/*      */     }
/*      */     
/*      */     try {
/*  909 */       paramDataInputStream.readFully(this.headerBuffer);
/*      */       
/*  911 */       int i = readHeaderLength();
/*      */       
/*  913 */       this.currentArgumentCount = readArgumentCount();
/*  914 */       this.dataBufferCompressed = new byte[i];
/*      */       
/*  916 */       int j = UniTokens.UNIRPC_SOCKETREAD_MAX_SIZE;
/*  917 */       if (i > j) {
/*      */         
/*  919 */         int k = 0;
/*  920 */         byte[] arrayOfByte = new byte[j];
/*  921 */         int m = i / j; int n;
/*  922 */         for (n = 0; n < m; n++) {
/*      */           
/*  924 */           paramDataInputStream.readFully(arrayOfByte);
/*  925 */           for (int i1 = k; i1 < k + j; i1++)
/*  926 */             this.dataBufferCompressed[i1] = arrayOfByte[i1 - k]; 
/*  927 */           k += j;
/*      */         } 
/*  929 */         n = i - k;
/*  930 */         if (n > 0) {
/*  931 */           arrayOfByte = new byte[n];
/*  932 */           paramDataInputStream.readFully(arrayOfByte);
/*  933 */           for (int i1 = k; i1 < k + n; i1++)
/*  934 */             this.dataBufferCompressed[i1] = arrayOfByte[i1 - k]; 
/*      */         } 
/*      */       } else {
/*  937 */         paramDataInputStream.readFully(this.dataBufferCompressed);
/*      */       } 
/*      */       
/*  940 */       dump();
/*  941 */       decompress();
/*  942 */       decrypt();
/*      */     }
/*  944 */     catch (IOException iOException) {
/*      */       
/*  946 */       throw new UniRPCPacketException(iOException.getMessage(), 81009);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void send(DataOutputStream paramDataOutputStream, byte paramByte) throws UniRPCPacketException {
/*  961 */     if (paramDataOutputStream == null)
/*      */     {
/*  963 */       throw new UniRPCPacketException("The DataOutputStream is dead.", 81002);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  969 */       if (!this.isEncrypted) {
/*      */         
/*  971 */         encrypt(paramByte);
/*  972 */         this.isEncrypted = true;
/*      */       } 
/*      */ 
/*      */       
/*  976 */       if (!this.isCompressed) {
/*      */         
/*  978 */         compress();
/*  979 */         this.isCompressed = true;
/*      */       } 
/*  981 */       dump();
/*      */       
/*  983 */       paramDataOutputStream.write(this.headerBuffer);
/*  984 */       paramDataOutputStream.write(this.dataBufferCompressed);
/*  985 */       this.isEncrypted = false;
/*  986 */       this.isCompressed = false;
/*      */     }
/*  988 */     catch (IOException iOException) {
/*      */       
/*  990 */       throw new UniRPCPacketException(iOException.getMessage(), 81009);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCompressionThreshold(int paramInt) throws UniRPCPacketException {
/* 1004 */     if (isCompressionSupported() || paramInt == 0) {
/*      */ 
/*      */       
/* 1007 */       this.currentCompressionThreshold = paramInt;
/*      */     }
/*      */     else {
/*      */       
/* 1011 */       throw new UniRPCPacketException("Compression is not supported on this connection.", 81026);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVersionCurrent(int paramInt) {
/* 1024 */     super.setVersionCurrent(paramInt);
/* 1025 */     this.headerBuffer[0] = 108;
/*      */     
/* 1027 */     this.headerBuffer[1] = (byte)(this.currentVersion >>> 0 & 0xFF);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt, char[] paramArrayOfchar) throws UniRPCPacketException {
/*      */     byte[] arrayOfByte1;
/* 1039 */     if (paramInt == 0) {
/*      */       
/* 1041 */       resetData();
/*      */     } else {
/* 1043 */       if (paramInt != this.currentArgumentCount)
/*      */       {
/* 1045 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1048 */       if (paramInt >= 2048)
/*      */       {
/* 1050 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1067 */     String str = new String(paramArrayOfchar);
/* 1068 */     if (clientEncoding != null) {
/*      */       try {
/* 1070 */         arrayOfByte1 = str.getBytes(clientEncoding);
/* 1071 */       } catch (Exception exception) {
/* 1072 */         throw new UniRPCPacketException("In write, encoding conversion error", 81004);
/*      */       } 
/*      */     } else {
/* 1075 */       arrayOfByte1 = str.getBytes();
/*      */     } 
/* 1077 */     byte[] arrayOfByte2 = new byte[arrayOfByte1.length + 1]; byte b;
/* 1078 */     for (b = 0; b < arrayOfByte1.length; b++)
/*      */     {
/*      */       
/* 1081 */       arrayOfByte2[b] = arrayOfByte1[b];
/*      */     }
/*      */     
/* 1084 */     arrayOfByte2[arrayOfByte1.length] = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1091 */     this.dataInfoBuffer[paramInt * 8 + 0] = (byte)(arrayOfByte2.length - 1 >>> 24 & 0xFF);
/* 1092 */     this.dataInfoBuffer[paramInt * 8 + 1] = (byte)(arrayOfByte2.length - 1 >>> 16 & 0xFF);
/* 1093 */     this.dataInfoBuffer[paramInt * 8 + 2] = (byte)(arrayOfByte2.length - 1 >>> 8 & 0xFF);
/* 1094 */     this.dataInfoBuffer[paramInt * 8 + 3] = (byte)(arrayOfByte2.length - 1 >>> 0 & 0xFF);
/*      */ 
/*      */     
/* 1097 */     this.dataInfoBuffer[paramInt * 8 + 4] = 0;
/* 1098 */     this.dataInfoBuffer[paramInt * 8 + 5] = 0;
/* 1099 */     this.dataInfoBuffer[paramInt * 8 + 6] = 0;
/* 1100 */     this.dataInfoBuffer[paramInt * 8 + 7] = 2;
/* 1101 */     this.currentArgumentCount++;
/*      */     
/* 1103 */     if (arrayOfByte2.length + 3 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1105 */       increaseDataBuffer(arrayOfByte2.length + 3);
/*      */     }
/*      */     
/* 1108 */     for (b = 0; b < arrayOfByte2.length; b++)
/*      */     {
/* 1110 */       this.dataBuffer[this.dataOffset++] = arrayOfByte2[b];
/*      */     }
/*      */     
/* 1113 */     this.dataOffset += (arrayOfByte2.length + 3 & 0xFFFFFFFC) - arrayOfByte2.length;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt, double paramDouble) throws UniRPCPacketException {
/* 1125 */     if (paramInt == 0) {
/*      */       
/* 1127 */       resetData();
/*      */     } else {
/* 1129 */       if (paramInt != this.currentArgumentCount)
/*      */       {
/* 1131 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1134 */       if (paramInt >= 2048)
/*      */       {
/* 1136 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */     
/* 1140 */     this.dataInfoBuffer[paramInt * 8 + 0] = 0;
/* 1141 */     this.dataInfoBuffer[paramInt * 8 + 1] = 0;
/* 1142 */     this.dataInfoBuffer[paramInt * 8 + 2] = 0;
/* 1143 */     this.dataInfoBuffer[paramInt * 8 + 3] = 1;
/*      */     
/* 1145 */     this.dataInfoBuffer[paramInt * 8 + 4] = 0;
/* 1146 */     this.dataInfoBuffer[paramInt * 8 + 5] = 0;
/* 1147 */     this.dataInfoBuffer[paramInt * 8 + 6] = 0;
/* 1148 */     this.dataInfoBuffer[paramInt * 8 + 7] = 1;
/* 1149 */     this.currentArgumentCount++;
/*      */     
/* 1151 */     if (8 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1153 */       increaseDataBuffer(8);
/*      */     }
/*      */     
/* 1156 */     long l = Double.doubleToLongBits(paramDouble);
/* 1157 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 56L) & 0xFF);
/* 1158 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 48L) & 0xFF);
/* 1159 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 40L) & 0xFF);
/* 1160 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 32L) & 0xFF);
/* 1161 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 24L) & 0xFF);
/* 1162 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 16L) & 0xFF);
/* 1163 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 8L) & 0xFF);
/* 1164 */     this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 0L) & 0xFF);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt, double[] paramArrayOfdouble) throws UniRPCPacketException {
/* 1176 */     if (paramInt == 0) {
/*      */       
/* 1178 */       resetData();
/*      */     } else {
/* 1180 */       if (paramInt != this.currentArgumentCount)
/*      */       {
/* 1182 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1185 */       if (paramInt >= 2048)
/*      */       {
/* 1187 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */     
/* 1191 */     this.dataInfoBuffer[paramInt * 8 + 0] = (byte)(paramArrayOfdouble.length >>> 24 & 0xFF);
/* 1192 */     this.dataInfoBuffer[paramInt * 8 + 1] = (byte)(paramArrayOfdouble.length >>> 16 & 0xFF);
/* 1193 */     this.dataInfoBuffer[paramInt * 8 + 2] = (byte)(paramArrayOfdouble.length >>> 8 & 0xFF);
/* 1194 */     this.dataInfoBuffer[paramInt * 8 + 3] = (byte)(paramArrayOfdouble.length >>> 0 & 0xFF);
/*      */     
/* 1196 */     this.dataInfoBuffer[paramInt * 8 + 4] = 0;
/* 1197 */     this.dataInfoBuffer[paramInt * 8 + 5] = 0;
/* 1198 */     this.dataInfoBuffer[paramInt * 8 + 6] = 0;
/* 1199 */     this.dataInfoBuffer[paramInt * 8 + 7] = 5;
/* 1200 */     this.currentArgumentCount++;
/*      */     
/* 1202 */     if (paramArrayOfdouble.length * 8 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1204 */       increaseDataBuffer(paramArrayOfdouble.length * 8);
/*      */     }
/*      */ 
/*      */     
/* 1208 */     for (byte b = 0; b < paramArrayOfdouble.length; b++) {
/*      */       
/* 1210 */       long l = Double.doubleToLongBits(paramArrayOfdouble[b]);
/* 1211 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 56L) & 0xFF);
/* 1212 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 48L) & 0xFF);
/* 1213 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 40L) & 0xFF);
/* 1214 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 32L) & 0xFF);
/* 1215 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 24L) & 0xFF);
/* 1216 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 16L) & 0xFF);
/* 1217 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 8L) & 0xFF);
/* 1218 */       this.dataBuffer[this.dataOffset++] = (byte)((int)(l >>> 0L) & 0xFF);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt1, int paramInt2) throws UniRPCPacketException {
/* 1231 */     if (paramInt1 == 0) {
/*      */       
/* 1233 */       resetData();
/*      */     } else {
/* 1235 */       if (paramInt1 != this.currentArgumentCount)
/*      */       {
/* 1237 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1240 */       if (paramInt1 >= 2048)
/*      */       {
/* 1242 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */     
/* 1246 */     this.dataInfoBuffer[paramInt1 * 8 + 0] = 0;
/* 1247 */     this.dataInfoBuffer[paramInt1 * 8 + 1] = 0;
/* 1248 */     this.dataInfoBuffer[paramInt1 * 8 + 2] = 0;
/* 1249 */     this.dataInfoBuffer[paramInt1 * 8 + 3] = 1;
/*      */     
/* 1251 */     this.dataInfoBuffer[paramInt1 * 8 + 4] = 0;
/* 1252 */     this.dataInfoBuffer[paramInt1 * 8 + 5] = 0;
/* 1253 */     this.dataInfoBuffer[paramInt1 * 8 + 6] = 0;
/* 1254 */     this.dataInfoBuffer[paramInt1 * 8 + 7] = 0;
/* 1255 */     this.currentArgumentCount++;
/*      */     
/* 1257 */     if (4 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1259 */       increaseDataBuffer(4);
/*      */     }
/*      */     
/* 1262 */     this.dataBuffer[this.dataOffset++] = (byte)(paramInt2 >>> 24 & 0xFF);
/* 1263 */     this.dataBuffer[this.dataOffset++] = (byte)(paramInt2 >>> 16 & 0xFF);
/* 1264 */     this.dataBuffer[this.dataOffset++] = (byte)(paramInt2 >>> 8 & 0xFF);
/* 1265 */     this.dataBuffer[this.dataOffset++] = (byte)(paramInt2 >>> 0 & 0xFF);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt, int[] paramArrayOfint) throws UniRPCPacketException {
/* 1277 */     if (paramInt == 0) {
/*      */       
/* 1279 */       resetData();
/*      */     } else {
/* 1281 */       if (paramInt != this.currentArgumentCount)
/*      */       {
/* 1283 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1286 */       if (paramInt >= 2048)
/*      */       {
/* 1288 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */     
/* 1292 */     this.dataInfoBuffer[paramInt * 8 + 0] = (byte)(paramArrayOfint.length >>> 24 & 0xFF);
/* 1293 */     this.dataInfoBuffer[paramInt * 8 + 1] = (byte)(paramArrayOfint.length >>> 16 & 0xFF);
/* 1294 */     this.dataInfoBuffer[paramInt * 8 + 2] = (byte)(paramArrayOfint.length >>> 8 & 0xFF);
/* 1295 */     this.dataInfoBuffer[paramInt * 8 + 3] = (byte)(paramArrayOfint.length >>> 0 & 0xFF);
/*      */     
/* 1297 */     this.dataInfoBuffer[paramInt * 8 + 4] = 0;
/* 1298 */     this.dataInfoBuffer[paramInt * 8 + 5] = 0;
/* 1299 */     this.dataInfoBuffer[paramInt * 8 + 6] = 0;
/* 1300 */     this.dataInfoBuffer[paramInt * 8 + 7] = 4;
/* 1301 */     this.currentArgumentCount++;
/*      */     
/* 1303 */     if (paramArrayOfint.length * 4 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1305 */       increaseDataBuffer(paramArrayOfint.length * 4);
/*      */     }
/*      */     
/* 1308 */     for (byte b = 0; b < paramArrayOfint.length; b++) {
/*      */       
/* 1310 */       this.dataBuffer[this.dataOffset++] = (byte)(paramArrayOfint[b] >>> 24 & 0xFF);
/* 1311 */       this.dataBuffer[this.dataOffset++] = (byte)(paramArrayOfint[b] >>> 16 & 0xFF);
/* 1312 */       this.dataBuffer[this.dataOffset++] = (byte)(paramArrayOfint[b] >>> 8 & 0xFF);
/* 1313 */       this.dataBuffer[this.dataOffset++] = (byte)(paramArrayOfint[b] >>> 0 & 0xFF);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt, String paramString) throws UniRPCPacketException {
/*      */     byte[] arrayOfByte;
/* 1326 */     if (paramInt == 0) {
/*      */       
/* 1328 */       resetData();
/*      */     } else {
/* 1330 */       if (paramInt != this.currentArgumentCount)
/*      */       {
/* 1332 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1335 */       if (paramInt >= 2048)
/*      */       {
/* 1337 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1343 */     if (clientEncoding != null) {
/*      */       try {
/* 1345 */         arrayOfByte = paramString.getBytes(clientEncoding);
/* 1346 */       } catch (Exception exception) {
/* 1347 */         throw new UniRPCPacketException("In write, encoding conversion error", 81004);
/*      */       } 
/*      */     } else {
/* 1350 */       arrayOfByte = paramString.getBytes();
/*      */     } 
/*      */ 
/*      */     
/* 1354 */     this.dataInfoBuffer[paramInt * 8 + 0] = (byte)(arrayOfByte.length >>> 24 & 0xFF);
/* 1355 */     this.dataInfoBuffer[paramInt * 8 + 1] = (byte)(arrayOfByte.length >>> 16 & 0xFF);
/* 1356 */     this.dataInfoBuffer[paramInt * 8 + 2] = (byte)(arrayOfByte.length >>> 8 & 0xFF);
/* 1357 */     this.dataInfoBuffer[paramInt * 8 + 3] = (byte)(arrayOfByte.length >>> 0 & 0xFF);
/*      */     
/* 1359 */     this.dataInfoBuffer[paramInt * 8 + 4] = 0;
/* 1360 */     this.dataInfoBuffer[paramInt * 8 + 5] = 0;
/* 1361 */     this.dataInfoBuffer[paramInt * 8 + 6] = 0;
/* 1362 */     this.dataInfoBuffer[paramInt * 8 + 7] = 3;
/* 1363 */     this.currentArgumentCount++;
/*      */     
/* 1365 */     if (arrayOfByte.length + 3 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1367 */       increaseDataBuffer(arrayOfByte.length + 3);
/*      */     }
/*      */     
/* 1370 */     for (byte b = 0; b < arrayOfByte.length; b++)
/*      */     {
/* 1372 */       this.dataBuffer[this.dataOffset++] = arrayOfByte[b];
/*      */     }
/*      */     
/* 1375 */     this.dataOffset += (arrayOfByte.length + 3 & 0xFFFFFFFC) - arrayOfByte.length;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt, UniString paramUniString) throws UniRPCPacketException {
/*      */     byte[] arrayOfByte;
/* 1390 */     if (clientEncoding != null) {
/*      */       try {
/* 1392 */         arrayOfByte = paramUniString.getBytes();
/* 1393 */       } catch (Exception exception) {
/* 1394 */         throw new UniRPCPacketException("In write, encoding conversion error", 81004);
/*      */       } 
/*      */     } else {
/* 1397 */       arrayOfByte = paramUniString.getBytes();
/* 1398 */     }  write(paramInt, arrayOfByte);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void write(int paramInt, byte[] paramArrayOfbyte) throws UniRPCPacketException {
/* 1407 */     if (paramInt == 0) {
/*      */       
/* 1409 */       resetData();
/*      */     } else {
/* 1411 */       if (paramInt != this.currentArgumentCount)
/*      */       {
/* 1413 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1416 */       if (paramInt >= 2048)
/*      */       {
/* 1418 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1423 */     this.dataInfoBuffer[paramInt * 8 + 0] = (byte)(paramArrayOfbyte.length >>> 24 & 0xFF);
/* 1424 */     this.dataInfoBuffer[paramInt * 8 + 1] = (byte)(paramArrayOfbyte.length >>> 16 & 0xFF);
/* 1425 */     this.dataInfoBuffer[paramInt * 8 + 2] = (byte)(paramArrayOfbyte.length >>> 8 & 0xFF);
/* 1426 */     this.dataInfoBuffer[paramInt * 8 + 3] = (byte)(paramArrayOfbyte.length >>> 0 & 0xFF);
/*      */ 
/*      */ 
/*      */     
/* 1430 */     this.dataInfoBuffer[paramInt * 8 + 4] = 0;
/* 1431 */     this.dataInfoBuffer[paramInt * 8 + 5] = 0;
/* 1432 */     this.dataInfoBuffer[paramInt * 8 + 6] = 0;
/* 1433 */     this.dataInfoBuffer[paramInt * 8 + 7] = 3;
/*      */     
/* 1435 */     this.currentArgumentCount++;
/*      */     
/* 1437 */     if (paramArrayOfbyte.length + 3 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1439 */       increaseDataBuffer(paramArrayOfbyte.length + 3);
/*      */     }
/*      */     
/* 1442 */     for (byte b = 0; b < paramArrayOfbyte.length; b++)
/*      */     {
/* 1444 */       this.dataBuffer[this.dataOffset++] = paramArrayOfbyte[b];
/*      */     }
/*      */     
/* 1447 */     this.dataOffset += (paramArrayOfbyte.length + 3 & 0xFFFFFFFC) - paramArrayOfbyte.length;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeChars(int paramInt, byte[] paramArrayOfbyte) throws UniRPCPacketException {
/* 1458 */     if (paramInt == 0) {
/*      */       
/* 1460 */       resetData();
/*      */     } else {
/* 1462 */       if (paramInt != this.currentArgumentCount)
/*      */       {
/* 1464 */         throw new UniRPCPacketException("All packet arguments must be inserted in order, starting with zero.", 81010);
/*      */       }
/*      */       
/* 1467 */       if (paramInt >= 2048)
/*      */       {
/* 1469 */         throw new UniRPCPacketException("A maximum of 2048 packet arguments are supported.", 81010);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1474 */     this.dataInfoBuffer[paramInt * 8 + 0] = (byte)(paramArrayOfbyte.length >>> 24 & 0xFF);
/* 1475 */     this.dataInfoBuffer[paramInt * 8 + 1] = (byte)(paramArrayOfbyte.length >>> 16 & 0xFF);
/* 1476 */     this.dataInfoBuffer[paramInt * 8 + 2] = (byte)(paramArrayOfbyte.length >>> 8 & 0xFF);
/* 1477 */     this.dataInfoBuffer[paramInt * 8 + 3] = (byte)(paramArrayOfbyte.length >>> 0 & 0xFF);
/*      */ 
/*      */     
/* 1480 */     this.dataInfoBuffer[paramInt * 8 + 4] = 0;
/* 1481 */     this.dataInfoBuffer[paramInt * 8 + 5] = 0;
/* 1482 */     this.dataInfoBuffer[paramInt * 8 + 6] = 0;
/* 1483 */     this.dataInfoBuffer[paramInt * 8 + 7] = 2;
/*      */     
/* 1485 */     this.currentArgumentCount++;
/*      */     
/* 1487 */     if (paramArrayOfbyte.length + 4 > this.dataBuffer.length - this.dataOffset)
/*      */     {
/* 1489 */       increaseDataBuffer(paramArrayOfbyte.length + 4);
/*      */     }
/*      */     
/* 1492 */     for (byte b = 0; b < paramArrayOfbyte.length; b++)
/*      */     {
/* 1494 */       this.dataBuffer[this.dataOffset++] = paramArrayOfbyte[b];
/*      */     }
/* 1496 */     this.dataBuffer[this.dataOffset++] = 0;
/*      */ 
/*      */     
/* 1499 */     this.dataOffset += (paramArrayOfbyte.length + 1 + 3 & 0xFFFFFFFC) - paramArrayOfbyte.length + 1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeMessageType(int paramInt) {
/* 1510 */     this.headerBuffer[8] = (byte)(paramInt >>> 24 & 0xFF);
/* 1511 */     this.headerBuffer[9] = (byte)(paramInt >>> 16 & 0xFF);
/* 1512 */     this.headerBuffer[10] = (byte)(paramInt >>> 8 & 0xFF);
/* 1513 */     this.headerBuffer[11] = (byte)(paramInt >>> 0 & 0xFF);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeReturnCode(int paramInt) {
/* 1524 */     this.headerBuffer[16] = (byte)(paramInt >>> 24 & 0xFF);
/* 1525 */     this.headerBuffer[17] = (byte)(paramInt >>> 16 & 0xFF);
/* 1526 */     this.headerBuffer[18] = (byte)(paramInt >>> 8 & 0xFF);
/* 1527 */     this.headerBuffer[19] = (byte)(paramInt >>> 0 & 0xFF);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void compress() {
/* 1542 */     if (this.currentCompressionThreshold > 0 && this.currentArgumentCount * 8 + this.dataOffset >= this.currentCompressionThreshold) {
/*      */ 
/*      */ 
/*      */       
/* 1546 */       this.dataBufferCompressed = this.dataBufferEncrypted;
/* 1547 */       writeHeaderLength(this.dataBufferCompressed.length);
/* 1548 */       writeCompressionMask((byte)1);
/*      */     }
/*      */     else {
/*      */       
/* 1552 */       this.dataBufferCompressed = this.dataBufferEncrypted;
/* 1553 */       writeHeaderLength(this.dataBufferCompressed.length);
/* 1554 */       writeCompressionMask((byte)0);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int dataItemOffset(int paramInt) {
/* 1571 */     int i = 0;
/* 1572 */     for (byte b = 0; b < paramInt; b++) {
/*      */ 
/*      */       
/* 1575 */       int k, m, j = ((this.dataInfoBuffer[b * 8 + 4] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 5] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 6] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 7] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1581 */       switch (j) {
/*      */         
/*      */         case 0:
/* 1584 */           i += true;
/*      */           break;
/*      */         case 1:
/* 1587 */           i += true;
/*      */           break;
/*      */         
/*      */         case 2:
/*      */         case 6:
/* 1592 */           k = ((this.dataInfoBuffer[b * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1599 */           m = k + 1;
/* 1600 */           i += m;
/*      */ 
/*      */           
/* 1603 */           i += (m + 3 & 0xFFFFFFFC) - m;
/*      */           break;
/*      */         
/*      */         case 4:
/* 1607 */           k = ((this.dataInfoBuffer[b * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1612 */           i += 4 * k;
/*      */           break;
/*      */         
/*      */         case 5:
/* 1616 */           k = ((this.dataInfoBuffer[b * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1621 */           i += 8 * k;
/*      */           break;
/*      */         
/*      */         case 3:
/* 1625 */           k = ((this.dataInfoBuffer[b * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1631 */           i += k;
/*      */ 
/*      */           
/* 1634 */           i += (k + 3 & 0xFFFFFFFC) - k;
/*      */           break;
/*      */         
/*      */         default:
/* 1638 */           k = ((this.dataInfoBuffer[b * 8 + 0] & 0xFF) << 24) + ((this.dataInfoBuffer[b * 8 + 1] & 0xFF) << 16) + ((this.dataInfoBuffer[b * 8 + 2] & 0xFF) << 8) + ((this.dataInfoBuffer[b * 8 + 3] & 0xFF) << 0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1644 */           i += k;
/*      */ 
/*      */           
/* 1647 */           i += (k + 3 & 0xFFFFFFFC) - k;
/*      */           break;
/*      */       } 
/*      */     } 
/* 1651 */     return i;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void decompress() {
/* 1664 */     if (this.headerBuffer[13] == 1) {
/*      */       
/* 1666 */       this.dataBufferEncrypted = this.dataBufferCompressed;
/*      */     }
/*      */     else {
/*      */       
/* 1670 */       this.dataBufferEncrypted = this.dataBufferCompressed;
/*      */     } 
/*      */     
/* 1673 */     this.dataBufferCompressed = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void decrypt() {
/* 1685 */     byte b = readEncryptionMask();
/* 1686 */     int i = this.dataBufferEncrypted.length - this.currentArgumentCount * 8;
/* 1687 */     resizeDataBuffer(i);
/* 1688 */     this.dataOffset = i;
/*      */     
/* 1690 */     if (b == 1) {
/*      */ 
/*      */       
/* 1693 */       byte b1 = 0;
/* 1694 */       for (b1 = 0; b1 < this.currentArgumentCount * 8; b1++)
/*      */       {
/* 1696 */         this.dataInfoBuffer[b1] = (byte)(this.dataBufferEncrypted[b1] ^ (byte)this.currentVersion);
/*      */       }
/* 1698 */       for (byte b2 = 0; b2 < this.dataOffset; b2++, b1++)
/*      */       {
/* 1700 */         this.dataBuffer[b2] = (byte)(this.dataBufferEncrypted[b1] ^ (byte)this.currentVersion);
/*      */       
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/* 1706 */       System.arraycopy(this.dataBufferEncrypted, 0, this.dataInfoBuffer, 0, this.currentArgumentCount * 8);
/* 1707 */       System.arraycopy(this.dataBufferEncrypted, this.currentArgumentCount * 8, this.dataBuffer, 0, this.dataOffset);
/*      */     } 
/* 1709 */     writeHeaderLength(this.currentArgumentCount * 8 + this.dataOffset);
/*      */ 
/*      */ 
/*      */     
/* 1713 */     this.dataBufferEncrypted = null;
/* 1714 */     if (i > UniTokens.UNIRPC_SOCKETREAD_MAX_SIZE)
/*      */     {
/* 1716 */       System.gc();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void encrypt(byte paramByte) {
/* 1731 */     this.dataBufferEncrypted = new byte[this.currentArgumentCount * 8 + this.dataOffset];
/* 1732 */     if (paramByte == 1) {
/*      */ 
/*      */       
/* 1735 */       byte b1 = 0;
/* 1736 */       for (b1 = 0; b1 < this.currentArgumentCount * 8; b1++)
/*      */       {
/* 1738 */         this.dataBufferEncrypted[b1] = (byte)(this.dataInfoBuffer[b1] ^ (byte)this.currentVersion);
/*      */       }
/* 1740 */       for (byte b2 = 0; b2 < this.dataOffset; b2++, b1++)
/*      */       {
/* 1742 */         this.dataBufferEncrypted[b1] = (byte)(this.dataBuffer[b2] ^ (byte)this.currentVersion);
/*      */       
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/* 1748 */       System.arraycopy(this.dataInfoBuffer, 0, this.dataBufferEncrypted, 0, this.currentArgumentCount * 8);
/* 1749 */       System.arraycopy(this.dataBuffer, 0, this.dataBufferEncrypted, this.currentArgumentCount * 8, this.dataOffset);
/*      */     } 
/*      */     
/* 1752 */     writeEncryptionMask(paramByte);
/* 1753 */     writeArgumentCount(this.currentArgumentCount);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void increaseDataBuffer(int paramInt) {
/* 1766 */     byte[] arrayOfByte = new byte[this.dataBuffer.length + (paramInt / 32768 + 1) * 32768];
/* 1767 */     System.arraycopy(this.dataBuffer, 0, arrayOfByte, 0, this.dataBuffer.length);
/* 1768 */     this.dataBuffer = arrayOfByte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int readArgumentCount() {
/* 1778 */     return ((this.headerBuffer[20] & 0xFF) << 8) + ((this.headerBuffer[21] & 0xFF) << 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int readHeaderLength() {
/* 1790 */     return ((this.headerBuffer[4] & 0xFF) << 24) + ((this.headerBuffer[5] & 0xFF) << 16) + ((this.headerBuffer[6] & 0xFF) << 8) + ((this.headerBuffer[7] & 0xFF) << 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void resetData() {
/* 1806 */     this.dataOffset = 0;
/* 1807 */     this.currentArgumentCount = 0;
/* 1808 */     this.isCompressed = false;
/* 1809 */     this.isEncrypted = false;
/* 1810 */     if (this.dataBuffer.length > 32768)
/*      */     {
/* 1812 */       this.dataBuffer = new byte[32768];
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void resetHeader() {
/* 1824 */     for (byte b = 0; b < this.headerBuffer.length; b++)
/*      */     {
/* 1826 */       this.headerBuffer[b] = 0;
/*      */     }
/*      */     
/* 1829 */     this.headerBuffer[0] = 108;
/*      */     
/* 1831 */     this.headerBuffer[1] = (byte)(this.currentVersion >>> 0 & 0xFF);
/*      */     
/* 1833 */     this.headerBuffer[8] = 0;
/* 1834 */     this.headerBuffer[9] = 0;
/* 1835 */     this.headerBuffer[10] = 0;
/* 1836 */     this.headerBuffer[11] = 0;
/*      */     
/* 1838 */     this.headerBuffer[12] = 2;
/*      */ 
/*      */     
/* 1841 */     this.headerBuffer[13] = 0;
/*      */     
/* 1843 */     this.headerBuffer[14] = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void resizeDataBuffer(int paramInt) {
/* 1856 */     if (paramInt > this.dataBuffer.length || this.dataBuffer.length != 32768)
/*      */     {
/*      */ 
/*      */       
/* 1860 */       if (paramInt > this.dataBuffer.length)
/*      */       {
/*      */ 
/*      */         
/* 1864 */         if (paramInt > this.dataBuffer.length) {
/*      */ 
/*      */           
/* 1867 */           this.dataBuffer = new byte[(paramInt / 32768 + 1) * 32768];
/*      */         
/*      */         }
/*      */         else {
/*      */           
/* 1872 */           this.dataBuffer = new byte[32768];
/*      */         } 
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeArgumentCount(int paramInt) {
/* 1884 */     this.headerBuffer[20] = (byte)(paramInt >>> 8 & 0xFF);
/* 1885 */     this.headerBuffer[21] = (byte)(paramInt >>> 0 & 0xFF);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeCompressionMask(byte paramByte) {
/* 1896 */     this.headerBuffer[13] = paramByte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeEncryptionMask(byte paramByte) {
/* 1907 */     this.headerBuffer[14] = paramByte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeHeaderLength(int paramInt) {
/* 1918 */     this.headerBuffer[4] = (byte)(paramInt >>> 24 & 0xFF);
/* 1919 */     this.headerBuffer[5] = (byte)(paramInt >>> 16 & 0xFF);
/* 1920 */     this.headerBuffer[6] = (byte)(paramInt >>> 8 & 0xFF);
/* 1921 */     this.headerBuffer[7] = (byte)(paramInt >>> 0 & 0xFF);
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\unirpc\UniRPCPMessage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */