package com.spire.presentation.packages;

@sprtea
public final class sprcxz {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3 ^ 5;
      int l1 = 1 << 3 ^ 2;
      int i2 = 2 << 3 ^ 3;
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

            return "Horizontal";
         case 1:
            return "Vertical";
         default:
            return sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "g\u0005Y\u0005]\u001c\\Kq\u0003[\u0007V\u0019W\u0005~\nK\u0004G\u001fv\u0002@\u000eQ\u001f[\u0004\\KD\n^\u001eWE"
            );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Horizontal";
         case 1:
            return "Vertical";
         default:
            return sprsmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("c>]>Y'Xpu8_<R\"S>z1O?C$r9D5U$_?Xp@1Z%S~");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Horizontal".equals(s)) {
         return 0;
      } else if ("Vertical".equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(
            sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ">\\\u0000\\\u0004E\u0005\u0012(Z\u0002^\u000f@\u000e\\'S\u0012]\u001eF/[\u0019W\bF\u0002]\u0005\u0012\u0005S\u0006WE"
            )
         );
      }
   }
}
