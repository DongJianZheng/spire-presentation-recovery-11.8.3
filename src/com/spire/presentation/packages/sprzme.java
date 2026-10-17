package com.spire.presentation.packages;

public final class sprzme {
   public static long spr_u257A__u222C_/* $VF was: spr╺∬ */(String s) {
      return s.charAt(1) != 'x' && s.charAt(1) != 'X' ? Long.parseLong(s, 16) : Long.parseLong(s.substring(2), 16);
   }

   public static int spr_u21AE__u222C_/* $VF was: spr↮∬ */(String s) {
      return s.charAt(1) != 120 && s.charAt(1) != 88 ? Integer.parseInt(s, 16) : Integer.parseInt(s.substring(2), 16);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2;
      int k1 = 1 << 3 ^ 2;
      int l1 = 3 << 3 ^ 3 ^ 5;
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
