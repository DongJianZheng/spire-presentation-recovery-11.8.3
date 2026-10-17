package com.spire.presentation.packages;

@sprtea
public class sprjan {
   public static final int spr_u00A9_ = -5;
   public static final int spr_u2019_ = 15;
   public static final int spr_u00B6_ = 0;
   public static final int spr_u201C_ = 15;
   public static final int spr_u2018_ = 128;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = -3;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 8192;
   public static final int spr_u2031_ = -2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int j1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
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
