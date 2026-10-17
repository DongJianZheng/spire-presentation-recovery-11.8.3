package com.spire.presentation.packages;

public final class sprvws {
   public static boolean spr_u215B__u2547_/* $VF was: spr⅛╇ */(double d0) {
      return d0 < 0.0 ? false : !(d0 > 100.0);
   }

   public static boolean spr_u21A0__u2557_/* $VF was: spr↠╗ */(double d0) {
      return d0 < 0.0 ? false : !(d0 >= 2.16E7);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4 ^ 5 << 1;
      int j1 = 4 << 3 ^ 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }
}
