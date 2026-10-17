package com.spire.presentation.packages;

public class sprukq {
   public static boolean spr_u00AC__u252C_/* $VF was: spr¬┬ */(double d0, double d1, double d2) {
      return d0 == d1 || d0 < d1 && d0 > d1 - d2 || d0 > d1 && d0 < d1 + d2;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = 5 << 4 ^ 1 << 1;
      int i2 = 4 << 3 ^ 5;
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
}
