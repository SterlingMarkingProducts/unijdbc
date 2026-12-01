/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintStream;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UniJDBCTrace
/*     */ {
/*     */   public static final int LEVEL_NOTRACE = 0;
/*     */   public static final int LEVEL_GENERAL = 1;
/*     */   public static final int LEVEL_VARIABLE = 2;
/*     */   public static final int LEVEL_SVRMSG = 3;
/*     */   public static final int LEVEL_SVRDATA = 4;
/*     */   public static final int LEVEL_METHOD = 5;
/*     */   public int mLevel;
/*     */   private String mTraceFileName;
/*     */   private PrintStream mPrinter;
/*     */   private boolean mDisplayTime = true;
/*  35 */   private final int HEX_SIZE = 22;
/*  36 */   private final int HEX_ASCII_SIZE = 16;
/*     */ 
/*     */ 
/*     */   
/*     */   public UniJDBCTrace() {
/*  41 */     this.mLevel = 0;
/*  42 */     this.mTraceFileName = null;
/*     */     
/*  44 */     this.mPrinter = System.out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int setLevel(int paramInt) {
/*  50 */     int i = this.mLevel;
/*     */     
/*  52 */     this.mLevel = paramInt;
/*     */     
/*  54 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLevel() {
/*  60 */     return this.mLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setTraceFile(String paramString) {
/*  69 */     PrintStream printStream = this.mPrinter;
/*     */     
/*     */     try {
/*  72 */       this.mPrinter = new PrintStream(new BufferedOutputStream(new FileOutputStream(paramString, true)), true);
/*  73 */     } catch (IOException iOException) {
/*  74 */       this.mPrinter = printStream;
/*  75 */       return false;
/*     */     } 
/*     */     
/*  78 */     if (printStream != System.out) {
/*  79 */       printStream.close();
/*     */     }
/*  81 */     this.mTraceFileName = paramString;
/*  82 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTraceFile() {
/*  88 */     return this.mTraceFileName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeTrace(String paramString) {
/*  94 */     this; if (this.mLevel > 0) {
/*  95 */       String str = null;
/*     */       
/*  97 */       if (this.mDisplayTime) {
/*  98 */         Date date = new Date();
/*  99 */         str = (new Timestamp(date.getTime())).toString();
/*     */       } 
/* 101 */       this.mPrinter.println(str + " " + paramString);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeTrace(byte[] paramArrayOfbyte, char paramChar) {
/* 111 */     writeTrace(paramArrayOfbyte, 0, paramChar, paramArrayOfbyte.length);
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeTrace(byte[] paramArrayOfbyte, char paramChar, int paramInt) {
/* 116 */     writeTrace(paramArrayOfbyte, 0, paramChar, paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeTrace(byte[] paramArrayOfbyte, int paramInt1, char paramChar, int paramInt2) {
/* 127 */     this; if (this.mLevel <= 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 132 */     byte b = 0;
/*     */ 
/*     */ 
/*     */     
/* 136 */     boolean bool = true;
/* 137 */     StringBuffer stringBuffer1 = null;
/* 138 */     StringBuffer stringBuffer2 = null;
/* 139 */     byte b1 = 22;
/*     */ 
/*     */     
/* 142 */     if (paramChar == 'b' || paramChar == 'B') {
/* 143 */       bool = false;
/* 144 */       b1 = 16;
/* 145 */       stringBuffer1 = new StringBuffer(b1);
/*     */     } 
/*     */     
/* 148 */     stringBuffer2 = new StringBuffer(b1 * 4);
/*     */     
/*     */     try {
/* 151 */       if (bool) {
/* 152 */         this.mPrinter.println("=================================-========================================");
/*     */         
/* 154 */         this.mPrinter.println("Index:   Hex:");
/*     */       } else {
/* 156 */         this.mPrinter.println("========================================================      ================");
/*     */ 
/*     */ 
/*     */         
/* 160 */         this.mPrinter.println("Index:   Hex:                                                 Ascii:\n");
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 165 */       if (paramArrayOfbyte == null) {
/* 166 */         this.mPrinter.println("   ***** NULL data *****  ");
/*     */         
/*     */         return;
/*     */       } 
/* 170 */       for (byte b2 = 0; b2 < paramInt2; b2++, b++) {
/*     */         
/* 172 */         Byte byte_ = new Byte(paramArrayOfbyte[b2 + paramInt1]);
/* 173 */         int i = byte_.intValue();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 179 */         if (!b) {
/* 180 */           stringBuffer2.append("0x");
/* 181 */           if (b2 < 16) {
/* 182 */             stringBuffer2.append("000");
/* 183 */           } else if (b2 < 'Ā') {
/* 184 */             stringBuffer2.append("00");
/* 185 */           } else if (b2 < 'က') {
/* 186 */             stringBuffer2.append("0");
/* 187 */           }  stringBuffer2.append(Integer.toHexString(b2));
/* 188 */           stringBuffer2.append(":  ");
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 194 */         i &= 0xFF;
/* 195 */         if (i < 16)
/* 196 */           stringBuffer2.append("0"); 
/* 197 */         stringBuffer2.append(Integer.toHexString(i));
/* 198 */         stringBuffer2.append(" ");
/*     */         
/* 200 */         if (!bool) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 206 */           i &= 0xFF;
/* 207 */           if (i >= 32 && i <= 126) {
/* 208 */             Character character = new Character((char)i);
/* 209 */             stringBuffer1.append(character.toString());
/*     */           } else {
/* 211 */             stringBuffer1.append(".");
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 217 */         if (b == b1 - 1) {
/*     */           
/* 219 */           this.mPrinter.print(stringBuffer2.toString());
/* 220 */           stringBuffer2 = new StringBuffer(b1 * 4);
/* 221 */           if (!bool) {
/*     */             
/* 223 */             this.mPrinter.print("     ");
/* 224 */             this.mPrinter.print(stringBuffer1.toString());
/* 225 */             stringBuffer1 = new StringBuffer(b1);
/*     */           } 
/* 227 */           this.mPrinter.println("");
/* 228 */           b = -1;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 233 */       if (b > -1) {
/*     */         
/* 235 */         this.mPrinter.print(stringBuffer2.toString());
/* 236 */         if (!bool) {
/*     */           
/* 238 */           for (; b < b1; b++) {
/* 239 */             this.mPrinter.print("   ");
/*     */           }
/* 241 */           this.mPrinter.print("     ");
/* 242 */           this.mPrinter.print(stringBuffer1.toString());
/*     */         } 
/*     */       } 
/*     */       
/* 246 */       this.mPrinter.println("");
/* 247 */       if (bool) {
/* 248 */         this.mPrinter.println("==========================================================================");
/*     */       } else {
/*     */         
/* 251 */         this.mPrinter.println("==============================================================================");
/*     */       } 
/* 253 */       this.mPrinter.println("");
/* 254 */     } catch (Exception exception) {
/* 255 */       System.out.println("Exception in writeTrace...:" + exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCTrace.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */