/*      */ package asjava.uniclientlibs;
/*      */ 
/*      */ import asjava.uniobjects.UniJava;
/*      */ import java.io.Serializable;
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
/*      */ public class UniDynArray
/*      */   extends UniString
/*      */   implements Serializable
/*      */ {
/*      */   public boolean is4u2rest = false;
/*      */   
/*      */   public UniDynArray() {
/*   63 */     this("");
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
/*      */   public UniDynArray(Object paramObject) {
/*   75 */     super(paramObject);
/*      */   }
/*      */   
/*      */   public UniDynArray(UniString paramUniString) {
/*   79 */     super(paramUniString);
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
/*      */   public UniDynArray(String paramString) {
/*   91 */     super(paramString);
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
/*      */   public UniDynArray(UniConnection paramUniConnection, Object paramObject) {
/*  104 */     super(paramUniConnection, paramObject);
/*      */   }
/*      */   
/*      */   public UniDynArray(UniConnection paramUniConnection, byte[] paramArrayOfbyte) {
/*  108 */     super(paramUniConnection, paramArrayOfbyte);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDynArray(UniConnection paramUniConnection) {
/*  119 */     super(paramUniConnection);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UniDynArray(UniDynArray paramUniDynArray) {
/*  130 */     super(paramUniDynArray);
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
/*      */   public int count(int paramInt1, int paramInt2, int paramInt3) {
/*  147 */     return count_marks(paramInt1, paramInt2, paramInt3, 0);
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
/*      */   public int count(int paramInt1, int paramInt2) {
/*  162 */     return count(paramInt1, paramInt2, 0);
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
/*      */   public int count(int paramInt) {
/*  175 */     return count(paramInt, 0, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int count() {
/*  186 */     return count(0, 0, 0);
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
/*      */   public int dcount(int paramInt1, int paramInt2, int paramInt3) {
/*  209 */     checkBytesChanged();
/*  210 */     if (this.dynArray.size() == 0) {
/*  211 */       return 0;
/*      */     }
/*  213 */     return count_marks(paramInt1, paramInt2, paramInt3, -1) + 1;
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
/*      */   public int dcount(int paramInt1, int paramInt2) {
/*  230 */     return dcount(paramInt1, paramInt2, 0);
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
/*      */   public int dcount(int paramInt) {
/*  244 */     return dcount(paramInt, 0, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int dcount() {
/*  255 */     return dcount(0, 0, 0);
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
/*      */   public void delete(int paramInt1, int paramInt2, int paramInt3) {
/*  270 */     UniJava.uniLog("Enter UniDynArray::delete(int aField, int aValue, int aSubValue)");
/*      */ 
/*      */ 
/*      */     
/*  274 */     checkBytesChanged();
/*      */ 
/*      */ 
/*      */     
/*  278 */     if (paramInt1 <= 0 || paramInt1 > this.dynArray.size()) {
/*      */       
/*  280 */       UniJava.uniLog("UniDynArray::delete() Return From (aField <= 0) || (aField > dynArray.size())");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  285 */     if (paramInt2 == 0) {
/*  286 */       this.dynArray.removeElementAt(paramInt1 - 1);
/*  287 */       this.dynArrayChanged = true;
/*  288 */       UniJava.uniLog("UniDynArray::delete() Return From aValue == 0");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  293 */     Vector<Vector> vector = this.dynArray.elementAt(paramInt1 - 1);
/*      */ 
/*      */     
/*  296 */     if (paramInt2 < 0 || paramInt2 > vector.size()) {
/*      */       
/*  298 */       UniJava.uniLog("UniDynArray::delete() Return From (aValue < 0) || (aValue > fieldVector.size())");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  303 */     if (paramInt3 == 0) {
/*  304 */       vector.removeElementAt(paramInt2 - 1);
/*  305 */       this.dynArrayChanged = true;
/*  306 */       UniJava.uniLog("UniDynArray::delete() Return From aSubValue == 0");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  311 */     Vector vector1 = vector.elementAt(paramInt2 - 1);
/*      */ 
/*      */     
/*  314 */     if (paramInt3 < 0 || paramInt3 > vector1.size()) {
/*      */       
/*  316 */       UniJava.uniLog("UniDynArray::delete() Return From (aSubValue < 0) || (aSubValue > valueVector.size())");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  321 */     this.dynArrayChanged = true;
/*  322 */     vector1.removeElementAt(paramInt3 - 1);
/*  323 */     UniJava.uniLog("Exit UniDynArray::delete(int aField, int aValue, int aSubValue)");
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
/*      */   public void delete(int paramInt1, int paramInt2) {
/*  336 */     delete(paramInt1, paramInt2, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void delete(int paramInt) {
/*  347 */     delete(paramInt, 0, 0);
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
/*      */   public UniDynArray extract(int paramInt1, int paramInt2, int paramInt3) {
/*  364 */     UniDynArray uniDynArray = new UniDynArray(this.uniConnection);
/*      */ 
/*      */     
/*  367 */     if (paramInt1 == -1) {
/*  368 */       return this;
/*      */     }
/*      */     
/*  371 */     checkBytesChanged();
/*      */ 
/*      */     
/*  374 */     if (paramInt1 > this.dynArray.size() || paramInt1 < -1)
/*      */     {
/*  376 */       return uniDynArray;
/*      */     }
/*      */ 
/*      */     
/*  380 */     if (paramInt1 == 0) {
/*  381 */       if (paramInt2 == 0 && paramInt3 == 0) {
/*  382 */         return uniDynArray;
/*      */       }
/*  384 */       paramInt1 = 1;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  389 */     Vector<Vector> vector = this.dynArray.elementAt(paramInt1 - 1);
/*      */ 
/*      */     
/*  392 */     if (paramInt2 == 0 && paramInt3 == 0) {
/*  393 */       uniDynArray = new UniDynArray(this.uniConnection);
/*  394 */       int i = vector.size();
/*      */       
/*  396 */       for (byte b = 0; b < i; b++) {
/*  397 */         Vector<byte[]> vector2 = vector.elementAt(b);
/*  398 */         int j = vector2.size();
/*  399 */         for (byte b1 = 0; b1 < j; b1++) {
/*  400 */           uniDynArray.append(vector2.elementAt(b1));
/*      */           
/*  402 */           if (b1 != j - 1) {
/*  403 */             uniDynArray.append(getMarkByte(3));
/*      */           }
/*      */         } 
/*      */         
/*  407 */         if (b != i - 1) {
/*  408 */           uniDynArray.append(getMarkByte(2));
/*      */         }
/*      */       } 
/*  411 */       return uniDynArray;
/*      */     } 
/*      */ 
/*      */     
/*  415 */     if (paramInt2 == 0) {
/*  416 */       paramInt2 = 1;
/*      */     }
/*      */ 
/*      */     
/*  420 */     if (paramInt2 > vector.size() || paramInt2 < 0) {
/*  421 */       return uniDynArray;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  426 */     Vector<byte[]> vector1 = vector.elementAt(paramInt2 - 1);
/*      */ 
/*      */     
/*  429 */     if (paramInt3 == 0) {
/*  430 */       uniDynArray = new UniDynArray(this.uniConnection);
/*  431 */       int i = vector1.size();
/*      */       
/*  433 */       for (byte b = 0; b < i; b++) {
/*  434 */         uniDynArray.append(vector1.elementAt(b));
/*  435 */         if (b != i - 1)
/*      */         {
/*  437 */           uniDynArray.append(getMarkByte(3));
/*      */         }
/*      */       } 
/*      */       
/*  441 */       return uniDynArray;
/*      */     } 
/*      */ 
/*      */     
/*  445 */     if (paramInt3 > vector1.size() || paramInt3 < 0) {
/*  446 */       return uniDynArray;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  452 */     uniDynArray.append(vector1.elementAt(paramInt3 - 1));
/*  453 */     return uniDynArray;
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
/*      */   public UniDynArray extract(int paramInt1, int paramInt2) {
/*  467 */     return extract(paramInt1, paramInt2, 0);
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
/*      */   public UniDynArray extract(int paramInt) {
/*  479 */     return extract(paramInt, 0, 0);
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
/*      */   public void insert(int paramInt1, int paramInt2, int paramInt3, Object paramObject) {
/*  500 */     byte[] arrayOfByte = getByteValue(paramObject);
/*      */ 
/*      */     
/*  503 */     if (arrayOfByte == null || (arrayOfByte.length == 0 && !this.is4u2rest)) {
/*      */       
/*  505 */       UniJava.uniLog("UniDynArray::insert(int aField, int aValue, int aSubValue, Object aString) returns from insertBytes.length == 0");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  510 */     checkBytesChanged();
/*      */ 
/*      */     
/*  513 */     if (paramInt1 < 0) {
/*  514 */       Vector<Vector> vector2 = new Vector();
/*  515 */       Vector<byte[]> vector3 = new Vector();
/*  516 */       this.dynArray.addElement(vector2);
/*  517 */       vector2.addElement(vector3);
/*  518 */       vector3.addElement(arrayOfByte);
/*      */       
/*  520 */       this.dynArrayChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  525 */       if (hasMarkBytes(arrayOfByte)) {
/*  526 */         regenerateDynArray();
/*      */       }
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  532 */     if (paramInt1 == 0) {
/*  533 */       Vector<Vector> vector2 = new Vector();
/*  534 */       Vector<byte[]> vector3 = new Vector();
/*  535 */       this.dynArray.insertElementAt(vector2, 0);
/*  536 */       vector2.insertElementAt(vector3, 0);
/*  537 */       vector3.addElement(arrayOfByte);
/*      */       
/*  539 */       this.dynArrayChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  544 */       if (hasMarkBytes(arrayOfByte)) {
/*  545 */         regenerateDynArray();
/*      */       }
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  552 */     if (paramInt1 > this.dynArray.size()) {
/*  553 */       int i = this.dynArray.size();
/*      */ 
/*      */ 
/*      */       
/*  557 */       for (int j = i; j < paramInt1 - 1; j++) {
/*  558 */         Vector<Vector> vector2 = new Vector();
/*  559 */         Vector<byte[]> vector3 = new Vector();
/*  560 */         this.dynArray.addElement(vector2);
/*  561 */         vector2.addElement(vector3);
/*  562 */         vector3.addElement(new byte[0]);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  569 */       if (paramInt2 != 0 || paramInt3 != 0) {
/*  570 */         Vector vector2 = new Vector();
/*  571 */         this.dynArray.addElement(vector2);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  577 */     if (paramInt2 == 0 && paramInt3 == 0) {
/*  578 */       Vector<Vector> vector2 = new Vector();
/*  579 */       Vector<byte[]> vector3 = new Vector();
/*  580 */       this.dynArray.insertElementAt(vector2, paramInt1 - 1);
/*  581 */       vector2.insertElementAt(vector3, 0);
/*  582 */       vector3.addElement(arrayOfByte);
/*      */       
/*  584 */       this.dynArrayChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  589 */       if (hasMarkBytes(arrayOfByte)) {
/*  590 */         regenerateDynArray();
/*      */       }
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */ 
/*      */     
/*  598 */     if (paramInt2 == 0) {
/*  599 */       paramInt2 = 1;
/*      */     }
/*      */     
/*  602 */     Vector<Vector> vector = this.dynArray.elementAt(paramInt1 - 1);
/*      */ 
/*      */     
/*  605 */     if (paramInt2 < 0) {
/*  606 */       paramInt2 = vector.size() + 1;
/*      */     }
/*      */ 
/*      */     
/*  610 */     if (paramInt2 > vector.size()) {
/*  611 */       int i = vector.size();
/*      */ 
/*      */ 
/*      */       
/*  615 */       for (int j = i; j < paramInt2 - 1; j++) {
/*  616 */         Vector<byte[]> vector2 = new Vector();
/*  617 */         vector.addElement(vector2);
/*  618 */         vector2.addElement(new byte[0]);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  625 */       if (paramInt3 != 0) {
/*  626 */         Vector vector2 = new Vector();
/*  627 */         vector.addElement(vector2);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  633 */     if (paramInt3 == 0) {
/*  634 */       Vector<byte[]> vector2 = new Vector();
/*  635 */       vector.insertElementAt(vector2, paramInt2 - 1);
/*  636 */       vector2.addElement(arrayOfByte);
/*      */       
/*  638 */       this.dynArrayChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  643 */       if (hasMarkBytes(arrayOfByte)) {
/*  644 */         regenerateDynArray();
/*      */       }
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */ 
/*      */     
/*  652 */     Vector<byte[]> vector1 = vector.elementAt(paramInt2 - 1);
/*      */ 
/*      */     
/*  655 */     if (paramInt3 < 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  661 */       if (vector1.size() == 1 && ((byte[])vector1
/*  662 */         .elementAt(0)).length == 0) {
/*  663 */         vector1.setElementAt(arrayOfByte, 0);
/*      */       } else {
/*      */         
/*  666 */         vector1.addElement(arrayOfByte);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  671 */       if (paramInt3 > vector1.size()) {
/*  672 */         int i = vector1.size();
/*  673 */         for (int j = i; j < paramInt3 - 1; j++) {
/*  674 */           vector1.addElement(new byte[0]);
/*      */         }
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
/*  686 */       vector1.insertElementAt(arrayOfByte, paramInt3 - 1);
/*      */     } 
/*      */     
/*  689 */     this.dynArrayChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  694 */     if (hasMarkBytes(arrayOfByte)) {
/*  695 */       regenerateDynArray();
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
/*      */   public void insert(int paramInt1, int paramInt2, Object paramObject) {
/*  711 */     insert(paramInt1, paramInt2, 0, paramObject);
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
/*      */   public void insert(int paramInt, Object paramObject) {
/*  724 */     insert(paramInt, 0, 0, paramObject);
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
/*      */   public int length(int paramInt1, int paramInt2, int paramInt3) {
/*  742 */     if (paramInt1 < 0) {
/*  743 */       return 0;
/*      */     }
/*      */     
/*  746 */     checkBytesChanged();
/*      */ 
/*      */     
/*  749 */     UniDynArray uniDynArray = extract(paramInt1, paramInt2, paramInt3);
/*      */ 
/*      */     
/*  752 */     return uniDynArray.toString().length();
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
/*      */   public int length(int paramInt1, int paramInt2) {
/*  767 */     return length(paramInt1, paramInt2, 0);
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
/*      */   public int length(int paramInt) {
/*  779 */     return length(paramInt, 0, 0);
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
/*      */   public UniDynArray remove(int paramInt1, int paramInt2, int paramInt3) {
/*  796 */     UniJava.uniLog("Enter UniDynArray::remove(int aField, int aValue, int aSubValue)");
/*      */     
/*  798 */     checkBytesChanged();
/*      */     
/*  800 */     UniDynArray uniDynArray = extract(paramInt1, paramInt2, paramInt3);
/*  801 */     delete(paramInt1, paramInt2, paramInt3);
/*  802 */     UniJava.uniLog("Exit UniDynArray::remove(int aField, int aValue, int aSubValue)");
/*  803 */     return uniDynArray;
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
/*      */   public UniDynArray remove(int paramInt1, int paramInt2) {
/*  818 */     return remove(paramInt1, paramInt2, 0);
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
/*      */   public UniDynArray remove(int paramInt) {
/*  830 */     return remove(paramInt, 0, 0);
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
/*      */   public void replace(int paramInt1, int paramInt2, int paramInt3, Object paramObject) {
/*  847 */     UniJava.uniLog("Enter UniDynArray::replace(int aField, int aValue, int aSubValue, Object aString)");
/*      */ 
/*      */ 
/*      */     
/*  851 */     byte[] arrayOfByte = getByteValue(paramObject);
/*  852 */     if (arrayOfByte == null) {
/*      */       return;
/*      */     }
/*  855 */     if (paramInt1 < 0 || paramInt2 < 0 || paramInt3 < 0) {
/*  856 */       insert(paramInt1, paramInt2, paramInt3, paramObject);
/*      */       
/*  858 */       UniJava.uniLog("Exit UniDynArray::replace(int aField, int aValue, int aSubValue, Object aString)");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  863 */     if (paramInt1 == 0) {
/*  864 */       insert(1, paramInt2, paramInt3, paramObject);
/*      */       
/*  866 */       UniJava.uniLog("Exit UniDynArray::replace(int aField, int aValue, int aSubValue, Object aString)");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  871 */     checkBytesChanged();
/*      */ 
/*      */     
/*  874 */     if (paramInt1 > this.dynArray.size()) {
/*  875 */       for (int i = this.dynArray.size(); i < paramInt1; i++) {
/*  876 */         Vector<Vector> vector2 = new Vector();
/*  877 */         Vector<byte[]> vector3 = new Vector();
/*  878 */         this.dynArray.addElement(vector2);
/*  879 */         vector2.addElement(vector3);
/*  880 */         vector3.addElement(new byte[0]);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  885 */     Vector<Vector> vector = this.dynArray.elementAt(paramInt1 - 1);
/*      */ 
/*      */     
/*  888 */     if (paramInt2 == 0) {
/*  889 */       vector = new Vector();
/*  890 */       Vector<byte[]> vector2 = new Vector();
/*  891 */       this.dynArray.setElementAt(vector, paramInt1 - 1);
/*  892 */       vector.addElement(vector2);
/*  893 */       vector2.addElement(arrayOfByte);
/*      */       
/*  895 */       this.dynArrayChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  900 */       if (hasMarkBytes(arrayOfByte)) {
/*  901 */         regenerateDynArray();
/*      */       }
/*  903 */       UniJava.uniLog("Exit UniDynArray::replace(int aField, int aValue, int aSubValue, Object aString)");
/*      */       
/*      */       return;
/*      */     } 
/*  907 */     if (paramInt2 > vector.size()) {
/*  908 */       for (int i = vector.size(); i < paramInt2; i++) {
/*  909 */         Vector<byte[]> vector2 = new Vector();
/*  910 */         vector.addElement(vector2);
/*  911 */         vector2.addElement(new byte[0]);
/*      */       } 
/*      */     }
/*      */     
/*  915 */     Vector<byte[]> vector1 = vector.elementAt(paramInt2 - 1);
/*      */ 
/*      */     
/*  918 */     if (paramInt3 > vector1.size()) {
/*  919 */       for (int i = vector1.size(); i < paramInt3; i++) {
/*  920 */         vector1.addElement(new byte[0]);
/*      */       }
/*      */     }
/*      */     
/*  924 */     if (paramInt3 == 0) {
/*  925 */       vector1 = (Vector)new Vector<>();
/*  926 */       vector.setElementAt(vector1, paramInt2 - 1);
/*  927 */       vector1.addElement(arrayOfByte);
/*      */     } else {
/*  929 */       vector1.setElementAt(arrayOfByte, paramInt3 - 1);
/*      */     } 
/*      */ 
/*      */     
/*  933 */     this.dynArrayChanged = true;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  938 */     if (hasMarkBytes(arrayOfByte)) {
/*  939 */       regenerateDynArray();
/*      */     }
/*  941 */     UniJava.uniLog("Exit UniDynArray::replace(int aField, int aValue, int aSubValue, Object aString)");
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
/*      */   public void replace(int paramInt1, int paramInt2, Object paramObject) {
/*  956 */     replace(paramInt1, paramInt2, 0, paramObject);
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
/*      */   public void replace(int paramInt, Object paramObject) {
/*  969 */     replace(paramInt, 0, 0, paramObject);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean hasMarkBytes(byte[] paramArrayOfbyte) {
/* 1120 */     if (indexOf(paramArrayOfbyte, getMarkByte(1), 0) != -1)
/* 1121 */       return true; 
/* 1122 */     if (indexOf(paramArrayOfbyte, getMarkByte(2), 0) != -1)
/* 1123 */       return true; 
/* 1124 */     if (indexOf(paramArrayOfbyte, getMarkByte(3), 0) != -1) {
/* 1125 */       return true;
/*      */     }
/* 1127 */     return false;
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
/*      */   private int count_marks(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 1158 */     checkBytesChanged();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1165 */     int i = this.dynArray.size();
/* 1166 */     if (i == 0) {
/* 1167 */       return paramInt4;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1173 */     if (paramInt1 < 0 || paramInt1 > i) {
/* 1174 */       return paramInt4;
/*      */     }
/* 1176 */     if (paramInt1 == 0) {
/* 1177 */       return i - 1;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1182 */     Vector<Vector<byte[]>> vector = this.dynArray.elementAt(paramInt1 - 1);
/*      */ 
/*      */     
/* 1185 */     int j = vector.size();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1191 */     if (paramInt2 < 0 || paramInt2 > j)
/* 1192 */       return paramInt4; 
/* 1193 */     if (paramInt2 == 0) {
/* 1194 */       if (j == 1) {
/* 1195 */         byte[] arrayOfByte = ((Vector<byte[]>)vector.firstElement()).firstElement();
/* 1196 */         if (arrayOfByte.length == 0) {
/* 1197 */           return paramInt4;
/*      */         }
/*      */       } 
/* 1200 */       return j - 1;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1206 */     Vector<byte[]> vector1 = vector.elementAt(paramInt2 - 1);
/*      */ 
/*      */     
/* 1209 */     int k = vector1.size();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1215 */     if (paramInt3 < 0 || paramInt3 > k)
/* 1216 */       return paramInt4; 
/* 1217 */     if (paramInt3 == 0) {
/* 1218 */       if (k == 1) {
/* 1219 */         byte[] arrayOfByte = vector1.firstElement();
/* 1220 */         if (arrayOfByte.length == 0)
/* 1221 */           return paramInt4; 
/*      */       } 
/* 1223 */       return k - 1;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1228 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setValue(Object paramObject) {
/* 1239 */     super.setValue(paramObject);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setValue(String paramString) {
/* 1250 */     super.setValue(paramString);
/*      */   }
/*      */ }


/* Location:              C:\U2\UniDK\jdbc\li\\uni-jdbc-2.161.2.jar!\asjav\\uniclientlibs\UniDynArray.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */