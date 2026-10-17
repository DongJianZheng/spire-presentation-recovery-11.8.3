package com.spire.presentation.packages;

public final class sprmbea {
   public static int spr_u252E__u215E_/* $VF was: spr┮⅞ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("data");
      }

      byte b0 = 2;

      try {
         sprosda sprosda;
         if ((sprosda = new sprosda(abyte)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() == 48 && sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            switch (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */()) {
               case 2:

                  b0 = 0;
                  break;
               case 48:
                  b0 = 1;
            }
         }

         return b0;
      } catch (Exception exception) {
         throw new sprlcia(sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("xfgi}au(P[_& (uiei"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 3;
      int l1 = 4 << 4 ^ (3 ^ 5) << 1;
      int i2 = 4 << 3 ^ 3;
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
