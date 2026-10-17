package com.spire.presentation.packages;

public class sprtmfa extends sprklfa {
   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int i = this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */();
      int j = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int k = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int l = 0;
      int i1 = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int j1 = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int[] aint1 = this.spr_u2020__u250D_/* $VF was: spr†┍ */();
      byte[] abyte = this.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      int k1;
      if (aint1 != null) {
         for (int k5 = k1 = 0; k5 < k; k5 = ++k1) {
            int l1 = k1 + i1;

            int i2;
            for (int j4 = i2 = 0; j4 < j; j4 = i2) {
               int j2 = (i2 + j1) * i;
               int l5 = l1 + j2;
               int i6 = aint[l];
               l++;
               i2++;
               aint1[l5] = i6;
            }
         }
      } else if (abyte != null) {
         for (int k4 = k1 = 0; k4 < k; k4 = ++k1) {
            int l2 = k1 + i1;

            int j3;
            for (k4 = j3 = 0; k4 < j; k4 = j3) {
               int l3 = (j3 + j1) * i;
               k4 = aint[l];
               l++;
               int j5 = l2 + l3;
               j3++;
               sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(k4, abyte, j5 * 4);
            }
         }
      } else {
         for (int l4 = k1 = 0; l4 < k; l4 = ++k1) {
            int i3 = k1 + i1;

            int k3;
            for (int i5 = k3 = 0; i5 < j; i5 = k3) {
               int i4 = (k3 + j1) * i;
               int k2 = (i3 + i4) * 4;
               this.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(k2, 0);
               sprvsea sprvsea = this.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */();
               byte[] abyte1 = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(aint[l]);
               k3++;
               l++;
               sprvsea.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, 4);
            }
         }
      }
   }

   public sprtmfa(int i, int j) {
      super(i, j);
   }
}
