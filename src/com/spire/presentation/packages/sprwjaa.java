package com.spire.presentation.packages;

public final class sprwjaa {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012?-=-?6$-##!");
         case 2:
            return spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eh8|6h(");
         default:
            return sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017#)#-:,m\f8//'?\u0011=#.'\u0019;='m4,.8'c");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Default".equals(s)) {
         return 0;
      } else if (spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y(f*f(}3f4h6").equals(s)) {
         return 1;
      } else if (sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019#/7!#?").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fg1g5~4)\u0014|7k?{\ty;j?]#y?)4h7lt"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012?-=-?6$-##!");
         case 2:
            return spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eh8|6h(");
         default:
            return sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017#)#-:,m\f8//'?\u0011=#.'\u0019;='m4,.8'c");
      }
   }
}
