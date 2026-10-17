package com.spire.presentation.packages;

@sprtea
public final class sprseo {
   public static final int spr_u00B6_ = 5;
   public static final int spr_u201C_ = 7;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 6;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 3;
      int k1 = 5 << 4 ^ 5;
      int l1 = 5 << 4 ^ 1 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u0013v.{\ng-m\bn\u001e");
         case 1:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003S\u0019n\u0014J\b~\u0004I\u001dV\fC");
         case 2:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u0013v.{\ng*k\u0002g\u0016");
         case 3:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003S\u0019n\u0014J\bj\u0002S\u0003N");
         case 4:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u000eV\u0003r\u001fK\u0014a\u0012");
         case 5:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8T\u0004N9C\u001d_)U\u000eO\u0000_\u0003N");
         case 6:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u000eV\u0003r\u001fO\u0013n\u0016k\u0017g\u000eg\b");
         default:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8T\u0006T\u0002M\u0003\u001a(W\u000bj\u0001O\u001eo\u0003S\u0019n\u0014J\b\u001a\u001b[\u0001O\b\u0014");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u0013v.{\ng-m\bn\u001e");
         case 1:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003S\u0019n\u0014J\b~\u0004I\u001dV\fC");
         case 2:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u0013v.{\ng*k\u0002g\u0016");
         case 3:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003S\u0019n\u0014J\bj\u0002S\u0003N");
         case 4:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u000eV\u0003r\u001fK\u0014a\u0012");
         case 5:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8T\u0004N9C\u001d_)U\u000eO\u0000_\u0003N");
         case 6:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u000eV\u0003r\u001fO\u0013n\u0016k\u0017g\u000eg\b");
         default:
            return sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8T\u0006T\u0002M\u0003\u001a(W\u000bj\u0001O\u001eo\u0003S\u0019n\u0014J\b\u001a\u001b[\u0001O\b\u0014");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u0013v.{\ng-m\bn\u001e").equals(s)) {
         return 0;
      } else if (sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003S\u0019n\u0014J\b~\u0004I\u001dV\fC").equals(s)) {
         return 1;
      } else if (sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u0013v.{\ng*k\u0002g\u0016").equals(s)) {
         return 2;
      } else if (sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003S\u0019n\u0014J\bj\u0002S\u0003N").equals(s)) {
         return 3;
      } else if (sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u000eV\u0003r\u001fK\u0014a\u0012").equals(s)) {
         return 4;
      } else if (sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8T\u0004N9C\u001d_)U\u000eO\u0000_\u0003N").equals(s)) {
         return 5;
      } else if (sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u000eV\u0003r\u001fO\u0013n\u0016k\u0017g\u000eg\b").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003Q\u0003U\u001aTM\u007f\u0000\\=V\u0018I8T\u0004N9C\u001d_MT\fW\b\u0014"));
      }
   }
}
