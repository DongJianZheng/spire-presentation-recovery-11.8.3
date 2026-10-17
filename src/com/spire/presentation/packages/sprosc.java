package com.spire.presentation.packages;

public class sprosc {
   public static final int spr_u2042_ = 16;
   public static final int spr_u2030_ = 12;
   public static final int spr_uFE3C_ = 1;
   public static final int spr_u2023_ = 13;
   public static final int spr_u2013_ = 22;
   public static final int spr_uFEFF__u2014_ = 20;
   public static final int spr_u00AC_ = 18;
   public static final int spr_uFE3B_ = 24;
   public static final int spr_u203B_ = 9;
   public static final int spr_u00A7_ = 14;
   public static final int spr_u2046_ = 0;
   public static final int spr_u2122_ = 5;
   public static final int spr_u2021_ = 21;
   public static final int spr_u2022_ = 23;
   public static final int spr_u00AE_ = 6;
   public static final int spr_u00A9_ = 17;
   public static final int spr_u2019_ = 11;
   public static final int spr_u00B6_ = 8;
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 7;
   public static final int spr_u2020_ = 15;
   public static final int spr_u2026_ = 10;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 19;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2;
      int l1 = (2 ^ 5) << 3 ^ 3;
      int i2 = (3 ^ 5) << 4 ^ 3;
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
