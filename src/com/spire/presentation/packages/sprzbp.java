package com.spire.presentation.packages;

@sprtea
public final class sprzbp {
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("xJIM^QO|NSOJIZ");
         case 1:
            return spriqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001c_\u001bH\u0007Y<d*X\u0005Y\u001c_\f");
         default:
            return sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("jUTUPLQ\u001b|NSOJIZrQ]Pk^W\u001fM^WJ^\u0011");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spriqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001c_\u001bH\u0007Y*X\u0005Y\u001c_\f").equals(s)) {
         return 0;
      } else if (sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("xJIM^QOjr|NSOJIZ").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(spriqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0007F\u0007B\u001eCIn\u001cA\u001dX\u001bH C\u000fB9L\u0005\r\u0007L\u0004HG"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4 ^ 5 << 1;
      int k1 = 5 << 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 4;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("xJIM^QO|NSOJIZ");
         case 1:
            return spriqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001c_\u001bH\u0007Y<d*X\u0005Y\u001c_\f");
         default:
            return sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("jUTUPLQ\u001b|NSOJIZrQ]Pk^W\u001fM^WJ^\u0011");
      }
   }
}
