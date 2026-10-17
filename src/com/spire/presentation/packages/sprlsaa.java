package com.spire.presentation.packages;

public class sprlsaa extends sprgzaa {
   @Override
   public sprvkja spr_u2536__u25A2_/* $VF was: spr┶▢ */(sprzsaa sprzsaa) {
      int a = sprzsaa.spr_u2026_;
      int ax = sprzsaa.spr_u2031_;
      sprzsaa.spr_u2504__u25A2_/* $VF was: spr┄▢ */();
      sprvkja sprvkja = new sprvkja(a, ax, sprzsaa.spr_u2446__u25A2_/* $VF was: spr⑆▢ */() ? 925707 : 139273);
      int k = 0;
      int axx;
      if (sprzsaa.spr_u2446__u25A2_/* $VF was: spr⑆▢ */()) {
         int axxx;
         for (int k3 = axx = 0; k3 < ax; k3 = ++axx) {
            for (int i2 = axxx = 0; i2 < a; i2 = axxx) {
               int axxxx = sprzsaa.spr_u201D_[k];
               int l3 = axxx;
               k++;
               int i4 = axxxx >> 24 & 0xFF;
               int j4 = axxxx >> 16 & 0xFF;
               int k4 = axxxx >> 8 & 0xFF;
               axxx++;
               sprvkja.spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(l3, axx, sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(i4, j4, k4, axxxx & 0xFF));
            }
         }
      } else {
         int k1;
         for (int j2 = axx = 0; j2 < ax; j2 = ++axx) {
            for (int k2 = k1 = 0; k2 < a; k2 = k1) {
               int l1 = sprzsaa.spr_u201D_[k];
               int l2 = k1;
               k++;
               int i3 = l1 >> 16 & 0xFF;
               int j3 = l1 >> 8 & 0xFF;
               k1++;
               sprvkja.spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(l2, axx, sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(i3, j3, l1 & 0xFF));
            }
         }
      }

      return sprvkja;
   }

   @Override
   public sprzsaa spr_u2243__u25A2_/* $VF was: spr≃▢ */(sprvkja sprvkja) {
      int a = sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int j = sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      sprzsaa ax = new sprzsaa(a, j);
      boolean axx;
      if (!(axx = sprvkja.spr_u2102__u233A__uFEFF__u2014_/* $VF was: sprℂ⌺﻿— */(sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */()))) {
         ax.spr_u253C__u25A2_/* $VF was: spr┼▢ */();
      }

      int k = 0;
      int axxx;
      if (axx) {
         int axxxx;
         for (int l2 = axxx = 0; l2 < j; l2 = ++axxx) {
            for (int k1 = axxxx = 0; k1 < a; k1 = axxxx) {
               sprmqja sprmqja = sprvkja.spr_u2156__u251A_/* $VF was: spr⅖┚ */(axxxx, axxx);
               int[] aint = ax.spr_u201D_;
               int i3 = k;
               int j3 = sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */();
               k++;
               j3 = (j3 << 24)
                  + (sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() << 16)
                  + (sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() << 8)
                  + sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
               axxxx++;
               aint[i3] = j3;
            }
         }
      } else {
         int j1;
         for (int l1 = axxx = 0; l1 < j; l1 = ++axxx) {
            for (int i2 = j1 = 0; i2 < a; i2 = j1) {
               sprmqja sprmqja = sprvkja.spr_u2156__u251A_/* $VF was: spr⅖┚ */(j1, axxx);
               int[] aint1 = ax.spr_u201D_;
               int j2 = k;
               int k3 = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
               k++;
               int k2 = -16777216 + (k3 << 16) + (sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() << 8) + sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
               j1++;
               aint1[j2] = k2;
            }
         }
      }

      return ax;
   }

   private sprlsaa() {
      super((com.spire.presentation.packages.sprkraa)(null));
   }

   public sprlsaa(com.spire.presentation.packages.sprkraa arg0) {
      this();
   }
}
