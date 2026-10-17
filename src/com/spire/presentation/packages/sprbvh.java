package com.spire.presentation.packages;

public class sprbvh {
   public static final int spr_u00A9_ = 9;
   public static final int spr_u2019_ = 7;
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 6;
   public static final int spr_u2018_ = 8;
   public static final int spr_u2020_ = 10;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 4;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ 5;
      int l1 = 5 << 4 ^ 3;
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
