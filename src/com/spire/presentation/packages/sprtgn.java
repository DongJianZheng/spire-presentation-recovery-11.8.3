package com.spire.presentation.packages;

@sprtea
public final class sprtgn {
   public static final int spr_u00AE_ = 33639248;
   public static final int spr_u00A9_ = 101010256;
   public static final int spr_u2019_ = 4;
   public static final int spr_u00B6_ = 4096;
   public static final short spr_u201C_ = 45;
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 2;
   public static final long spr_u2026_ = 4294967295L;
   public static final int spr_u203C_ = 67324752;
   public static final short spr_u201D_ = 20;
   public static final int spr_u2031_ = 12;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = 1 << 3 ^ 2;
      int i2 = 4 << 4 ^ 3 << 2 ^ 1;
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
