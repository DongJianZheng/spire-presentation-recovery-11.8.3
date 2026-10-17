package com.spire.presentation.packages;

public class sprvrc {
   public static final short spr_u2020_ = 23;
   public static final short spr_u2026_ = 21;
   public static final short spr_u203C_ = 24;
   public static final short spr_u201D_ = 20;
   public static final short spr_u2031_ = 22;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = 5 << 4 ^ 3 << 1;
      int i2 = 5 << 3 ^ 3;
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
