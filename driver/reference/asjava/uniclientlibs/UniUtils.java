/*     */ package asjava.uniclientlibs;
/*     */ 
/*     */ import asjava.uniobjects.UniSession;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniUtils
/*     */ {
/*     */   public static UniLogger getLogger(Class paramClass) {
/*  37 */     return new UniLogger(paramClass);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String hidePass(String paramString) {
/*  43 */     return null;
/*     */   }
/*     */   
/*     */   public static String getContextInfo(UniSession paramUniSession) {
/*  47 */     String str = null;
/*  48 */     if (paramUniSession == null) {
/*  49 */       str = "";
/*     */     } else {
/*  51 */       str = "(context: host=" + paramUniSession.hostName + "; account=" + paramUniSession.accountPath + "; user=" + paramUniSession.userName + ")";
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  56 */     return str;
/*     */   }
/*     */   
/*     */   public static String getContextInfo(UniContext paramUniContext) {
/*  60 */     String str = null;
/*  61 */     if (paramUniContext == null) {
/*  62 */       str = "";
/*     */     }
/*     */     else {
/*     */       
/*  66 */       str = "(context: host=" + paramUniContext.getHostName() + "; account=" + paramUniContext.getAccount() + "; user=" + paramUniContext.getUserId() + ")";
/*     */     } 
/*     */     
/*  69 */     return str;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void convert(String paramString1, String paramString2, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3, byte[] paramArrayOfbyte4, byte[] paramArrayOfbyte5, UniDynArray paramUniDynArray) throws UnsupportedEncodingException {
/*  77 */     byte[] arrayOfByte1 = paramString1.getBytes(paramString2);
/*  78 */     byte b1 = paramUniDynArray.getMarkByte(1);
/*  79 */     byte b2 = paramUniDynArray.getMarkByte(2);
/*  80 */     byte b3 = paramUniDynArray.getMarkByte(3);
/*  81 */     byte b4 = paramUniDynArray.getMarkByte(0);
/*  82 */     byte b5 = paramUniDynArray.getMarkByte(4);
/*     */     
/*  84 */     ByteBuffer byteBuffer = ByteBuffer.allocate(arrayOfByte1.length);
/*  85 */     byte b = 0;
/*     */     
/*  87 */     for (int i = 0; i < arrayOfByte1.length; b++) {
/*     */       
/*  89 */       if (memcmp(arrayOfByte1, i, paramArrayOfbyte1)) {
/*     */         
/*  91 */         byteBuffer.put(b1);
/*  92 */         i += paramArrayOfbyte1.length;
/*     */       }
/*  94 */       else if (memcmp(arrayOfByte1, i, paramArrayOfbyte2)) {
/*     */         
/*  96 */         byteBuffer.put(b2);
/*  97 */         i += paramArrayOfbyte2.length;
/*     */       }
/*  99 */       else if (memcmp(arrayOfByte1, i, paramArrayOfbyte3)) {
/*     */         
/* 101 */         byteBuffer.put(b3);
/* 102 */         i += paramArrayOfbyte3.length;
/*     */       }
/* 104 */       else if (memcmp(arrayOfByte1, i, paramArrayOfbyte4)) {
/*     */         
/* 106 */         byteBuffer.put(b4);
/* 107 */         i += paramArrayOfbyte4.length;
/*     */       }
/* 109 */       else if (memcmp(arrayOfByte1, i, paramArrayOfbyte5)) {
/*     */ 
/*     */         
/* 112 */         byteBuffer.put(b5);
/* 113 */         i += paramArrayOfbyte5.length;
/*     */       }
/*     */       else {
/*     */         
/* 117 */         byteBuffer.put(arrayOfByte1[i]);
/* 118 */         i++;
/*     */       } 
/*     */     } 
/*     */     
/* 122 */     byte[] arrayOfByte2 = new byte[b];
/* 123 */     System.arraycopy(byteBuffer.array(), 0, arrayOfByte2, 0, arrayOfByte2.length);
/*     */     
/* 125 */     paramUniDynArray.setValue(arrayOfByte2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String convert(UniDynArray paramUniDynArray, String paramString, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3, byte[] paramArrayOfbyte4, byte[] paramArrayOfbyte5) throws UnsupportedEncodingException {
/* 132 */     byte[] arrayOfByte1 = paramUniDynArray.getBytes();
/* 133 */     byte b1 = paramUniDynArray.getMarkByte(1);
/* 134 */     byte b2 = paramUniDynArray.getMarkByte(2);
/* 135 */     byte b3 = paramUniDynArray.getMarkByte(3);
/* 136 */     byte b4 = paramUniDynArray.getMarkByte(0);
/* 137 */     byte b5 = paramUniDynArray.getMarkByte(4);
/*     */     
/* 139 */     ByteBuffer byteBuffer = ByteBuffer.allocate(arrayOfByte1.length * 2);
/* 140 */     int i = 0;
/*     */     
/* 142 */     for (byte b = 0; b < arrayOfByte1.length; b++) {
/*     */       
/* 144 */       if (arrayOfByte1[b] == b1) {
/*     */         
/* 146 */         byteBuffer.put(paramArrayOfbyte1);
/* 147 */         i += paramArrayOfbyte1.length;
/*     */       }
/* 149 */       else if (arrayOfByte1[b] == b2) {
/*     */         
/* 151 */         byteBuffer.put(paramArrayOfbyte2);
/* 152 */         i += paramArrayOfbyte2.length;
/*     */       }
/* 154 */       else if (arrayOfByte1[b] == b3) {
/*     */         
/* 156 */         byteBuffer.put(paramArrayOfbyte3);
/* 157 */         i += paramArrayOfbyte3.length;
/*     */       }
/* 159 */       else if (arrayOfByte1[b] == b4) {
/*     */         
/* 161 */         byteBuffer.put(paramArrayOfbyte4);
/* 162 */         i += paramArrayOfbyte4.length;
/*     */       }
/* 164 */       else if (arrayOfByte1[b] == b5) {
/*     */ 
/*     */         
/* 167 */         byteBuffer.put(paramArrayOfbyte5);
/* 168 */         i += paramArrayOfbyte5.length;
/*     */       }
/*     */       else {
/*     */         
/* 172 */         byteBuffer.put(arrayOfByte1[b]);
/* 173 */         i++;
/*     */       } 
/*     */     } 
/*     */     
/* 177 */     byte[] arrayOfByte2 = new byte[i];
/* 178 */     System.arraycopy(byteBuffer.array(), 0, arrayOfByte2, 0, arrayOfByte2.length);
/* 179 */     return new String(arrayOfByte2, paramString);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean memcmp(byte[] paramArrayOfbyte1, int paramInt, byte[] paramArrayOfbyte2) {
/* 186 */     int i = paramArrayOfbyte2.length;
/* 187 */     boolean bool = true;
/*     */     
/* 189 */     if (paramArrayOfbyte1.length - paramInt - 1 < paramArrayOfbyte2.length)
/*     */     {
/* 191 */       return false;
/*     */     }
/*     */     
/* 194 */     for (byte b = 0; b < i; b++) {
/* 195 */       if (paramArrayOfbyte1[paramInt + b] != paramArrayOfbyte2[b]) {
/*     */         
/* 197 */         bool = false;
/*     */         break;
/*     */       } 
/*     */     } 
/* 201 */     return bool;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */