package com.spire.presentation.packages;

public class sprrpk {
   public static final int spr_u222E_ = 2;
   public static final int spr_u232C_ = 12;
   public static final int spr_u224B_ = 17;
   public static final int spr_uFE34_ = 3;
   public static final int spr_u2042_ = 13;
   public static final int spr_u2030_ = 19;
   public static final int spr_uFE3C_ = 9;
   public static final int spr_u2023_ = 27;
   public static final int spr_u2013_ = 8;
   public static final int spr_uFEFF__u2014_ = 15;
   public static final int spr_u00AC_ = 11;
   public static final int spr_uFE3B_ = 14;
   public static final int spr_u203B_ = 24;
   public static final int spr_u00A7_ = 21;
   public static final int spr_u2046_ = 7;
   public static final int spr_u2122_ = 25;
   public static final int spr_u2021_ = 22;
   public static final int spr_u2022_ = 10;
   public static final int spr_u00AE_ = 20;
   public static final int spr_u00A9_ = 26;
   public static final int spr_u2019_ = 23;
   public static final int spr_u00B6_ = 4;
   public static final int spr_u201C_ = 28;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 16;
   public static final int spr_u2026_ = 29;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 18;
   public static final int spr_u2031_ = 6;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 ^ 5;
      int k1 = 2 ^ 5;
      int l1 = 4 << 4 ^ 5 << 1;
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
