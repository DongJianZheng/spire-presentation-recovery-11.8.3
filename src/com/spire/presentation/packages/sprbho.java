package com.spire.presentation.packages;

@sprtea
public final class sprbho {
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = 3 << 3 ^ 4;
      int i2 = 4 << 4 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("+b\u0006~\u001cl\u0006y)a\u0018e\t");
         case 1:
            return sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fi<Z3k7z");
         default:
            return sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("=c\u0003c\u0007z\u0006--`\u001aL\u0004}\u0000l*a\rc\fL\u0004}\u0000l.b\u001a`\tyH{\ta\u001dhF");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("X0u,o>u+Z3k7z").equals(s)) {
         return 0;
      } else if (sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u001an)a\u0018e\t").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nu4u0l1;\u001av-Z3k7z\u001dw:u;Z3k7z\u0019t-v>o\u007fu>v:5"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("+b\u0006~\u001cl\u0006y)a\u0018e\t");
         case 1:
            return sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fi<Z3k7z");
         default:
            return sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("=c\u0003c\u0007z\u0006--`\u001aL\u0004}\u0000l*a\rc\fL\u0004}\u0000l.b\u001a`\tyH{\ta\u001dhF");
      }
   }
}
