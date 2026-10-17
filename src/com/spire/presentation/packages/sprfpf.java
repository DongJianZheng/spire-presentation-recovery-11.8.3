package com.spire.presentation.packages;

public class sprfpf {
   private static final String spr_u2031_ = "com.spire.psmodel.security.pqc.jcajce.provider.falcon.";

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 2 << 3 ^ 3;
      int i1 = 4 << 4 ^ 1 << 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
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
}
