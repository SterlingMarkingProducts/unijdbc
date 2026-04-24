/*     */ package com.rs.u2.jdbc;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class stringUtil
/*     */ {
/*  48 */   private static char[] lowercases = new char[] { Character.MIN_VALUE, '\001', '\002', '\003', '\004', '\005', '\006', '\007', '\b', '\t', '\n', '\013', '\f', '\r', '\016', '\017', '\020', '\021', '\022', '\023', '\024', '\025', '\026', '\027', '\030', '\031', '\032', '\033', '\034', '\035', '\036', '\037', ' ', '!', '"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', '<', '=', '>', '?', '@', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '[', '\\', ']', '^', '_', '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~', '' };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int stringToInt(String paramString) {
/*     */     boolean bool;
/*     */     
/*  79 */     try { Integer integer = new Integer(paramString.trim());
/*  80 */       bool = integer.intValue(); }
/*  81 */     catch (NumberFormatException numberFormatException) { bool = false; }
/*     */     
/*  83 */     return bool;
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
/*     */   public static boolean isANum(String paramString) {
/*     */     
/*  97 */     try { Integer integer = new Integer(paramString.trim()); }
/*  98 */     catch (NumberFormatException numberFormatException) { return false; }
/*  99 */      return true;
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
/*     */   public static String fixLength(String paramString, int paramInt, char paramChar) {
/*     */     String str;
/* 112 */     if (paramInt < 0) {
/* 113 */       return null;
/*     */     }
/*     */     
/* 116 */     if (paramString == null || paramString.isEmpty()) {
/*     */       
/* 118 */       char[] arrayOfChar = new char[1];
/* 119 */       arrayOfChar[0] = paramChar;
/* 120 */       paramString = new String(arrayOfChar);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 127 */     if (paramString.length() > paramInt) {
/*     */       
/* 129 */       str = paramString.substring(0, paramInt);
/*     */     }
/*     */     else {
/*     */       
/* 133 */       str = new String(paramString);
/* 134 */       for (int i = str.length(); i < paramInt; i++)
/*     */       {
/*     */         
/* 137 */         str = str + paramChar;
/*     */       }
/*     */     } 
/*     */     
/* 141 */     return str;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String trimTrailings(String paramString) {
/* 147 */     if (paramString != null) {
/*     */       
/* 149 */       int i = paramString.length();
/* 150 */       int j = i - 1;
/* 151 */       for (; j >= 0 && paramString.charAt(j) == ' '; j--);
/*     */ 
/*     */       
/* 154 */       if (j != i - 1) {
/* 155 */         paramString = paramString.substring(0, ++j);
/*     */       }
/*     */     } 
/* 158 */     return paramString;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String replace(String paramString1, String paramString2, String paramString3) {
/* 165 */     int i = 0;
/* 166 */     int j = 0;
/* 167 */     StringBuffer stringBuffer = new StringBuffer();
/*     */     
/* 169 */     while ((j = paramString1.indexOf(paramString2, i)) >= 0) {
/*     */       
/* 171 */       stringBuffer.append(paramString1.substring(i, j));
/* 172 */       stringBuffer.append(paramString3);
/* 173 */       i = j + paramString2.length();
/*     */     } 
/* 175 */     stringBuffer.append(paramString1.substring(i));
/* 176 */     return stringBuffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean startsWithIgnoreCase(String paramString1, String paramString2) {
/* 181 */     if (paramString2 == null) {
/* 182 */       return true;
/*     */     }
/* 184 */     if (paramString1 == null || paramString1.length() < paramString2.length()) {
/* 185 */       return false;
/*     */     }
/* 187 */     for (byte b = 0; b < paramString2.length(); b++) {
/*     */       
/* 189 */       char c1 = paramString1.charAt(b);
/* 190 */       char c2 = paramString2.charAt(b);
/* 191 */       if (c1 != c2) {
/*     */         
/* 193 */         if (c1 <= '')
/* 194 */           c1 = lowercases[c1]; 
/* 195 */         if (c2 <= '')
/* 196 */           c2 = lowercases[c2]; 
/* 197 */         if (c1 != c2)
/* 198 */           return false; 
/*     */       } 
/*     */     } 
/* 201 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\stringUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */