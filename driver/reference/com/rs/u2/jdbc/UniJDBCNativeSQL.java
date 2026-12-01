/*      */ package com.rs.u2.jdbc;
/*      */ 
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.SQLException;
/*      */ import java.util.Hashtable;
/*      */ import java.util.StringTokenizer;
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
/*      */ public class UniJDBCNativeSQL
/*      */ {
/*   59 */   private final char LBRACE = '{';
/*   60 */   private final char RBRACE = '{';
/*   61 */   private final String SLBRACE = "{";
/*   62 */   private final String SRBRACE = "}";
/*      */   
/*   64 */   private final String SLPAREN = "(";
/*   65 */   private final String SRPAREN = ")";
/*   66 */   private final String SBPAREN = "()";
/*      */   
/*   68 */   private final char DQUOTE = '"';
/*   69 */   private final String SDQUOTE = "\"";
/*   70 */   private final String SQUOTE = "'";
/*      */   
/*   72 */   private final char LBRACK = '[';
/*   73 */   private final char RBRACK = ']';
/*   74 */   private final String SLBRACK = "[";
/*   75 */   private final String SRBRACK = "]";
/*      */   
/*   77 */   private final char COMMA = ',';
/*   78 */   private final String SCOMMA = ",";
/*      */   
/*   80 */   private final char SPACE = ' ';
/*   81 */   private final String SSPACE = " ";
/*      */   
/*   83 */   private final char TAB = '\t';
/*   84 */   private final String STAB = "\t";
/*      */ 
/*      */   
/*   87 */   private String oldString = null;
/*   88 */   private String newString = null;
/*   89 */   private UniJDBCConnection conn = null;
/*   90 */   private UniJDBCTrace trace = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private UniJDBCMsgFactory mMsgFactory;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  103 */   private static Hashtable funcTable = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*  110 */     if (funcTable == null) {
/*      */       
/*  112 */       funcTable = new Hashtable<>();
/*  113 */       funcTable.put("abs", "abs");
/*  114 */       funcTable.put("acos", "acos");
/*  115 */       funcTable.put("asin", "asin");
/*  116 */       funcTable.put("atan", "atan");
/*  117 */       funcTable.put("atan2", "atan2");
/*  118 */       funcTable.put("ceiling", "round");
/*  119 */       funcTable.put("exp", "exp");
/*  120 */       funcTable.put("floor", "trunc");
/*  121 */       funcTable.put("log", "logn");
/*  122 */       funcTable.put("log10", "log10");
/*  123 */       funcTable.put("mod", "mod");
/*  124 */       funcTable.put("power", "pow");
/*  125 */       funcTable.put("round", "round");
/*  126 */       funcTable.put("sin", "sin");
/*  127 */       funcTable.put("sign", "sign");
/*  128 */       funcTable.put("sqrt", "sqrt");
/*  129 */       funcTable.put("tan", "tan");
/*  130 */       funcTable.put("truncate", "trunc");
/*  131 */       funcTable.put("length", "length");
/*  132 */       funcTable.put("dayofmonth", "day");
/*  133 */       funcTable.put("month", "month");
/*  134 */       funcTable.put("year", "year");
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  139 */       funcTable.put("CURDATE", "today");
/*  140 */       funcTable.put("CURTIME", "current");
/*  141 */       funcTable.put("NOW", "current");
/*  142 */       funcTable.put("USER", "user");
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
/*      */   public UniJDBCNativeSQL(String paramString, UniJDBCConnection paramUniJDBCConnection) throws SQLException {
/*  155 */     if (paramString == null) {
/*      */       
/*  157 */       this.oldString = null;
/*  158 */       this.newString = null;
/*      */ 
/*      */       
/*  161 */       throw this.mMsgFactory.createException(951034);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  167 */     this.oldString = paramString;
/*  168 */     this.conn = paramUniJDBCConnection;
/*      */     
/*  170 */     this.trace = this.conn.getTrace();
/*      */     
/*  172 */     this.mMsgFactory = this.conn.getMsgFactory();
/*      */     
/*  174 */     this.newString = parseSQLString(paramString);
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
/*      */   public String getNewString() {
/*  192 */     if (this.trace.mLevel >= 5) {
/*  193 */       this.trace.writeTrace("UniJDBCNativeSQL: getNewString() called:" + this.newString);
/*      */     }
/*  195 */     return this.newString;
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
/*      */   String parseSQLString(String paramString) throws SQLException {
/*  210 */     String str3 = "";
/*      */     
/*  212 */     boolean bool = this.conn.isANSIJoin();
/*      */ 
/*      */     
/*  215 */     String str4 = "";
/*      */ 
/*      */     
/*  218 */     byte b = 0;
/*      */     
/*  220 */     boolean bool1 = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  226 */     if (this.trace.mLevel >= 5) {
/*  227 */       this.trace.writeTrace("UniJDBCNativeSQL:parseSQLString(): entered");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  232 */     if (paramString.indexOf('{') == -1 || paramString.indexOf('{') == -1) {
/*  233 */       return paramString;
/*      */     }
/*      */ 
/*      */     
/*  237 */     String str5 = "{} \t";
/*  238 */     StringTokenizer stringTokenizer = new StringTokenizer(paramString, str5, true);
/*  239 */     String str2 = "";
/*  240 */     String str1 = "";
/*      */ 
/*      */     
/*  243 */     while (stringTokenizer.hasMoreTokens()) {
/*      */       String str6;
/*      */ 
/*      */       
/*  247 */       if (str1.trim().length() > 0)
/*  248 */         str2 = str1.toLowerCase(); 
/*  249 */       str1 = stringTokenizer.nextToken();
/*  250 */       String str7 = "";
/*      */       
/*  252 */       if (!str1.equals("{")) {
/*      */ 
/*      */         
/*  255 */         if (!bool && str1.equalsIgnoreCase("WHERE")) {
/*      */ 
/*      */ 
/*      */           
/*  259 */           if (str3.length() > 0) {
/*  260 */             str4 = str4 + "and"; continue;
/*      */           } 
/*  262 */           str4 = str4 + str1;
/*      */           continue;
/*      */         } 
/*  265 */         str4 = str4 + str1;
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  270 */       if (str2.indexOf("list") >= 0 || str2
/*  271 */         .indexOf("set") >= 0 || str2
/*  272 */         .indexOf("multiset") >= 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  279 */         if (this.trace.mLevel >= 2) {
/*  280 */           this.trace.writeTrace("UniJDBCNativeSQL():'{' was a 9.x bracket");
/*      */         }
/*  282 */         str4 = str4 + str1;
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/*  288 */       while (stringTokenizer.hasMoreTokens() && !str1.equals("}")) {
/*      */         
/*  290 */         str2 = str1;
/*  291 */         str1 = stringTokenizer.nextToken();
/*  292 */         if (!str1.equals("}")) {
/*  293 */           str7 = str7 + str1;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*  298 */       StringTokenizer stringTokenizer1 = new StringTokenizer(str7);
/*  299 */       if (stringTokenizer1.hasMoreTokens()) {
/*  300 */         str6 = stringTokenizer1.nextToken();
/*      */       } else {
/*  302 */         str6 = "";
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  309 */       if (this.trace.mLevel >= 2) {
/*  310 */         this.trace.writeTrace("UniJDBCNativeSQL(): keyword = '" + str6 + "'");
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  318 */       if (str6.equals("call")) {
/*  319 */         b = 1;
/*      */       
/*      */       }
/*      */       else {
/*      */ 
/*      */         
/*  325 */         StringTokenizer stringTokenizer2 = new StringTokenizer(str7);
/*  326 */         if (stringTokenizer2.countTokens() < 4) {
/*  327 */           b = 0;
/*      */         } else {
/*      */           
/*  330 */           stringTokenizer2.nextToken();
/*  331 */           if (!stringTokenizer2.nextToken().equals("=")) {
/*  332 */             b = 0;
/*  333 */           } else if (!stringTokenizer2.nextToken().equalsIgnoreCase("call")) {
/*  334 */             b = 0;
/*      */           } else {
/*  336 */             b = 2;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  346 */       if (b > 0) {
/*      */         String str9;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  354 */         if (!stringTokenizer1.hasMoreTokens())
/*      */         {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  361 */           throw this.mMsgFactory.createException(951075, new Object[] { "{" + str7 + "}" });
/*      */         }
/*  363 */         if (b == 1) {
/*      */           
/*  365 */           String str = stringTokenizer1.nextToken("}").trim();
/*  366 */           if (str.indexOf("(") == -1) {
/*      */             
/*  368 */             str4 = str4 + "call " + str + "()";
/*      */             continue;
/*      */           } 
/*  371 */           str4 = str4 + "call " + str;
/*      */ 
/*      */ 
/*      */           
/*      */           continue;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  380 */         stringTokenizer1.nextToken();
/*  381 */         stringTokenizer1.nextToken();
/*  382 */         String str8 = stringTokenizer1.nextToken("}").trim();
/*      */ 
/*      */         
/*  385 */         if (this.conn.isUSVER()) {
/*  386 */           str9 = "execute function ";
/*      */         } else {
/*      */           
/*  389 */           str9 = "call ";
/*  390 */         }  str4 = str4 + str9 + str8;
/*  391 */         if (str8.indexOf("(") == -1) {
/*  392 */           str4 = str4 + "()";
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  407 */       if (str6.equals("d") && stringTokenizer1.hasMoreTokens()) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  412 */         String str10 = stringTokenizer1.nextToken("}").trim();
/*  413 */         String str11 = null;
/*      */         
/*  415 */         String str8 = str10.substring(0, 1);
/*  416 */         String str9 = str10.substring(str10.length() - 1, str10.length());
/*  417 */         String str12 = str10.substring(1, str10.length() - 1);
/*      */ 
/*      */ 
/*      */         
/*  421 */         if (!str8.equals("'") || !str9.equals("'"))
/*      */         {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  429 */           throw this.mMsgFactory.createException(951075, new Object[] { "\"" + paramString + "\"" });
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  435 */         str11 = str12;
/*  436 */         if (this.trace.mLevel >= 2) {
/*  437 */           this.trace.writeTrace("nativedateStr:" + str12);
/*      */         }
/*      */ 
/*      */         
/*  441 */         str4 = str4 + "'" + str11 + "'";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  455 */       if (str6.equals("t") && stringTokenizer1.hasMoreTokens()) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  460 */         String str10 = stringTokenizer1.nextToken("}").trim();
/*  461 */         String str11 = null;
/*  462 */         boolean bool2 = true;
/*      */         
/*  464 */         String str8 = str10.substring(0, 1);
/*  465 */         String str9 = str10.substring(str10.length() - 1, str10.length());
/*  466 */         String str12 = str10.substring(1, str10.length() - 1);
/*      */ 
/*      */ 
/*      */         
/*  470 */         if (!str8.equals("'") || !str9.equals("'"))
/*      */         {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  478 */           throw this.mMsgFactory.createException(951075, new Object[] { "\"" + paramString + "\"" });
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  486 */         str11 = str12;
/*  487 */         if (this.trace.mLevel >= 2) {
/*  488 */           this.trace.writeTrace("dateUtil.convertNativeSQLDateTime('" + str12 + "')");
/*      */         }
/*      */ 
/*      */         
/*  492 */         str4 = str4 + "'" + str11 + "'";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  506 */       if (str6.equals("ts") && stringTokenizer1.hasMoreTokens()) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  511 */         String str10 = stringTokenizer1.nextToken("}").trim();
/*  512 */         String str11 = null;
/*  513 */         boolean bool2 = false;
/*      */         
/*  515 */         String str8 = str10.substring(0, 1);
/*  516 */         String str9 = str10.substring(str10.length() - 1, str10.length());
/*  517 */         String str12 = str10.substring(1, str10.length() - 1);
/*      */ 
/*      */ 
/*      */         
/*  521 */         if (!str8.equals("'") || !str9.equals("'"))
/*      */         {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  529 */           throw this.mMsgFactory.createException(951075, new Object[] { "\"" + paramString + "\"" });
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  538 */         str11 = str12;
/*  539 */         if (this.trace.mLevel >= 2) {
/*  540 */           this.trace.writeTrace("convertNativeSQLDateTime('" + str12 + "')");
/*      */         }
/*      */ 
/*      */         
/*  544 */         str4 = str4 + "'" + str11 + "'";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  557 */       if (str6.equals("fn") && stringTokenizer1.hasMoreTokens()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  563 */         String str9, str10, str8 = stringTokenizer1.nextToken("}");
/*  564 */         StringTokenizer stringTokenizer2 = new StringTokenizer(str8, "()");
/*  565 */         if (stringTokenizer2.hasMoreTokens()) {
/*      */ 
/*      */ 
/*      */           
/*  569 */           str9 = stringTokenizer2.nextToken().trim();
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */           
/*  576 */           throw this.mMsgFactory.createException(951075, new Object[] { "\"" + stringTokenizer1 + "\"" });
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  582 */         if (stringTokenizer2.hasMoreTokens()) {
/*  583 */           str10 = stringTokenizer2.nextToken("()");
/*      */         } else {
/*  585 */           str10 = "";
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  595 */         if (str9.equalsIgnoreCase("degrees")) {
/*  596 */           str4 = str4 + "(" + str10 + " * 180 / " + Math.PI + ")"; continue;
/*      */         } 
/*  598 */         if (str9.equalsIgnoreCase("pi")) {
/*  599 */           str4 = str4 + Math.PI; continue;
/*  600 */         }  if (str9.equalsIgnoreCase("radians")) {
/*  601 */           str4 = str4 + "(" + str10 + " * " + Math.PI + " / 180" + ")" + " ";
/*      */           continue;
/*      */         } 
/*  604 */         if (str9.equalsIgnoreCase("concat")) {
/*      */           
/*  606 */           StringTokenizer stringTokenizer3 = new StringTokenizer(str10, ",");
/*  607 */           String str = "";
/*  608 */           while (stringTokenizer3.hasMoreTokens()) {
/*      */             
/*  610 */             str = str + stringTokenizer3.nextToken();
/*  611 */             if (stringTokenizer3.hasMoreTokens())
/*  612 */               str = str + " || "; 
/*      */           } 
/*  614 */           str4 = str4 + str; continue;
/*      */         } 
/*  616 */         if (str9.equalsIgnoreCase("insert")) {
/*      */           
/*  618 */           StringTokenizer stringTokenizer3 = new StringTokenizer(str10, ",");
/*  619 */           if (stringTokenizer3.countTokens() == 4) {
/*      */             
/*  621 */             String str11 = stringTokenizer3.nextToken().trim();
/*  622 */             String str12 = stringTokenizer3.nextToken().trim();
/*  623 */             int i = stringUtil.stringToInt(str12);
/*  624 */             String str13 = stringTokenizer3.nextToken().trim();
/*  625 */             int j = stringUtil.stringToInt(str13);
/*  626 */             String str14 = stringTokenizer3.nextToken().trim();
/*      */             
/*  628 */             str4 = str4 + "SUBSTRING " + "(" + str11 + " FROM 1 FOR " + i + " - 1 " + ")" + " || " + str14 + " ||  SUBSTRING " + "(" + str11 + " FROM " + i + "+" + j + " FOR CHAR_LENGTH " + "(" + str11 + ")" + ")";
/*      */           } 
/*      */ 
/*      */           
/*      */           continue;
/*      */         } 
/*      */ 
/*      */         
/*  636 */         if (str9.equalsIgnoreCase("left")) {
/*      */           
/*  638 */           StringTokenizer stringTokenizer3 = new StringTokenizer(str10, ",");
/*  639 */           if (stringTokenizer3.countTokens() == 2) {
/*      */             
/*  641 */             String str11 = stringTokenizer3.nextToken().trim();
/*  642 */             String str12 = stringTokenizer3.nextToken().trim();
/*  643 */             int i = stringUtil.stringToInt(str12);
/*      */             
/*  645 */             str4 = str4 + " SUBSTRING " + "(" + str11 + " FROM 1 FOR " + i + ")";
/*      */           } 
/*      */           continue;
/*      */         } 
/*  649 */         if (str9.equalsIgnoreCase("right")) {
/*      */           
/*  651 */           StringTokenizer stringTokenizer3 = new StringTokenizer(str10, ",");
/*  652 */           if (stringTokenizer3.countTokens() == 2) {
/*      */             
/*  654 */             String str11 = stringTokenizer3.nextToken().trim();
/*  655 */             String str12 = stringTokenizer3.nextToken().trim();
/*  656 */             int i = stringUtil.stringToInt(str12);
/*      */             
/*  658 */             str4 = str4 + " SUBSTRING " + "(" + str11 + " FROM " + "(" + "CHAR_LENGTH " + "(" + str11 + ")" + " + 1  - " + i + ")" + " FOR " + i + ")";
/*      */           } 
/*      */ 
/*      */           
/*      */           continue;
/*      */         } 
/*      */         
/*  665 */         if (str9.equalsIgnoreCase("ltrim")) {
/*  666 */           str4 = str4 + "trim " + "(" + "LEADING FROM " + str10 + ")"; continue;
/*      */         } 
/*  668 */         if (str9.equalsIgnoreCase("rtrim")) {
/*  669 */           str4 = str4 + "trim " + "(" + "TRAILING FROM " + str10 + ")"; continue;
/*      */         } 
/*  671 */         if (str9.equalsIgnoreCase("lcase")) {
/*  672 */           str4 = str4 + "LOWER " + "(" + str10 + ")"; continue;
/*  673 */         }  if (str9.equalsIgnoreCase("ucase")) {
/*  674 */           str4 = str4 + "UPPER " + "(" + str10 + ")"; continue;
/*  675 */         }  if (str9.equalsIgnoreCase("length")) {
/*  676 */           str4 = str4 + "CHAR_LENGTH " + "(" + "TRIM" + "(" + "TRAILING FROM " + str10 + ")" + ")";
/*      */           continue;
/*      */         } 
/*  679 */         if (str9.equalsIgnoreCase("substring")) {
/*      */           
/*  681 */           StringTokenizer stringTokenizer3 = new StringTokenizer(str10, ",");
/*  682 */           if (stringTokenizer3.countTokens() == 3) {
/*      */             
/*  684 */             String str11 = stringTokenizer3.nextToken().trim();
/*  685 */             String str12 = stringTokenizer3.nextToken().trim();
/*  686 */             int i = stringUtil.stringToInt(str12);
/*  687 */             String str13 = stringTokenizer3.nextToken().trim();
/*  688 */             int j = stringUtil.stringToInt(str13);
/*      */             
/*  690 */             str4 = str4 + "SUBSTRING " + "(" + str11 + " FROM " + i + " FOR " + j + ")";
/*      */           } 
/*      */           
/*      */           continue;
/*      */         } 
/*      */         
/*  696 */         if (str9.equalsIgnoreCase("database")) {
/*      */           
/*  698 */           String str11 = "call *HS.SCHEMA(?)";
/*  699 */           CallableStatement callableStatement = this.conn.prepareCall(str11);
/*      */           
/*  701 */           callableStatement.registerOutParameter(1, -1);
/*      */           
/*  703 */           ResultSet resultSet = callableStatement.executeQuery();
/*  704 */           String str12 = callableStatement.getString(1);
/*      */           
/*  706 */           resultSet.close();
/*  707 */           callableStatement.close();
/*      */           
/*  709 */           if (str12 != null)
/*  710 */             str4 = str4 + "'" + str12 + "'";  continue;
/*      */         } 
/*  712 */         if (str9.equalsIgnoreCase("user")) {
/*  713 */           str4 = str4 + " USER "; continue;
/*      */         } 
/*  715 */         if (str9.equalsIgnoreCase("convert")) {
/*      */           String str13;
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  721 */           StringTokenizer stringTokenizer3 = new StringTokenizer(str10, ",");
/*  722 */           if (stringTokenizer3.countTokens() != 2)
/*  723 */             throw this.mMsgFactory.createException(951070); 
/*  724 */           String str11 = stringTokenizer3.nextToken().trim();
/*  725 */           String str12 = stringTokenizer3.nextToken().trim();
/*      */ 
/*      */           
/*  728 */           if (str12.equalsIgnoreCase("time")) {
/*  729 */             str13 = "TIME";
/*  730 */           } else if (str12.equalsIgnoreCase("date")) {
/*  731 */             str13 = "DATE";
/*  732 */           } else if (str12.equalsIgnoreCase("char")) {
/*  733 */             str13 = "CHAR";
/*  734 */           } else if (str12.equalsIgnoreCase("varchar")) {
/*  735 */             str13 = "VARCHAR";
/*  736 */           } else if (str12.equalsIgnoreCase("integer")) {
/*  737 */             str13 = "INTEGER";
/*  738 */           } else if (str12.equalsIgnoreCase("smallint")) {
/*  739 */             str13 = "INTEGER";
/*  740 */           } else if (str12.equalsIgnoreCase("float")) {
/*  741 */             str13 = "FLOAT";
/*  742 */           } else if (str12.equalsIgnoreCase("real")) {
/*  743 */             str13 = "REAL";
/*  744 */           } else if (str12.equalsIgnoreCase("decimal")) {
/*  745 */             str13 = "DECIMAL(38, 9)";
/*  746 */           } else if (str12.equalsIgnoreCase("numeric")) {
/*  747 */             str13 = "NUMERIC(38, 9)";
/*  748 */           } else if (str12.equalsIgnoreCase("double")) {
/*  749 */             str13 = "DOUBLE PRECISION";
/*      */           } else {
/*  751 */             throw this.mMsgFactory.createException(951015);
/*      */           } 
/*  753 */           str4 = str4 + "CAST " + "(" + str11 + " AS " + str13 + ")";
/*      */           
/*      */           continue;
/*      */         } 
/*      */         
/*  758 */         throw this.mMsgFactory.createException(951015);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  932 */       if (str6.equals("escape") && stringTokenizer1.hasMoreTokens()) {
/*      */ 
/*      */ 
/*      */         
/*  936 */         String str = stringTokenizer1.nextToken("}");
/*  937 */         StringTokenizer stringTokenizer2 = new StringTokenizer(str, " ");
/*  938 */         if (stringTokenizer2.hasMoreTokens()) {
/*  939 */           str4 = str4 + "escape " + stringTokenizer2.nextToken();
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  956 */       if (str6.equals("oj") && stringTokenizer1.hasMoreTokens()) {
/*      */         
/*  958 */         String str8 = stringTokenizer1.nextToken("}");
/*  959 */         StringTokenizer stringTokenizer2 = new StringTokenizer(str8, " ", true);
/*  960 */         Vector<String> vector = new Vector();
/*  961 */         String str9 = "", str10 = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  968 */         while (stringTokenizer2.hasMoreTokens()) {
/*      */ 
/*      */ 
/*      */           
/*  972 */           str9 = stringTokenizer2.nextToken(); str10 = "";
/*  973 */           if (str9.equalsIgnoreCase("ON") || str9
/*  974 */             .equalsIgnoreCase("LEFT"))
/*      */           {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  981 */             throw this.mMsgFactory.createException(951076, new Object[] { "\"" + str8 + "\"" });
/*      */           }
/*  983 */           while (stringTokenizer2.hasMoreTokens() && 
/*  984 */             !str9.equalsIgnoreCase("LEFT") && 
/*  985 */             !str9.equalsIgnoreCase("OUTER") && 
/*  986 */             !str9.equalsIgnoreCase("JOIN") && 
/*  987 */             !str9.equalsIgnoreCase("ON")) {
/*      */             
/*  989 */             str10 = str10 + str9;
/*  990 */             str9 = stringTokenizer2.nextToken();
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  999 */           if (bool) {
/* 1000 */             str4 = str4 + str10.trim();
/*      */           }
/*      */           else {
/*      */             
/* 1004 */             vector.add(str10.trim());
/*      */           } 
/*      */ 
/*      */           
/* 1008 */           if (!stringTokenizer2.hasMoreTokens())
/*      */           {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1015 */             throw this.mMsgFactory.createException(951076, new Object[] { "\"" + str8 + "\"" });
/*      */           }
/*      */           
/* 1018 */           String str = str9;
/*      */           
/* 1020 */           if (str.equalsIgnoreCase("ON")) {
/*      */             
/* 1022 */             String str11 = "";
/* 1023 */             while (stringTokenizer2.hasMoreTokens()) {
/*      */               
/* 1025 */               str = stringTokenizer2.nextToken();
/*      */ 
/*      */ 
/*      */               
/* 1029 */               if (bool) {
/* 1030 */                 str11 = str11 + str;
/*      */                 continue;
/*      */               } 
/* 1033 */               if (str.equalsIgnoreCase("ON")) {
/* 1034 */                 str11 = str11 + " and "; continue;
/*      */               } 
/* 1036 */               str11 = str11 + str;
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1047 */             if (bool) {
/* 1048 */               str3 = " on" + str11;
/*      */               
/*      */               continue;
/*      */             } 
/* 1052 */             str3 = " where " + str11; continue;
/*      */           } 
/* 1054 */           if (str.equalsIgnoreCase("LEFT")) {
/*      */             
/* 1056 */             if (stringTokenizer2.countTokens() < 3)
/*      */             {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/* 1063 */               throw this.mMsgFactory.createException(951076, new Object[] { "\"" + str8 + "\"" }); } 
/* 1064 */             if (!stringTokenizer2.nextToken().equals(" ") || 
/* 1065 */               !stringTokenizer2.nextToken().equalsIgnoreCase("OUTER") || 
/* 1066 */               !stringTokenizer2.nextToken().equals(" ") || 
/* 1067 */               !stringTokenizer2.nextToken().equalsIgnoreCase("JOIN"))
/*      */             {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/* 1074 */               throw this.mMsgFactory.createException(951076, new Object[] { "\"" + str8 + "\"" }); } 
/* 1075 */             if (bool) {
/* 1076 */               str4 = str4 + " left outer join ";
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             continue;
/*      */           } 
/*      */ 
/*      */           
/* 1085 */           throw this.mMsgFactory.createException(951076, new Object[] { "\"" + str8 + "\"" });
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1101 */         if (!bool) {
/*      */           
/* 1103 */           String str = "";
/* 1104 */           byte b1 = 0;
/* 1105 */           int i = vector.size();
/* 1106 */           for (b1 = 0; b1 < i; b1++) {
/*      */             
/* 1108 */             if (b1 > 0) {
/* 1109 */               str = str + ", outer(" + vector.elementAt(b1);
/*      */             } else {
/* 1111 */               str = str + vector.elementAt(b1);
/*      */             } 
/*      */           } 
/* 1114 */           for (b1 = 1; b1 <= i - 1; b1++) {
/* 1115 */             str = str + ")";
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 1120 */           str4 = str4 + str;
/*      */         } 
/* 1122 */         if (str3.length() > 0) {
/* 1123 */           str4 = str4 + str3;
/*      */         }
/*      */         continue;
/*      */       } 
/* 1127 */       bool1 = false;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1133 */     if (bool1) {
/* 1134 */       return str4;
/*      */     }
/* 1136 */     return paramString;
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\com\r\\u2\jdbc\UniJDBCNativeSQL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */