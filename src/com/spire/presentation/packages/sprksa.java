package com.spire.presentation.packages;

public class sprksa {
   public int spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public static sprksa spr_u222E__u2020_/* $VF was: spr∮† */(int i, int j) {
      int k = 0;
      int l = 1;
      int i1 = 1;
      int j1 = 0;

      for (int i2 = j; i2 != 0; i2 = j) {
         int k1 = i / j;
         int l1 = i;
         i = j;
         j = l1 % j;
         l1 = k;
         k = l - k1 * k;
         l = l1;
         l1 = i1;
         i1 = j1 - k1 * i1;
         j1 = l1;
      }

      sprksa sprksa = new sprksa();
      sprksa.spr_u2031_ = l;
      sprksa.spr_u201D_ = j1;
      sprksa.spr_u203C_ = i;
      return sprksa;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2;
      int l1 = 3 << 3;
      int i2 = (3 ^ 5) << 4 ^ 5;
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
