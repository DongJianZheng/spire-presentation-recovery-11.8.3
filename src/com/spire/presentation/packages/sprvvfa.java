package com.spire.presentation.packages;

public class sprvvfa extends sprhnfa {
   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      sprcrfa sprcrfax;
      if ((sprcrfax = this.spr_uFE3B__u201C__uFEFF__u2014_/* $VF was: spr︻“﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0
         && sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0) {
         double d0 = this.spr_u2528__u201C__uFEFF__u2014_/* $VF was: spr┨“﻿— */();
         double d1 = this.spr_u00A9__u201C__uFEFF__u2014_/* $VF was: spr©“﻿— */();
         int i = sprcrfax.spr_u2580__u2509_/* $VF was: spr▀┉ */();
         int j = sprcrfax.spr_u250E__u250A_/* $VF was: spr┎┊ */();
         sprisfa sprisfa = sprlufa.spr_u2555__u2019__uFEFF__u2014_/* $VF was: spr╕’﻿— */(sprcrfax.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
         int k = 0;
         int l = sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         int i1 = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         int j1 = sprisfa.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         int k1 = sprisfa.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         int l1 = 0;
         int i2 = 0;
         sprfwa sprfwa = this.spr_u2031__u00B6__uFEFF__u2014_/* $VF was: spr‱¶﻿— */();
         int j2 = this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */();

         while (k < l) {
            int k2;
            if ((k2 = i + l1 + j1) > sprcrfax.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
               j1 -= k2 - sprcrfax.spr_u2109__u2513_/* $VF was: spr℉┓ */();
            }

            int l2;
            if ((l2 = j + i2 + k1) > sprcrfax.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {
               k1 -= l2 - sprcrfax.spr_u2518__u250A_/* $VF was: spr┘┊ */();
            }

            int i3;
            int j3;
            for (int l4 = i3 = 0; l4 < k1; l4 = ++i3) {
               for (int j4 = j3 = 0; j4 < j1; j4 = j3) {
                  int k3 = (int)(d0 * (j3 + i + l1 + 0.5)) - sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
                  int l3 = (int)(d1 * (i3 + j + i2 + 0.5)) - sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
                  int i4 = aint[k3 + l3 * i1];
                  int[] aint1 = sprisfa.spr_u2020__u250D_/* $VF was: spr†┍ */();
                  int i5 = j3 + i3 * j2;
                  j3++;
                  aint1[i5] = i4;
               }
            }

            sprcrfa sprcrfaxx = new sprcrfa(i + l1, j + i2, j1, k1);
            sprfwa.spr_u25A0__u2018_/* $VF was: spr■‘ */(
               sprcrfaxx.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               sprisfa.spr_u2020__u250D_/* $VF was: spr†┍ */(),
               sprcrfaxx.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               new sprkrfa(sprcrfaxx.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprcrfaxx.spr_u2518__u250A_/* $VF was: spr┘┊ */())
            );
            k += j1 * k1;
            if (k1 > 1) {
               i2 += k1;
            } else if ((l1 += j1) >= sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
               l1 = 0;
               int k4 = sprisfa.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               i2++;
               j1 = k4;
            }
         }
      }
   }

   public sprvvfa(int i, int j, int k, int l, sprfwa sprfwa) {
      super(i, j, k, l, sprfwa);
   }
}
