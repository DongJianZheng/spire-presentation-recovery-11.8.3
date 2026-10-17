package com.spire.presentation.packages;

public class sprdmfa extends sprklfa {
   public sprdmfa(int i, int j) {
      super(i, j);
   }

   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int i = this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */();
      int j = this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */();
      int k = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int l = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int i1 = 0;
      int j1 = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int k1 = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int[] aint1 = this.spr_u2020__u250D_/* $VF was: spr†┍ */();
      byte[] abyte = this.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      int l1;
      if (aint1 != null) {
         int i2;
         for (int l5 = l1 = 0; l5 < l; l5 = ++l1) {
            for (int k4 = i2 = 0; k4 < k; k4 = i2) {
               int j2 = j - (i2 + k1) - 1;
               int k2 = (i - (l1 + j1) - 1) * j;
               int i6 = j2 + k2;
               int j6 = aint[i1];
               i1++;
               i2++;
               aint1[i6] = j6;
            }
         }
      } else if (abyte != null) {
         int i3;
         for (int l4 = l1 = 0; l4 < l; l4 = ++l1) {
            for (l4 = i3 = 0; l4 < k; l4 = i3) {
               int k3 = j - (i3 + k1) - 1;
               int i4 = (i - (l1 + j1) - 1) * j;
               l4 = aint[i1];
               i1++;
               int k5 = k3 + i4;
               i3++;
               sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(l4, abyte, k5 * 4);
            }
         }
      } else {
         int j3;
         for (int i5 = l1 = 0; i5 < l; i5 = ++l1) {
            for (int j5 = j3 = 0; j5 < k; j5 = j3) {
               int l3 = j - (j3 + k1) - 1;
               int j4 = (i - (l1 + j1) - 1) * j;
               int l2 = (l3 + j4) * 4;
               this.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(l2, 0);
               sprvsea sprvsea = this.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */();
               byte[] abyte1 = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(aint[i1]);
               j3++;
               i1++;
               sprvsea.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, 4);
            }
         }
      }
   }
}
