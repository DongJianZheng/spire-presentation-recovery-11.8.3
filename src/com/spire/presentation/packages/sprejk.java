package com.spire.presentation.packages;

public class sprejk {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int i1 = 3 << 3 ^ 2 ^ 5;
      int j1 = s.length();
      char[] achar1 = new char[j1];
      boolean flag = true;
      int j;
      j1 = j = j1 - 1;
      char[] achar = achar1;
      byte b0 = 1;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public byte[] spr_u2512__uFE34_/* $VF was: spr┒︴ */(int i, boolean j) {
      return new sprwik(null).spr_u2512__uFE34_/* $VF was: spr┒︴ */(i, (boolean)j);
   }
}
