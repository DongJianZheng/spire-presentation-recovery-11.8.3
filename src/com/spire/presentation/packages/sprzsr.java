package com.spire.presentation.packages;

public final class sprzsr {
   public static void spr_u2555__u2544_/* $VF was: spr╕╄ */(sprbyr sprbyr) {
      new sprzwr(sprbyr).spr_u250E__u2545_/* $VF was: spr┎╅ */();
      new sprpzr(sprbyr).spr_u257C__u2545_/* $VF was: spr╼╅ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 3;
      int k1 = 1 << 3 ^ 4;
      int l1 = 1 << 3 ^ 2 ^ 5;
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
