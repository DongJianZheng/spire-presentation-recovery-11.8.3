package com.spire.presentation.packages;

public final class sprthaa {
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 4;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013[3Q").equals(s)) {
         return 0;
      } else if (sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k\u0014{\u0016M\u0007l\rn\u0010").equals(s)) {
         return 1;
      } else if (sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(V\u000eW/]-@").equals(s)) {
         return 2;
      } else if (sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0005m\u0001R\rp\u0001").equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bZ6Z2C3\u0014\u000eA?g(D8F\u000eW/]-@}Z<Y8\u001a"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = 4 << 4 ^ 3;
      int i2 = (2 ^ 5) << 3;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("*q\n{DbD\\\u0005m\u0001R\rp\u0001");
         case 1:
            return sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(D8F\u000eW/]-@");
         case 2:
            return sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k\u0006M\u0007l\rn\u0010");
         default:
            return sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("a3_3[*Z}g(V\u000eA-Q/g>F4D)\u0014+U1A8\u001a");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 0;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("*q\n{DbD\\\u0005m\u0001R\rp\u0001");
         case 1:
            return sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(D8F\u000eW/]-@");
         case 2:
            return sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("7k\u0006M\u0007l\rn\u0010");
         default:
            return sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("a3_3[*Z}g(V\u000eA-Q/g>F4D)\u0014+U1A8\u001a");
      }
   }
}
