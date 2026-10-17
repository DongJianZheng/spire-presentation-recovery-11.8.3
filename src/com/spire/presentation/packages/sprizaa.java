package com.spire.presentation.packages;

public class sprizaa extends sprgzaa {
   @Override
   public sprvkja spr_u2536__u25A2_/* $VF was: spr┶▢ */(sprzsaa sprzsaa) {
      int a = sprzsaa.spr_u2026_;
      int ax = sprzsaa.spr_u2031_;
      sprzsaa.spr_u2504__u25A2_/* $VF was: spr┄▢ */();
      sprvkja axx = new sprvkja(a, ax, sprzsaa.spr_u2446__u25A2_/* $VF was: spr⑆▢ */() ? 2498570 : 139273);
      sprbnja sprbnja = axx.spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(
         new sprpeja(0, 0, axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), 2, axx.spr_u2582__u2517_/* $VF was: spr▂┗ */()
      );
      sprtlia.spr_u00AE__u222F__uFEFF__u2014_/* $VF was: spr®∯﻿— */(sprzsaa.spr_u201D_, 0, sprbnja.spr_u233A__u251C_/* $VF was: spr⌺├ */(), sprzsaa.spr_u201D_.length);
      axx.spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja);
      return axx;
   }

   @Override
   public sprzsaa spr_u2243__u25A2_/* $VF was: spr≃▢ */(sprvkja sprvkja) {
      int i = sprvkja.spr_u2102__u233A__uFEFF__u2014_/* $VF was: sprℂ⌺﻿— */(sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */()) ? 2498570 : 139273;
      if (sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */() != i) {
         sprvkja = spr_u2587__u25A4_/* $VF was: spr▇▤ */(sprvkja, i);
      }

      sprbnja sprbnja = sprvkja.spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(
         new sprpeja(0, 0, sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), 1, sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */()
      );
      sprzsaa a = new sprzsaa(sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      int ax = sprvkja.spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */()) / 8;
      int k = sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * ax;
      int axx = sprbnja.spr_u25D1__u251B_/* $VF was: spr◑┛ */() - k;
      int i1 = sprbnja.spr_u25D1__u251B_/* $VF was: spr◑┛ */() * sprbnja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int[] aint;
      sprbnja sprbnjax;
      if (axx == 0) {
         aint = a.spr_u201D_;
         sprbnjax = sprbnja;
      } else {
         int[] aint1 = new int[i1 / 4];
         boolean flag = true;
         aint = aint1;
         sprbnjax = sprbnja;
      }

      sprtlia.spr_u2153__u222E__uFEFF__u2014_/* $VF was: spr⅓∮﻿— */(sprbnjax.spr_u233A__u251C_/* $VF was: spr⌺├ */(), aint, 0, i1 / 4);
      sprvkja.spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja);
      if (!sprvkja.spr_u2102__u233A__uFEFF__u2014_/* $VF was: sprℂ⌺﻿— */(sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */())) {
         a.spr_u253C__u25A2_/* $VF was: spr┼▢ */();
         int i2;
         if (axx > 0) {
            i2 = 0;
            int j1 = 0;

            int axxx;
            for (int j3 = axxx = 0; j3 < a.spr_u2031_; j3 = axxx) {
               int axxxx;
               for (int k3 = axxxx = 0; k3 < a.spr_u2026_; k3 = axxxx) {
                  int i6 = j1;
                  int j6 = i2++;
                  j1++;
                  int i5 = aint[j6] | 0xFF000000;
                  axxxx++;
                  a.spr_u201D_[i6] = i5;
               }

               axxx++;
               i2 += axx / 4;
            }
         } else {
            for (int l3 = i2 = 0; l3 < a.spr_u201D_.length; l3 = i2) {
               int k4 = i2;
               int j5 = a.spr_u201D_[i2] | 0xFF000000;
               i2++;
               a.spr_u201D_[k4] = j5;
            }
         }
      } else if (axx > 0) {
         int j2 = 0;
         int k2 = 0;

         int l2;
         for (int i4 = l2 = 0; i4 < a.spr_u2031_; i4 = l2) {
            int i3;
            for (int j4 = i3 = 0; j4 < a.spr_u2026_; j4 = i3) {
               int l4 = k2;
               int l5 = j2++;
               k2++;
               int k5 = aint[l5];
               i3++;
               a.spr_u201D_[l4] = k5;
            }

            l2++;
            j2 += axx / 4;
         }
      }

      return a;
   }

   private sprizaa() {
      super((com.spire.presentation.packages.sprkraa)(null));
   }

   public sprizaa(com.spire.presentation.packages.sprkraa arg0) {
      this();
   }
}
