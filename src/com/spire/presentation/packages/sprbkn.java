package com.spire.presentation.packages;

@sprtea
public class sprbkn {
   @sprtea
   public static sprsuja[] spr_u251E__u250B_/* $VF was: spr┞┋ */(sprgdp sprgdp) {
      sprsuja[] asprsuja1 = new sprsuja[2];
      boolean flag = true;
      asprsuja1[0] = sprgdp.spr_u3004__u2509_/* $VF was: spr〄┉ */();
      asprsuja1[1] = sprgdp.spr_u2525__u250A_/* $VF was: spr┥┊ */();
      sprsuja[] asprsuja = asprsuja1;
      switch (sprgdp.spr_u2013__u250B_/* $VF was: spr–┋ */()) {
         case 0:
         case 1:
         case 2:
         case 3:
         default:
            return asprsuja;
      }
   }

   @sprtea
   public static sprdsp spr_u251C__u250A_/* $VF was: spr├┊ */(sprdsp sprdsp) {
      sprdsp sprdspx = new sprdsp();

      int i;
      for (int l = i = 0; l < sprdsp.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++i) {
         int j = sprdsp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
         int k = (Integer)sprdsp.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
         if (!sprdspx.spr_u252B__u2529_/* $VF was: spr┫┩ */(k)) {
            sprdspx.spr_u222B__u2514_/* $VF was: spr∫└ */(k, j);
         }
      }

      return sprdspx;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = (3 ^ 5) << 4 ^ 3;
      int l1 = 5 << 3 ^ 2;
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
