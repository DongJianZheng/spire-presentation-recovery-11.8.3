package com.spire.presentation.packages;

public class sprusc {
   public static final int spr_u2030_ = 6;
   public static final int spr_uFE3C_ = 4;
   public static final int spr_u2023_ = 3;
   public static final int spr_u2013_ = 7;
   public static final int spr_uFEFF__u2014_ = 13;
   public static final int spr_u00AC_ = 10;
   public static final int spr_uFE3B_ = 14;
   public static final int spr_u203B_ = 20;
   public static final int spr_u00A7_ = 11;
   public static final int spr_u2046_ = 17;
   public static final int spr_u2122_ = 102;
   public static final int spr_u2021_ = 8;
   public static final int spr_u2022_ = 101;
   public static final int spr_u00AE_ = 16;
   public static final int spr_u00A9_ = 9;
   public static final int spr_u2019_ = 12;
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 18;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 100;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 19;
   public static final int spr_u2031_ = 15;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int l1 = 1 << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 3;
      int j1 = l;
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
