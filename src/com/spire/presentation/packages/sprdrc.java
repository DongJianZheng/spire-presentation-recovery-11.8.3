package com.spire.presentation.packages;

public class sprdrc {
   public static final short spr_u00A9_ = 2;
   public static final short spr_u2019_ = 5;
   public static final short spr_u00B6_ = 6;
   public static final short spr_u201C_ = 3;
   public static final short spr_u2018_ = 65;
   public static final short spr_u2020_ = 64;
   public static final short spr_u2026_ = 66;
   public static final short spr_u203C_ = 20;
   public static final short spr_u201D_ = 1;
   public static final short spr_u2031_ = 4;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 4;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = 5 << 4 ^ 1 << 1;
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
