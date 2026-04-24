/*      */ package asjava.uniclientlibs;
/*      */ 
/*      */ import asjava.unirpc.UniRPCException;
/*      */ import asjava.unirpc.UniRPCPacket;
/*      */ import java.io.Serializable;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.CharBuffer;
/*      */ import java.nio.charset.Charset;
/*      */ import java.util.HashMap;
/*      */ import java.util.Vector;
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
/*      */ public class UniString
/*      */   implements Serializable
/*      */ {
/*      */   protected byte[] byteValue;
/*      */   protected int count;
/*      */   protected char[] charValue;
/*      */   
/*      */   public UniString() {
/*   74 */     this(16);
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
/*      */   public UniString(int paramInt) {
/*   86 */     if (paramInt < 0) {
/*   87 */       paramInt = 0;
/*      */     }
/*   89 */     this.byteValue = new byte[paramInt];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString(String paramString) {
/*  100 */     ByteBuffer byteBuffer = this.charset.encode(paramString);
/*  101 */     this.count = byteBuffer.limit();
/*  102 */     this.byteValue = new byte[this.count];
/*  103 */     byteBuffer.get(this.byteValue);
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
/*      */   public UniString(UniString paramUniString) {
/*  115 */     if (paramUniString != null) {
/*  116 */       this.uniConnection = paramUniString.uniConnection;
/*  117 */       if (this.uniConnection != null) {
/*  118 */         setMarks(this.uniConnection.getByteMarks());
/*  119 */         setEncoding(this.uniConnection.getEncoding());
/*      */       } 
/*  121 */       this.byteValue = paramUniString.getBytes();
/*  122 */       this.count = this.byteValue.length;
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
/*      */   public UniString(Object paramObject) {
/*  134 */     if (paramObject instanceof byte[]) {
/*  135 */       byte[] arrayOfByte = (byte[])paramObject;
/*  136 */       if (arrayOfByte == null) {
/*  137 */         this.byteValue = new byte[16];
/*  138 */         this.count = 0;
/*      */       } else {
/*  140 */         this.byteValue = new byte[arrayOfByte.length];
/*  141 */         System.arraycopy(arrayOfByte, 0, this.byteValue, 0, arrayOfByte.length);
/*  142 */         this.count = this.byteValue.length;
/*      */       } 
/*  144 */     } else if (paramObject instanceof UniString) {
/*  145 */       UniString uniString = (UniString)paramObject;
/*  146 */       this.uniConnection = uniString.uniConnection;
/*  147 */       if (this.uniConnection != null) {
/*  148 */         setMarks(this.uniConnection.getByteMarks());
/*  149 */         setEncoding(this.uniConnection.getEncoding());
/*      */       } 
/*  151 */       this.byteValue = uniString.getBytes();
/*  152 */       this.count = this.byteValue.length;
/*      */     } else {
/*  154 */       ByteBuffer byteBuffer = this.charset.encode(paramObject.toString());
/*  155 */       this.count = byteBuffer.limit();
/*  156 */       this.byteValue = new byte[this.count];
/*  157 */       byteBuffer.get(this.byteValue);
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
/*      */   public UniString(UniConnection paramUniConnection) {
/*  172 */     this.byteValue = new byte[16];
/*  173 */     if (paramUniConnection != null) {
/*  174 */       this.uniConnection = paramUniConnection;
/*  175 */       setMarks(paramUniConnection.getByteMarks());
/*  176 */       setEncoding(paramUniConnection.getEncoding());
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
/*      */   public UniString(UniConnection paramUniConnection, Object paramObject) {
/*  190 */     if (paramObject instanceof byte[]) {
/*  191 */       byte[] arrayOfByte = (byte[])paramObject;
/*  192 */       if (paramUniConnection != null) {
/*  193 */         this.uniConnection = paramUniConnection;
/*  194 */         setMarks(paramUniConnection.getByteMarks());
/*  195 */         setEncoding(paramUniConnection.getEncoding());
/*      */       } 
/*  197 */       if (arrayOfByte == null) {
/*  198 */         this.byteValue = new byte[16];
/*  199 */         this.count = 0;
/*      */       } else {
/*  201 */         this.byteValue = new byte[arrayOfByte.length];
/*  202 */         System.arraycopy(arrayOfByte, 0, this.byteValue, 0, arrayOfByte.length);
/*  203 */         this.count = this.byteValue.length;
/*      */       } 
/*  205 */     } else if (paramObject instanceof UniString) {
/*  206 */       UniString uniString = (UniString)paramObject;
/*  207 */       this.uniConnection = uniString.uniConnection;
/*  208 */       if (this.uniConnection != null) {
/*  209 */         setMarks(this.uniConnection.getByteMarks());
/*  210 */         setEncoding(this.uniConnection.getEncoding());
/*      */       } 
/*  212 */       this.byteValue = uniString.getBytes();
/*  213 */       this.count = this.byteValue.length;
/*      */     } else {
/*      */       
/*  216 */       if (paramUniConnection != null) {
/*  217 */         this.uniConnection = paramUniConnection;
/*  218 */         setMarks(paramUniConnection.getByteMarks());
/*  219 */         setEncoding(paramUniConnection.getEncoding());
/*      */       } 
/*  221 */       ByteBuffer byteBuffer = this.charset.encode(paramObject.toString());
/*  222 */       this.count = byteBuffer.limit();
/*  223 */       this.byteValue = new byte[this.count];
/*  224 */       byteBuffer.get(this.byteValue);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public UniString(UniConnection paramUniConnection, byte[] paramArrayOfbyte) {
/*  230 */     byte[] arrayOfByte = paramArrayOfbyte;
/*      */     
/*  232 */     if (paramUniConnection != null) {
/*  233 */       this.uniConnection = paramUniConnection;
/*  234 */       setMarks(paramUniConnection.getByteMarks());
/*  235 */       setEncoding(paramUniConnection.getEncoding());
/*      */     } 
/*  237 */     if (arrayOfByte == null) {
/*  238 */       this.byteValue = new byte[16];
/*  239 */       this.count = 0;
/*      */     }
/*      */     else {
/*      */       
/*  243 */       this.byteValue = arrayOfByte;
/*  244 */       this.count = this.byteValue.length;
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
/*      */   public boolean alpha() throws UniStringException {
/*  260 */     if (this.uniConnection != null && this.uniConnection.isNLSEnabled()) {
/*  261 */       return alpha(this.uniConnection);
/*      */     }
/*      */     
/*  264 */     checkChanged();
/*  265 */     for (byte b = 0; b < this.charValue.length; b++) {
/*  266 */       if (!Character.isLetter(this.charValue[b]))
/*  267 */         return false; 
/*      */     } 
/*  269 */     return true;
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
/*      */   
/*      */   public boolean alpha(UniConnection paramUniConnection) throws UniStringException {
/*  289 */     if (!paramUniConnection.isNLSEnabled()) {
/*  290 */       return alpha();
/*      */     }
/*  292 */     synchronized (this) {
/*      */       
/*  294 */       this.uniConnection = paramUniConnection;
/*      */ 
/*      */       
/*  297 */       if (this.inPacket == null || this.outPacket == null) {
/*  298 */         this.inPacket = new UniRPCPacket(this.uniConnection.connection);
/*  299 */         this.outPacket = new UniRPCPacket(this.uniConnection.connection);
/*      */       } 
/*  301 */       this.outPacket.write(0, 1);
/*  302 */       this.outPacket.write(1, getBytes());
/*  303 */       this.uniConnection.connection.call(this.outPacket, this.inPacket, 
/*  304 */           (byte)this.uniConnection.getDefaultEncryptionType());
/*      */       
/*  306 */       if (this.inPacket.readInteger(0) == 0) {
/*  307 */         return false;
/*      */       }
/*  309 */       return true;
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
/*      */   public synchronized void append(String paramString) {
/*  325 */     byte[] arrayOfByte = encode(paramString);
/*  326 */     append(arrayOfByte);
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
/*      */   public synchronized void append(Object paramObject) {
/*  338 */     byte[] arrayOfByte = getByteValue(paramObject);
/*  339 */     append(arrayOfByte);
/*      */   }
/*      */   
/*      */   protected synchronized void append(UniString paramUniString) {
/*  343 */     if (paramUniString != null) {
/*  344 */       append(paramUniString.getBytes());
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
/*      */   public synchronized void append(char[] paramArrayOfchar) {
/*  356 */     append(paramArrayOfchar, 0, paramArrayOfchar.length);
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
/*      */   public synchronized void append(char[] paramArrayOfchar, int paramInt1, int paramInt2) {
/*  372 */     byte[] arrayOfByte = encode(paramArrayOfchar, paramInt1, paramInt2);
/*  373 */     append(arrayOfByte);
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
/*      */   public synchronized void append(boolean paramBoolean) {
/*  385 */     append(String.valueOf(paramBoolean));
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
/*      */   public synchronized void append(char paramChar) {
/*  397 */     char[] arrayOfChar = new char[1];
/*  398 */     arrayOfChar[0] = paramChar;
/*  399 */     append(arrayOfChar);
/*      */   }
/*      */   
/*      */   public synchronized void append(byte paramByte) {
/*  403 */     checkDynChanged();
/*  404 */     byte[] arrayOfByte = new byte[1];
/*  405 */     arrayOfByte[0] = paramByte;
/*      */     
/*  407 */     append(arrayOfByte);
/*      */   }
/*      */   
/*      */   public synchronized void append(byte[] paramArrayOfbyte) {
/*  411 */     checkDynChanged();
/*      */     
/*  413 */     ensureCapacity(this.count + paramArrayOfbyte.length);
/*  414 */     System.arraycopy(paramArrayOfbyte, 0, this.byteValue, this.count, paramArrayOfbyte.length);
/*  415 */     this.count += paramArrayOfbyte.length;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  421 */     this.valueChanged = true;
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
/*      */   public synchronized void append(int paramInt) {
/*  434 */     append(String.valueOf(paramInt));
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
/*      */   public synchronized void append(long paramLong) {
/*  446 */     append(String.valueOf(paramLong));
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
/*      */   public synchronized void append(float paramFloat) {
/*  458 */     append(String.valueOf(paramFloat));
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
/*      */   public synchronized void append(double paramDouble) {
/*  470 */     append(String.valueOf(paramDouble));
/*      */   }
/*      */   
/*      */   protected static int indexOf(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, int paramInt) {
/*  474 */     if (paramInt < 0)
/*  475 */       paramInt = 0; 
/*  476 */     int i = paramArrayOfbyte2.length;
/*  477 */     if (i > 0) {
/*  478 */       if (i + paramInt > paramArrayOfbyte1.length)
/*  479 */         return -1; 
/*  480 */       byte b = paramArrayOfbyte2[0];
/*  481 */       int j = i;
/*      */       while (true) {
/*  483 */         int k = indexOf(paramArrayOfbyte1, b, paramInt);
/*  484 */         if (k == -1 || i + k > paramArrayOfbyte1.length)
/*  485 */           return -1; 
/*  486 */         int m = k; byte b1 = 0;
/*  487 */         while (++b1 < j && paramArrayOfbyte1[++m] == paramArrayOfbyte2[b1]);
/*      */         
/*  489 */         if (b1 == j)
/*  490 */           return k; 
/*  491 */         paramInt = k + 1;
/*      */       } 
/*      */     } 
/*  494 */     return (paramInt < paramArrayOfbyte1.length) ? paramInt : paramArrayOfbyte1.length;
/*      */   }
/*      */   
/*      */   protected static int indexOf(byte[] paramArrayOfbyte, byte paramByte, int paramInt) {
/*  498 */     int i = paramArrayOfbyte.length;
/*  499 */     if (paramInt < i) {
/*  500 */       if (paramInt < 0)
/*  501 */         paramInt = 0; 
/*  502 */       for (int j = paramInt; j < i; j++) {
/*  503 */         if (paramArrayOfbyte[j] == paramByte)
/*  504 */           return j; 
/*      */       } 
/*      */     } 
/*  507 */     return -1;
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
/*      */   public void change(Object paramObject1, Object paramObject2) {
/*  522 */     change(paramObject1, paramObject2, 0, 0);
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
/*      */   
/*      */   public void change(Object paramObject1, Object paramObject2, int paramInt) {
/*  542 */     change(paramObject1, paramObject2, paramInt, 0);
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void change(Object paramObject1, Object paramObject2, int paramInt1, int paramInt2) {
/*      */     byte[] arrayOfByte2, arrayOfByte3;
/*  566 */     char[] arrayOfChar = decode(this.byteValue, 0, this.count);
/*      */     
/*  568 */     if (paramInt2 < 0) {
/*  569 */       paramInt2 = 0;
/*      */     }
/*  571 */     byte[] arrayOfByte1 = encode(arrayOfChar, 0, paramInt2);
/*      */ 
/*      */     
/*  574 */     if (paramObject1 instanceof byte[]) {
/*  575 */       arrayOfByte2 = (byte[])paramObject1;
/*      */     } else {
/*  577 */       arrayOfByte2 = encode(paramObject1.toString());
/*      */     } 
/*  579 */     if (paramObject2 instanceof byte[]) {
/*  580 */       arrayOfByte3 = (byte[])paramObject2;
/*      */     } else {
/*  582 */       arrayOfByte3 = encode(paramObject2.toString());
/*      */     } 
/*  584 */     change(arrayOfByte2, arrayOfByte3, paramInt1, arrayOfByte1.length);
/*      */   }
/*      */ 
/*      */   
/*      */   private synchronized void change(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, int paramInt1, int paramInt2) {
/*  589 */     boolean bool = true;
/*  590 */     int i = 0;
/*  591 */     int j = 0, k = 0;
/*      */ 
/*      */ 
/*      */     
/*  595 */     checkDynChanged();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  600 */     if (paramArrayOfbyte1.length == 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  605 */     if (paramInt1 < 0)
/*  606 */       paramInt1 = 0; 
/*  607 */     if (paramInt2 < 0) {
/*  608 */       paramInt2 = 0;
/*      */     }
/*      */     
/*  611 */     while (i != paramInt2 && k != -1) {
/*  612 */       k = indexOf(this.byteValue, paramArrayOfbyte1, k);
/*  613 */       if (k != -1) {
/*  614 */         i++;
/*  615 */         j = k;
/*  616 */         k += paramArrayOfbyte1.length;
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  623 */     if (paramInt2 != i && k == -1) {
/*      */       return;
/*      */     }
/*      */     
/*  627 */     while (bool) {
/*      */       
/*  629 */       j = indexOf(this.byteValue, paramArrayOfbyte1, j);
/*      */ 
/*      */       
/*  632 */       if (j == -1) {
/*  633 */         bool = false;
/*      */         continue;
/*      */       } 
/*  636 */       int m = this.count - paramArrayOfbyte1.length + paramArrayOfbyte2.length;
/*  637 */       ensureCapacity(m);
/*      */       
/*  639 */       byte[] arrayOfByte = new byte[m];
/*      */ 
/*      */       
/*  642 */       if (j > 0) {
/*  643 */         System.arraycopy(this.byteValue, 0, arrayOfByte, 0, j);
/*      */       }
/*      */       
/*  646 */       System.arraycopy(paramArrayOfbyte2, 0, arrayOfByte, j, paramArrayOfbyte2.length);
/*      */ 
/*      */ 
/*      */       
/*  650 */       System.arraycopy(this.byteValue, j + paramArrayOfbyte1.length, arrayOfByte, j + paramArrayOfbyte2.length, this.count - paramArrayOfbyte1.length - j);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  655 */       this.count = this.count - paramArrayOfbyte1.length + paramArrayOfbyte2.length;
/*  656 */       this.byteValue = arrayOfByte;
/*      */       
/*  658 */       j += paramArrayOfbyte2.length;
/*      */       
/*  660 */       i++;
/*  661 */       if (i == paramInt1 && paramInt1 != 0) {
/*  662 */         bool = false;
/*      */       }
/*  664 */       this.valueChanged = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void checkChanged() {
/*  675 */     if (this.valueChanged == true) {
/*      */       
/*  677 */       constructDynArray();
/*      */     }
/*  679 */     else if (this.dynArrayChanged == true) {
/*      */       
/*  681 */       collapseDynArray();
/*      */     } 
/*      */     
/*  684 */     this.charValue = decode(this.byteValue, 0, this.count);
/*      */   }
/*      */   
/*      */   protected void checkDynChanged() {
/*  688 */     if (this.dynArrayChanged == true)
/*      */     {
/*  690 */       collapseDynArray();
/*      */     }
/*      */   }
/*      */   
/*      */   protected void checkBytesChanged() {
/*  695 */     if (this.valueChanged == true)
/*      */     {
/*  697 */       constructDynArray();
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
/*      */   public synchronized char charAt(int paramInt) throws UniStringException {
/*  712 */     if (paramInt < 0 || paramInt >= this.count) {
/*  713 */       throw new UniStringException(14022);
/*      */     }
/*      */     
/*  716 */     checkChanged();
/*      */     
/*  718 */     return this.charValue[paramInt];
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
/*      */ 
/*      */   
/*      */   public int compareTo(Object paramObject) {
/*  739 */     return toString().compareTo(paramObject.toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static byte[] subByteArray(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
/*  747 */     int i = paramInt2 - paramInt1;
/*  748 */     if (i < 0)
/*  749 */       i = 0; 
/*  750 */     byte[] arrayOfByte = new byte[i];
/*  751 */     System.arraycopy(paramArrayOfbyte, paramInt1, arrayOfByte, 0, i);
/*  752 */     return arrayOfByte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void constructDynArray() {
/*  759 */     byte[] arrayOfByte = new byte[this.count];
/*  760 */     System.arraycopy(this.byteValue, 0, arrayOfByte, 0, this.count);
/*      */     
/*  762 */     int i = 0, j = 0;
/*  763 */     int k = 0, m = 0;
/*  764 */     int n = 0, i1 = 0;
/*      */     
/*  766 */     this.valueChanged = false;
/*  767 */     this.dynArrayChanged = false;
/*      */     
/*  769 */     this.dynArray = new Vector();
/*      */ 
/*      */     
/*  772 */     if (arrayOfByte == null || this.count == 0) {
/*      */       return;
/*      */     }
/*  775 */     while (i != -1) {
/*  776 */       byte[] arrayOfByte1; Vector<Vector> vector = new Vector();
/*  777 */       this.dynArray.addElement(vector);
/*  778 */       j = indexOf(arrayOfByte, getMarkByte(1), i);
/*      */       
/*  780 */       if (j != -1) {
/*  781 */         arrayOfByte1 = subByteArray(arrayOfByte, i, j);
/*      */       } else {
/*      */         
/*  784 */         arrayOfByte1 = subByteArray(arrayOfByte, i, this.count);
/*      */       } 
/*  786 */       k = 0;
/*      */       
/*  788 */       while (k != -1) {
/*  789 */         byte[] arrayOfByte2; Vector<byte[]> vector1 = new Vector();
/*  790 */         vector.addElement(vector1);
/*  791 */         m = indexOf(arrayOfByte1, getMarkByte(2), k);
/*      */ 
/*      */         
/*  794 */         if (m != -1) {
/*  795 */           arrayOfByte2 = subByteArray(arrayOfByte1, k, m);
/*      */         } else {
/*  797 */           arrayOfByte2 = subByteArray(arrayOfByte1, k, arrayOfByte1.length);
/*      */         } 
/*  799 */         n = 0;
/*  800 */         while (n != -1) {
/*  801 */           byte[] arrayOfByte3; i1 = indexOf(arrayOfByte2, getMarkByte(3), n);
/*      */           
/*  803 */           if (i1 != -1) {
/*  804 */             arrayOfByte3 = subByteArray(arrayOfByte2, n, i1);
/*      */           } else {
/*  806 */             arrayOfByte3 = subByteArray(arrayOfByte2, n, arrayOfByte2.length);
/*      */           } 
/*  808 */           vector1.addElement(arrayOfByte3);
/*      */           
/*  810 */           if (i1 != -1)
/*  811 */             i1++; 
/*  812 */           n = i1;
/*      */         } 
/*      */         
/*  815 */         if (m != -1)
/*  816 */           m++; 
/*  817 */         k = m;
/*      */       } 
/*      */       
/*  820 */       if (j != -1)
/*  821 */         j++; 
/*  822 */       i = j;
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void convert(UniConnection paramUniConnection, Object paramObject1, Object paramObject2) throws UniStringException {
/*  843 */     synchronized (this) {
/*      */       
/*  845 */       if (!paramUniConnection.isNLSEnabled()) {
/*  846 */         convert(paramObject1, paramObject2);
/*      */       }
/*      */       
/*  849 */       String str1 = paramObject1.toString();
/*  850 */       String str2 = paramObject2.toString();
/*      */       
/*      */       try {
/*  853 */         this.uniConnection = paramUniConnection;
/*      */         
/*  855 */         if (this.inPacket == null || this.outPacket == null) {
/*  856 */           this.inPacket = new UniRPCPacket(this.uniConnection.connection);
/*  857 */           this.outPacket = new UniRPCPacket(this.uniConnection.connection);
/*      */         } 
/*  859 */         this.outPacket.write(0, 9);
/*  860 */         this.outPacket.write(1, encode(str1));
/*  861 */         this.outPacket.write(2, encode(str2));
/*  862 */         this.outPacket.write(3, getBytes());
/*      */         
/*  864 */         this.uniConnection.connection.call(this.outPacket, this.inPacket, 
/*  865 */             (byte)this.uniConnection.getDefaultEncryptionType());
/*      */         
/*  867 */         int i = this.inPacket.readInteger(0);
/*      */         
/*  869 */         if (i == 0) {
/*  870 */           byte[] arrayOfByte = this.inPacket.readBytes(1);
/*  871 */           checkChanged();
/*  872 */           this.count = 0;
/*  873 */           append(arrayOfByte);
/*      */         } else {
/*  875 */           throw new UniStringException(i);
/*      */         }
/*      */       
/*  878 */       } catch (UniRPCException uniRPCException) {
/*  879 */         throw new UniStringException(uniRPCException.getErrorCode());
/*      */       } 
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
/*      */   
/*      */   public synchronized void convert(Object paramObject1, Object paramObject2) throws UniStringException {
/*  898 */     if (null == paramObject1 || null == paramObject2) {
/*  899 */       throw new UniStringException();
/*      */     }
/*  901 */     char[] arrayOfChar1 = paramObject1.toString().toCharArray();
/*  902 */     char[] arrayOfChar2 = paramObject2.toString().toCharArray();
/*      */     
/*  904 */     boolean bool = false;
/*      */     
/*  906 */     char[] arrayOfChar3 = decode(this.byteValue);
/*  907 */     char[] arrayOfChar4 = new char[arrayOfChar3.length];
/*  908 */     byte b1 = 0;
/*  909 */     byte b2 = 0;
/*      */     
/*  911 */     HashMap<Object, Object> hashMap = new HashMap<>();
/*      */     char c;
/*      */     byte b3;
/*  914 */     for (c = Character.MIN_VALUE, b3 = 0; c < arrayOfChar1.length; c++, b3++) {
/*      */       
/*  916 */       if (b3 < arrayOfChar2.length) {
/*  917 */         hashMap.put(Character.valueOf(arrayOfChar1[c]), Character.valueOf(arrayOfChar2[b3]));
/*      */       } else {
/*  919 */         hashMap.put(Character.valueOf(arrayOfChar1[c]), null);
/*      */       } 
/*      */     } 
/*  922 */     while (b1 < arrayOfChar3.length) {
/*      */       
/*  924 */       c = arrayOfChar3[b1];
/*      */ 
/*      */       
/*  927 */       if (hashMap.containsKey(Character.valueOf(c))) {
/*      */         
/*  929 */         b3 = hashMap.get(Character.valueOf(c));
/*  930 */         if (b3 != null) {
/*  931 */           arrayOfChar4[b2++] = ((Character)b3).charValue();
/*      */         }
/*  933 */         bool = true;
/*      */       } else {
/*      */         
/*  936 */         arrayOfChar4[b2++] = c;
/*      */       } 
/*  938 */       b1++;
/*      */     } 
/*      */ 
/*      */     
/*  942 */     if (bool) {
/*      */       
/*  944 */       this.byteValue = encode(arrayOfChar4, 0, b2);
/*  945 */       this.count = this.byteValue.length;
/*  946 */       constructDynArray();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void collapseDynArray() {
/*  955 */     int i = this.dynArray.size();
/*      */     
/*  957 */     UniString uniString = new UniString(this.byteValue.length);
/*      */     
/*  959 */     for (byte b = 0; b < i; b++) {
/*  960 */       Vector<Vector> vector = this.dynArray.elementAt(b);
/*  961 */       int j = vector.size();
/*  962 */       for (byte b1 = 0; b1 < j; b1++) {
/*  963 */         Vector<byte[]> vector1 = vector.elementAt(b1);
/*  964 */         int k = vector1.size();
/*  965 */         for (byte b2 = 0; b2 < k; b2++) {
/*  966 */           byte[] arrayOfByte = vector1.elementAt(b2);
/*  967 */           uniString.append(arrayOfByte);
/*  968 */           if (b2 != k - 1) {
/*  969 */             uniString.append(getMarkByte(3));
/*      */           }
/*      */         } 
/*  972 */         if (b1 != j - 1) {
/*  973 */           uniString.append(getMarkByte(2));
/*      */         }
/*      */       } 
/*  976 */       if (b < i - 1) {
/*  977 */         uniString.append(getMarkByte(1));
/*      */       }
/*      */     } 
/*      */     
/*  981 */     this.byteValue = uniString.getBytes();
/*  982 */     this.count = this.byteValue.length;
/*      */     
/*  984 */     this.valueChanged = false;
/*  985 */     this.dynArrayChanged = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int count() {
/*  995 */     return count(getMarkByte(1));
/*      */   }
/*      */ 
/*      */   
/*      */   private int count(byte paramByte) {
/* 1000 */     checkDynChanged();
/* 1001 */     byte b1 = 0;
/* 1002 */     for (byte b2 = 0; b2 < this.count; b2++) {
/* 1003 */       if (this.byteValue[b2] == paramByte)
/* 1004 */         b1++; 
/*      */     } 
/* 1006 */     return b1;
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
/*      */   public int count(Object paramObject) {
/* 1018 */     String str1 = paramObject.toString();
/* 1019 */     String str2 = toString();
/* 1020 */     int i = str1.length();
/* 1021 */     int j = str2.indexOf(str1);
/* 1022 */     byte b = 0;
/*      */ 
/*      */     
/* 1025 */     if (str2.equals("")) {
/* 1026 */       return 0;
/*      */     }
/*      */     
/* 1029 */     if (i == 0) {
/* 1030 */       return str2.length();
/*      */     }
/*      */     
/* 1033 */     if (j != -1) {
/* 1034 */       b++;
/*      */ 
/*      */       
/* 1037 */       while (j != -1) {
/*      */         
/* 1039 */         j = str2.indexOf(str1, j + i);
/* 1040 */         b++;
/*      */       } 
/*      */ 
/*      */       
/* 1044 */       b--;
/*      */     } 
/*      */     
/* 1047 */     return b;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int dcount() {
/* 1057 */     return count() + 1;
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
/*      */   public int dcount(Object paramObject) {
/* 1069 */     String str = toString();
/*      */ 
/*      */     
/* 1072 */     if (str.equals("")) {
/* 1073 */       return 0;
/*      */     }
/* 1075 */     return count(paramObject) + 1;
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
/*      */   public boolean equals(Object paramObject) {
/* 1090 */     if (this == paramObject) {
/* 1091 */       return true;
/*      */     }
/* 1093 */     if (paramObject != null) {
/* 1094 */       if (paramObject instanceof String) {
/* 1095 */         return paramObject.toString().equals(toString());
/*      */       }
/* 1097 */       if (paramObject instanceof UniString || paramObject instanceof UniDynArray) {
/*      */         
/* 1099 */         byte[] arrayOfByte1 = getBytes();
/* 1100 */         byte[] arrayOfByte2 = ((UniString)paramObject).getBytes();
/* 1101 */         if (arrayOfByte1.length != arrayOfByte2.length)
/* 1102 */           return false; 
/* 1103 */         for (byte b = 0; b < arrayOfByte1.length; b++) {
/* 1104 */           if (arrayOfByte1[b] != arrayOfByte2[b])
/* 1105 */             return false; 
/*      */         } 
/* 1107 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 1111 */     return false;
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
/*      */   public boolean equalsIgnoreCase(Object paramObject) {
/* 1126 */     if (this == paramObject) {
/* 1127 */       return true;
/*      */     }
/* 1129 */     if (paramObject != null && (paramObject instanceof String || paramObject instanceof UniString || paramObject instanceof UniDynArray))
/*      */     {
/*      */       
/* 1132 */       return paramObject.toString().equalsIgnoreCase(toString());
/*      */     }
/* 1134 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] getBytes() {
/* 1144 */     checkDynChanged();
/* 1145 */     byte[] arrayOfByte = new byte[this.count];
/* 1146 */     System.arraycopy(this.byteValue, 0, arrayOfByte, 0, this.count);
/* 1147 */     return arrayOfByte;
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
/*      */   public synchronized void getChars(int paramInt1, int paramInt2, char[] paramArrayOfchar, int paramInt3) throws UniStringException {
/* 1181 */     if (paramInt1 < 0 || paramInt1 >= this.count) {
/* 1182 */       throw new UniStringException(14022);
/*      */     }
/* 1184 */     if (paramInt2 < 0 || paramInt2 > this.count) {
/* 1185 */       throw new UniStringException(14022);
/*      */     }
/* 1187 */     checkChanged();
/* 1188 */     if (paramInt1 < paramInt2) {
/* 1189 */       System.arraycopy(this.charValue, paramInt1, paramArrayOfchar, paramInt3, paramInt2 - paramInt1);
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getMarkCharacter(int paramInt) throws UniStringException {
/* 1210 */     if (paramInt < 0 || paramInt > 4) {
/* 1211 */       throw new UniStringException(14022);
/*      */     }
/* 1213 */     if (this.uniConnection != null) {
/*      */       try {
/* 1215 */         return this.uniConnection.getMarkCharacter(paramInt);
/*      */       }
/* 1217 */       catch (UniConnectionException uniConnectionException) {
/* 1218 */         throw new UniStringException(uniConnectionException.getErrorCode());
/*      */       } 
/*      */     }
/* 1221 */     return UniTokens.defaultMarkArray[paramInt];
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
/*      */   
/*      */   public byte getMarkByte(int paramInt) {
/* 1241 */     return this.marks[paramInt];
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
/*      */   
/*      */   public synchronized UniString iconv(UniConnection paramUniConnection, Object paramObject) throws UniStringException {
/* 1261 */     this.uniStatus = 0;
/*      */     try {
/* 1263 */       this.uniConnection = paramUniConnection;
/* 1264 */       if (this.inPacket == null || this.outPacket == null) {
/* 1265 */         this.inPacket = new UniRPCPacket(this.uniConnection.connection);
/* 1266 */         this.outPacket = new UniRPCPacket(this.uniConnection.connection);
/*      */       } 
/* 1268 */       this.outPacket.write(0, 26);
/* 1269 */       this.outPacket.write(1, getBytes());
/* 1270 */       this.outPacket.write(2, encode(paramObject.toString()));
/*      */       
/* 1272 */       this.uniConnection.connection.call(this.outPacket, this.inPacket, 
/* 1273 */           (byte)this.uniConnection.getDefaultEncryptionType());
/*      */ 
/*      */       
/* 1276 */       if (this.inPacket.readInteger(0) == 0) {
/* 1277 */         this.uniStatus = this.inPacket.readInteger(1);
/* 1278 */         if (this.uniStatus == 0) {
/*      */           
/* 1280 */           UniString uniString = new UniString(paramUniConnection, this.inPacket.readBytes(2));
/* 1281 */           uniString.uniStatus = this.uniStatus;
/* 1282 */           return uniString;
/*      */         } 
/*      */       } 
/* 1285 */       return this;
/* 1286 */     } catch (UniException uniException) {
/* 1287 */       throw new UniStringException(uniException.getErrorCode());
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void insert(int paramInt, Object paramObject) {
/* 1310 */     byte[] arrayOfByte = getByteValue(paramObject);
/* 1311 */     if (arrayOfByte == null)
/*      */       return; 
/* 1313 */     insert(paramInt, arrayOfByte);
/*      */   }
/*      */   
/*      */   private void insert(int paramInt, byte[] paramArrayOfbyte) {
/* 1317 */     checkDynChanged();
/*      */     
/* 1319 */     if (paramInt > this.count) {
/* 1320 */       paramInt = this.count;
/*      */     }
/* 1322 */     if (paramInt < 0) {
/* 1323 */       paramInt = 0;
/*      */     }
/* 1325 */     ensureCapacity(this.count + paramArrayOfbyte.length);
/* 1326 */     System.arraycopy(this.byteValue, paramInt, this.byteValue, paramInt + paramArrayOfbyte.length, this.count - paramInt);
/*      */     
/* 1328 */     System.arraycopy(paramArrayOfbyte, 0, this.byteValue, paramInt, paramArrayOfbyte.length);
/* 1329 */     this.count += paramArrayOfbyte.length;
/*      */     
/* 1331 */     this.valueChanged = true;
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
/*      */ 
/*      */   
/*      */   public synchronized void insert(int paramInt, char[] paramArrayOfchar) {
/* 1352 */     if (paramInt < 0) {
/* 1353 */       paramInt = 0;
/*      */     } else {
/* 1355 */       char[] arrayOfChar = decode(this.byteValue, 0, this.count);
/* 1356 */       if (paramInt >= arrayOfChar.length) {
/* 1357 */         paramInt = this.count;
/*      */       } else {
/* 1359 */         byte[] arrayOfByte1 = encode(arrayOfChar, 0, paramInt);
/* 1360 */         paramInt = arrayOfByte1.length;
/*      */       } 
/*      */     } 
/*      */     
/* 1364 */     byte[] arrayOfByte = encode(paramArrayOfchar);
/*      */     
/* 1366 */     insert(paramInt, arrayOfByte);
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
/*      */ 
/*      */   
/*      */   public void insert(int paramInt, boolean paramBoolean) {
/* 1387 */     insert(paramInt, String.valueOf(paramBoolean));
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
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void insert(int paramInt, char paramChar) {
/* 1409 */     char[] arrayOfChar = new char[1];
/* 1410 */     arrayOfChar[0] = paramChar;
/* 1411 */     insert(paramInt, arrayOfChar);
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
/*      */ 
/*      */   
/*      */   public synchronized void insert(int paramInt1, int paramInt2) {
/* 1432 */     insert(paramInt1, String.valueOf(paramInt2));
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
/*      */ 
/*      */   
/*      */   public synchronized void insert(int paramInt, long paramLong) {
/* 1453 */     insert(paramInt, String.valueOf(paramLong));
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
/*      */ 
/*      */   
/*      */   public synchronized void insert(int paramInt, float paramFloat) {
/* 1474 */     insert(paramInt, String.valueOf(paramFloat));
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
/*      */ 
/*      */   
/*      */   public synchronized void insert(int paramInt, double paramDouble) {
/* 1495 */     insert(paramInt, String.valueOf(paramDouble));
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
/*      */   public UniString left(int paramInt) {
/* 1509 */     checkChanged();
/*      */ 
/*      */     
/* 1512 */     if (paramInt < 0)
/* 1513 */       return new UniString(""); 
/* 1514 */     if (paramInt > this.charValue.length) {
/* 1515 */       return new UniString(this);
/*      */     }
/*      */ 
/*      */     
/* 1519 */     char[] arrayOfChar = new char[paramInt];
/* 1520 */     System.arraycopy(this.charValue, 0, arrayOfChar, 0, paramInt);
/*      */     
/* 1522 */     return new UniString(this.uniConnection, encode(arrayOfChar));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int length() {
/* 1533 */     if (this.count <= 0)
/* 1534 */       return 0; 
/* 1535 */     checkChanged();
/*      */     
/* 1537 */     return this.charValue.length;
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
/*      */   public synchronized UniString oconv(UniConnection paramUniConnection, Object paramObject) throws UniStringException {
/* 1556 */     this.uniStatus = 0;
/*      */     try {
/* 1558 */       this.uniConnection = paramUniConnection;
/* 1559 */       if (this.inPacket == null || this.outPacket == null) {
/* 1560 */         this.inPacket = new UniRPCPacket(this.uniConnection.connection);
/* 1561 */         this.outPacket = new UniRPCPacket(this.uniConnection.connection);
/*      */       } 
/*      */       
/* 1564 */       this.outPacket.write(0, 33);
/* 1565 */       this.outPacket.write(1, getBytes());
/* 1566 */       this.outPacket.write(2, encode(paramObject.toString()));
/*      */       
/* 1568 */       this.uniConnection.connection.call(this.outPacket, this.inPacket, 
/* 1569 */           (byte)this.uniConnection.getDefaultEncryptionType());
/*      */       
/* 1571 */       this.uniReturnCode = this.inPacket.readInteger(0);
/*      */       
/* 1573 */       if (this.uniReturnCode == 0) {
/* 1574 */         this.uniStatus = this.inPacket.readInteger(1);
/*      */         
/* 1576 */         UniString uniString = new UniString(paramUniConnection, this.inPacket.readBytes(2));
/* 1577 */         uniString.uniStatus = this.uniStatus;
/* 1578 */         return uniString;
/*      */       } 
/* 1580 */       return this;
/* 1581 */     } catch (UniRPCException uniRPCException) {
/* 1582 */       throw new UniStringException(uniRPCException.getErrorCode());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void quote() {
/* 1592 */     quote("'");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void quote(Object paramObject) {
/* 1603 */     String str = paramObject.toString();
/*      */     
/* 1605 */     insert(0, str);
/* 1606 */     append(str);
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
/*      */   public UniString right(int paramInt) {
/* 1620 */     checkChanged();
/*      */ 
/*      */     
/* 1623 */     if (paramInt < 0)
/* 1624 */       return new UniString(""); 
/* 1625 */     if (paramInt > this.charValue.length) {
/* 1626 */       return new UniString(this);
/*      */     }
/* 1628 */     char[] arrayOfChar = new char[paramInt];
/* 1629 */     System.arraycopy(this.charValue, this.charValue.length - paramInt, arrayOfChar, 0, paramInt);
/*      */     
/* 1631 */     return new UniString(this.uniConnection, encode(arrayOfChar));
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
/*      */ 
/*      */   
/*      */   public synchronized void setCharAt(int paramInt, char paramChar) throws UniStringException {
/* 1652 */     if (paramInt < 0 || paramInt >= this.charValue.length) {
/* 1653 */       throw new UniStringException(14022);
/*      */     }
/*      */     
/* 1656 */     checkChanged();
/*      */     
/* 1658 */     this.charValue[paramInt] = paramChar;
/* 1659 */     this.count = 0;
/* 1660 */     append(encode(this.charValue));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void setValue(String paramString) {
/* 1670 */     checkChanged();
/* 1671 */     this.count = 0;
/* 1672 */     append(encode(paramString));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setValue(Object paramObject) {
/* 1681 */     if (paramObject instanceof UniString) {
/* 1682 */       setValue((UniString)paramObject);
/* 1683 */     } else if (paramObject instanceof byte[]) {
/* 1684 */       setValue((byte[])paramObject);
/*      */     } else {
/* 1686 */       setValue(paramObject.toString());
/*      */     } 
/*      */   }
/*      */   private void setValue(UniString paramUniString) {
/* 1690 */     this.uniConnection = paramUniString.uniConnection;
/* 1691 */     if (this.uniConnection != null) {
/* 1692 */       setMarks(this.uniConnection.getByteMarks());
/* 1693 */       setEncoding(this.uniConnection.getEncoding());
/*      */     } 
/* 1695 */     this.byteValue = paramUniString.getBytes();
/* 1696 */     this.count = this.byteValue.length;
/*      */   }
/*      */   
/*      */   private void setValue(byte[] paramArrayOfbyte) {
/* 1700 */     checkChanged();
/* 1701 */     this.count = 0;
/* 1702 */     append(paramArrayOfbyte);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int status() {
/* 1712 */     return this.uniStatus;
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
/*      */   public UniString substring(int paramInt) throws UniStringException {
/* 1726 */     checkChanged();
/* 1727 */     return substring(paramInt, this.charValue.length);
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
/*      */   public UniString substring(int paramInt1, int paramInt2) throws UniStringException {
/* 1745 */     checkChanged();
/* 1746 */     if (paramInt1 > this.charValue.length || paramInt2 < 0 || paramInt1 > paramInt2)
/*      */     {
/* 1748 */       throw new UniStringException(14022); } 
/* 1749 */     if (paramInt1 < 0)
/* 1750 */       paramInt1 = 0; 
/* 1751 */     if (paramInt2 > this.charValue.length) {
/* 1752 */       paramInt2 = this.charValue.length;
/*      */     }
/* 1754 */     return new UniString(this.uniConnection, new String(this.charValue, paramInt1, paramInt2 - paramInt1));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public char[] toCharArray() {
/* 1765 */     checkChanged();
/* 1766 */     return this.charValue;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString toLowerCase() {
/* 1776 */     return new UniString(this.uniConnection, toString().toLowerCase());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniString toUpperCase() {
/* 1786 */     return new UniString(this.uniConnection, toString().toUpperCase());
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
/*      */   public String toString() {
/* 1800 */     checkChanged();
/* 1801 */     return new String(this.charValue);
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
/*      */   
/*      */   private synchronized void ensureCapacity(int paramInt) {
/* 1821 */     int i = this.byteValue.length;
/*      */     
/* 1823 */     if (paramInt > i) {
/* 1824 */       int j = (i + 1) * 2;
/* 1825 */       if (paramInt > j) {
/* 1826 */         j = paramInt;
/*      */       }
/*      */       
/* 1829 */       byte[] arrayOfByte = new byte[j];
/* 1830 */       System.arraycopy(this.byteValue, 0, arrayOfByte, 0, i);
/* 1831 */       this.byteValue = arrayOfByte;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean valueChanged = true;
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean dynArrayChanged = false;
/*      */ 
/*      */   
/* 1845 */   protected int uniStatus = 0;
/*      */   
/* 1847 */   protected int uniReturnCode = 0;
/*      */   
/* 1849 */   protected UniConnection uniConnection = null;
/*      */ 
/*      */ 
/*      */   
/* 1853 */   protected UniRPCPacket inPacket = null;
/*      */   
/* 1855 */   protected UniRPCPacket outPacket = null;
/*      */   
/* 1857 */   protected Vector dynArray = null;
/*      */   
/* 1859 */   private byte[] marks = UniTokens.b_marks;
/*      */ 
/*      */   
/* 1862 */   protected Charset charset = Charset.forName(System.getProperty("file.encoding"));
/*      */   
/* 1864 */   protected String encoding = System.getProperty("file.encoding");
/*      */   
/*      */   protected void setEncoding(String paramString) {
/* 1867 */     if (paramString.compareToIgnoreCase(this.encoding) != 0 && 
/* 1868 */       Charset.isSupported(paramString)) {
/* 1869 */       this.charset = Charset.forName(paramString);
/* 1870 */       this.encoding = paramString;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void setMarks(byte[] paramArrayOfbyte) {
/* 1876 */     this.marks = paramArrayOfbyte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void regenerateDynArray() {
/* 1885 */     collapseDynArray();
/* 1886 */     constructDynArray();
/*      */   }
/*      */ 
/*      */   
/*      */   protected char[] decode(byte[] paramArrayOfbyte) {
/* 1891 */     return decode(paramArrayOfbyte, 0, paramArrayOfbyte.length);
/*      */   }
/*      */   
/*      */   protected char[] decode(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
/* 1895 */     CharBuffer charBuffer = this.charset.decode(ByteBuffer.wrap(paramArrayOfbyte, paramInt1, paramInt2));
/* 1896 */     char[] arrayOfChar = new char[charBuffer.limit()];
/* 1897 */     charBuffer.get(arrayOfChar);
/* 1898 */     return arrayOfChar;
/*      */   }
/*      */   
/*      */   protected byte[] encode(String paramString) {
/* 1902 */     return encode(paramString.toCharArray());
/*      */   }
/*      */   
/*      */   protected byte[] encode(char[] paramArrayOfchar) {
/* 1906 */     return encode(paramArrayOfchar, 0, paramArrayOfchar.length);
/*      */   }
/*      */   
/*      */   protected byte[] encode(char[] paramArrayOfchar, int paramInt1, int paramInt2) {
/* 1910 */     ByteBuffer byteBuffer = this.charset.encode(CharBuffer.wrap(paramArrayOfchar, paramInt1, paramInt2));
/* 1911 */     byte[] arrayOfByte = new byte[byteBuffer.limit()];
/* 1912 */     byteBuffer.get(arrayOfByte);
/* 1913 */     return arrayOfByte;
/*      */   }
/*      */   
/*      */   byte[] getByteValue(Object paramObject) {
/* 1917 */     if (paramObject instanceof byte[])
/* 1918 */       return (byte[])paramObject; 
/* 1919 */     if (paramObject instanceof UniString) {
/* 1920 */       return ((UniString)paramObject).getBytes();
/*      */     }
/* 1922 */     String str = paramObject.toString();
/*      */     
/* 1924 */     if (str.equals("")) {
/* 1925 */       return new byte[0];
/*      */     }
/* 1927 */     return encode(str);
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniString.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */