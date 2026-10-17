package com.spire.presentation.packages;

public final class sprmis {
   private sprrgs spr_u2031_;

   public void spr_u250C__u2546_/* $VF was: spr┌╆ */(short i) {
      sprfjs a = this.spr_u2031_.spr_u2541__u2545_/* $VF was: spr╁╅ */();
      sprhns[][] ax = this.spr_u2031_.spr_u2023__u2547_/* $VF was: spr‣╇ */();
      sprams axx;
      sprams spramsx = axx = this.spr_u2031_.spr_u222C__u2546_/* $VF was: spr∬╆ */();
      int axxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(
         axx.spr_u21AE__u2547_/* $VF was: spr↮╇ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
      );
      int axxxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(axx.spr_u3027__u2546_/* $VF was: spr〧╆ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u3181_()));
      int axxxxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(
         axx.spr_u21AE__u2547_/* $VF was: spr↮╇ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
      );
      int axxxxxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(axx.spr_u3027__u2546_/* $VF was: spr〧╆ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u3181_()));
      double axxxxxxx = axx.spr_u21AE__u2547_/* $VF was: spr↮╇ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      double axxxxxxxx = spramsx.spr_u3027__u2546_/* $VF was: spr〧╆ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u3181_());
      double axxxxxxxxx = a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2121__u2545_/* $VF was: spr℡╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d3 = a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2121__u2545_/* $VF was: spr℡╅ */().spr_u3181_();
      int j1 = Math.abs(axxxxx - axxx);
      int k1 = Math.abs(axxxxxx - axxxx);
      int l1 = axxx < axxxxx ? 1 : -1;
      int i2 = axxxx < axxxxxx ? 1 : -1;
      int j2 = j1 - k1;
      int k2 = 0;
      int l2 = Math.max(j1, k1) / 2;

      while (true) {
         ax[axxx][axxxx].spr_u201D_ = (short)i;
         ax[axxx][axxxx].spr_u203C_ = (axxx - axxxxxxx) * axxxxxxxxx + (axxxx - axxxxxxxx) * d3;
         ax[axxx][axxxx].spr_u2020_ = true;
         if (k2 == l2) {
            a.spr_u2534_/* $VF was: spr┴ */(i)
               .spr_u21A0__u2547_/* $VF was: spr↠╇ */()
               .spr_u00AE__u2546_/* $VF was: spr®╆ */(
                  new sprgvja(
                     axxx + (int)Math.signum(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2121__u2545_/* $VF was: spr℡╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()),
                     axxxx + (int)Math.signum(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2121__u2545_/* $VF was: spr℡╅ */().spr_u3181_())
                  )
               );
         }

         k2++;
         if (axxx == axxxxx && axxxx == axxxxxx) {
            return;
         }

         int axxxxxxxxxx;
         if ((axxxxxxxxxx = j2 * 2) > -k1) {
            j2 -= k1;
            axxx += l1;
         }

         if (axxxxxxxxxx < j1) {
            j2 += j1;
            axxxx += i2;
         }
      }
   }

   public sprmis(sprrgs sprrgs) {
      this.spr_u2031_ = sprrgs;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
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

   public void spr_u2525__u2546_/* $VF was: spr┥╆ */(short i, double d0, double d1) {
      sprfjs a = this.spr_u2031_.spr_u2541__u2545_/* $VF was: spr╁╅ */();
      sprhns[][] ax = this.spr_u2031_.spr_u2023__u2547_/* $VF was: spr‣╇ */();
      sprams axx;
      sprams spramsx = axx = this.spr_u2031_.spr_u222C__u2546_/* $VF was: spr∬╆ */();
      int axxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(
         axx.spr_u21AE__u2547_/* $VF was: spr↮╇ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
      );
      int axxxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(axx.spr_u3027__u2546_/* $VF was: spr〧╆ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u3181_()));
      int axxxxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(
         axx.spr_u21AE__u2547_/* $VF was: spr↮╇ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
      );
      int axxxxxx = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(axx.spr_u3027__u2546_/* $VF was: spr〧╆ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u3181_()));
      double axxxxxxx = axx.spr_u21AE__u2547_/* $VF was: spr↮╇ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      double axxxxxxxx = spramsx.spr_u3027__u2546_/* $VF was: spr〧╆ */(a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2026__u00A9_/* $VF was: spr…© */().spr_u3181_());
      double axxxxxxxxx = a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2121__u2545_/* $VF was: spr℡╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d5 = a.spr_u2534_/* $VF was: spr┴ */(i).spr_u2121__u2545_/* $VF was: spr℡╅ */().spr_u3181_();
      int j1 = Math.abs(axxxxx - axxx);
      int k1 = Math.abs(axxxxxx - axxxx);
      int l1 = axxx < axxxxx ? 1 : -1;
      int i2 = axxxx < axxxxxx ? 1 : -1;
      int j2 = j1 - k1;

      while (true) {
         int j3;
         if (Math.abs(d0) < Math.abs(d1)) {
            d0 = 0.0;
            d1 = Math.signum(d1);
            j3 = axxx;
         } else {
            d0 = Math.signum(d0);
            d1 = 0.0;
            j3 = axxx;
         }

         int k2 = j3 + (int)d0;
         int l2 = axxxx + (int)d1;
         if (k2 >= 0 && k2 < this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() && l2 >= 0 && l2 < this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() && !ax[k2][l2].spr_u2020_) {
            ax[k2][l2].spr_u201D_ = (short)i;
            ax[k2][l2].spr_u203C_ = (axxx - axxxxxxx) * axxxxxxxxx + (axxxx - axxxxxxxx) * d5;
         }

         if (axxx == axxxxx && axxxx == axxxxxx) {
            return;
         }

         int axxxxxxxxxx;
         if ((axxxxxxxxxx = j2 * 2) > -k1) {
            j2 -= k1;
            axxx += l1;
         }

         if (axxxxxxxxxx < j1) {
            j2 += j1;
            axxxx += i2;
         }
      }
   }
}
