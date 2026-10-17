package com.spire.presentation.packages;

import com.spire.presentation.ShapeAdjust;

public class sprpaz {
   public static sprepr spr_u253C__u2512_/* $VF was: spr┼┒ */() {
      ShapeAdjust[] ashapeadjust = new ShapeAdjust[0];
      boolean flag = true;
      sprmlz[] asprmlz = new sprmlz[7];
      boolean flag1 = true;
      boolean flag3 = false;
      asprmlz[0] = new sprmlz(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\b"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2021_.spr_u2540_/* $VF was: spr╀ */(), 3L, 4L, false);
      asprmlz[1] = new sprmlz(sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("dF"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), 3L, 4L, false);
      asprmlz[2] = new sprmlz(
         sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0019;N"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2022_.spr_u2540_/* $VF was: spr╀ */(), 3L, 4L, true
      );
      asprmlz[3] = new sprmlz(
         sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gi\u0016"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2022_.spr_u2540_/* $VF was: spr╀ */(), 1L, 2L, true
      );
      asprmlz[4] = new sprmlz(
         sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019;N"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2022_.spr_u2540_/* $VF was: spr╀ */(), 1L, 4L, true
      );
      asprmlz[5] = new sprmlz(
         sprhty.spr_u2156__u201C_/* $VF was: spr⅖“ */("Si\u0010"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2021_.spr_u2540_/* $VF was: spr╀ */(), 1L, 4L, true
      );
      asprmlz[6] = new sprmlz(
         sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012;N"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), 1L, 4L, true
      );
      sprhoz[] asprhoz = new sprhoz[4];
      boolean flag2 = true;
      asprhoz[0] = new sprhoz(
         -27273042329600L - sprmpz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u2031_.spr_u2540_/* $VF was: spr╀ */(), -27273042329614L
      );
      asprhoz[1] = new sprhoz(
         -27273042329600L - sprmpz.spr_u2122_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u2019_.spr_u2540_/* $VF was: spr╀ */(), -27273042329615L
      );
      asprhoz[2] = new sprhoz(
         -27273042329600L - sprmpz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */(), -27273042329616L
      );
      asprhoz[3] = new sprhoz(-27273042329600L - sprmpz.spr_u201C_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u2019_.spr_u2540_/* $VF was: spr╀ */(), 0L);
      sprsjca[] asprsjca = new sprsjca[1];
      flag3 = true;
      sprwica[] asprwica = new sprwica[5];
      boolean flag4 = true;
      asprwica[0] = sprwica.spr_u2019_;
      asprwica[1] = sprwica.spr_u201D_;
      asprwica[2] = sprwica.spr_u201D_;
      asprwica[3] = sprwica.spr_u201D_;
      asprwica[4] = sprwica.spr_u2031_;
      long[] along = new long[8];
      boolean flag5 = true;
      along[0] = 0L;
      along[1] = 1L;
      along[2] = 1L;
      along[3] = 0L;
      along[4] = 2L;
      along[5] = 1L;
      along[6] = 1L;
      along[7] = 2L;
      asprsjca[0] = new sprsjca(asprwica, along, 2L, 2L, sprlpca.spr_u203C_, true, true);
      return new sprepr(
         ashapeadjust, asprmlz, asprhoz, null, asprsjca, new sprgoz(-27273042329617L, -27273042329618L), new sprgoz(-27273042329612L, -27273042329613L)
      );
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4;
      int k1 = 4 << 3 ^ 4;
      int l1 = 4 << 4 ^ 1;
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
