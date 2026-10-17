package com.spire.presentation.packages;

import com.spire.presentation.ShapeAdjust;

public class sprwyy {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 1;
      int k1 = 4 << 3 ^ 3;
      int l1 = 1 << 3 ^ 3 ^ 5;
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

   public static sprepr spr_u253C__u2512_/* $VF was: spr┼┒ */() {
      ShapeAdjust[] ashapeadjust = new ShapeAdjust[0];
      boolean flag = true;
      sprmlz[] asprmlz = new sprmlz[2];
      boolean flag1 = true;
      boolean flag2 = false;
      asprmlz[0] = new sprmlz(
         sprkcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u000eU"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2021_.spr_u2540_/* $VF was: spr╀ */(), 1L, 2L, true
      );
      asprmlz[1] = new sprmlz(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("0)j"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), 1L, 2L, true);
      sprsjca[] asprsjca = new sprsjca[1];
      flag2 = true;
      sprwica[] asprwica = new sprwica[2];
      boolean flag3 = true;
      asprwica[0] = sprwica.spr_u2019_;
      asprwica[1] = sprwica.spr_u201C_;
      long[] along = new long[8];
      boolean flag4 = true;
      along[0] = -27273042329600L - sprmpz.spr_u2122_.spr_u2540_/* $VF was: spr╀ */();
      along[1] = -27273042329600L - sprmpz.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      along[2] = -27273042329612L;
      along[3] = -27273042329600L - sprmpz.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      along[4] = -27273042329600L - sprmpz.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      along[5] = -27273042329613L;
      along[6] = -27273042329600L - sprmpz.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      along[7] = -27273042329600L - sprmpz.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      asprsjca[0] = new sprsjca(asprwica, along, 0L, 0L, sprlpca.spr_u2026_, true, true);
      return new sprepr(
         ashapeadjust,
         asprmlz,
         null,
         null,
         asprsjca,
         new sprgoz(-27273042329600L - sprmpz.spr_u2122_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()),
         new sprgoz(-27273042329600L - sprmpz.spr_u201C_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */())
      );
   }
}
