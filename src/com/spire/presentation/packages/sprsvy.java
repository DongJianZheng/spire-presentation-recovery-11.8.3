package com.spire.presentation.packages;

import com.spire.presentation.ShapeAdjust;

public class sprsvy {
   public static sprepr spr_u253C__u2512_/* $VF was: spr┼┒ */() {
      ShapeAdjust[] ashapeadjust = new ShapeAdjust[0];
      boolean flag = true;
      sprmlz[] asprmlz = new sprmlz[5];
      boolean flag1 = true;
      boolean flag3 = false;
      asprmlz[0] = new sprmlz(
         sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014TM\u0000"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), 1L, 10L, true
      );
      asprmlz[1] = new sprmlz(
         sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("G_\u0010\b"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2022_.spr_u2540_/* $VF was: spr╀ */(), 3L, 4L, true
      );
      asprmlz[2] = new sprmlz(
         sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0018\u0002"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2022_.spr_u2540_/* $VF was: spr╀ */(), 1L, 2L, true
      );
      asprmlz[3] = new sprmlz(
         sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0010\b"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2022_.spr_u2540_/* $VF was: spr╀ */(), 1L, 4L, true
      );
      asprmlz[4] = new sprmlz(
         sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0018\u0005"), sprfsca.spr_u2046_, -27273042329600L - sprmpz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), 1L, 5L, true
      );
      sprhoz[] asprhoz = new sprhoz[4];
      boolean flag2 = true;
      asprhoz[0] = new sprhoz(-27273042329600L - sprmpz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */(), -27273042329612L, -27273042329613L);
      asprhoz[1] = new sprhoz(
         -27273042329600L - sprmpz.spr_u2122_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u2019_.spr_u2540_/* $VF was: spr╀ */(), -27273042329614L
      );
      asprhoz[2] = new sprhoz(
         -27273042329600L - sprmpz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */(), -27273042329615L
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
      along[2] = 5L;
      along[3] = 0L;
      along[4] = 5L;
      along[5] = 5L;
      along[6] = 0L;
      along[7] = 5L;
      asprsjca[0] = new sprsjca(asprwica, along, 5L, 5L, sprlpca.spr_u203C_, true, true);
      return new sprepr(
         ashapeadjust,
         asprmlz,
         asprhoz,
         null,
         asprsjca,
         new sprgoz(-27273042329600L - sprmpz.spr_u2122_.spr_u2540_/* $VF was: spr╀ */(), -27273042329616L),
         new sprgoz(-27273042329600L - sprmpz.spr_u201C_.spr_u2540_/* $VF was: spr╀ */(), -27273042329600L - sprmpz.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */())
      );
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 4;
      int l1 = 3 << 3 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 2 << 1;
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
