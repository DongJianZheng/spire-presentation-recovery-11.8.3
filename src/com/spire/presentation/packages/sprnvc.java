package com.spire.presentation.packages;

public class sprnvc {
   public static final int spr_u232D_ = 4;
   public static final int spr_u222E_ = 19;
   public static final int spr_u232C_ = 2;
   public static final int spr_u224B_ = 8;
   public static final int spr_uFE34_ = 16;
   public static final int spr_u2042_ = 11;
   public static final int spr_u2030_ = 27;
   public static final int spr_uFE3C_ = 65282;
   public static final int spr_u2023_ = 20;
   public static final int spr_u2013_ = 25;
   public static final int spr_uFEFF__u2014_ = 1;
   public static final int spr_u00AC_ = 23;
   public static final int spr_uFE3B_ = 15;
   public static final int spr_u203B_ = 28;
   public static final int spr_u00A7_ = 18;
   public static final int spr_u2046_ = 24;
   public static final int spr_u2122_ = 6;
   public static final int spr_u2021_ = 17;
   public static final int spr_u2022_ = 3;
   public static final int spr_u00AE_ = 22;
   public static final int spr_u00A9_ = 12;
   public static final int spr_u2019_ = 21;
   public static final int spr_u00B6_ = 7;
   public static final int spr_u201C_ = 26;
   public static final int spr_u2018_ = 65281;
   public static final int spr_u2020_ = 14;
   public static final int spr_u2026_ = 13;
   public static final int spr_u203C_ = 10;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 9;

   public static boolean spr_u244A__uFE3B_/* $VF was: spr⑊︻ */(int i) {
      return i >= 1 && i <= 28 || i >= 65281 && i <= 65282;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = 4 << 3 ^ 2;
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

   public static boolean spr_u2589__uFE34_/* $VF was: spr▉︴ */(int i) {
      switch (i) {
         case 65281:
         case 65282:

            return false;
         default:
            return true;
      }
   }
}
