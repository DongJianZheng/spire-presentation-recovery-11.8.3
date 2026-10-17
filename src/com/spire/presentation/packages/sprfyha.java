package com.spire.presentation.packages;

public final class sprfyha {
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 66;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2;
      int k1 = 1 << 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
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
}
