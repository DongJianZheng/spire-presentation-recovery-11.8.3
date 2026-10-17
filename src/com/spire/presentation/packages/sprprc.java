package com.spire.presentation.packages;

public class sprprc {
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 7;
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 6;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 2 << 3 ^ 5;
      int j1 = 4 << 4 ^ (3 ^ 5) << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 4;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }
}
