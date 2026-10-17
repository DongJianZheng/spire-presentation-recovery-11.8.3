package com.spire.presentation.packages;

public class sprzqfa extends sprklfa {
   public sprzqfa(int i, int j) {
      super(i, j);
   }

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
         int l1;
         for (int k5 = k1 = 0; k5 < k; k5 = ++k1) {
            for (int j4 = l1 = 0; j4 < j; j4 = l1) {
               int i2 = i - (k1 + i1) - 1;
               int j2 = (l1 + j1) * i;
               int l5 = i2 + j2;
               int i6 = aint[l];
               l++;
               l1++;
               aint1[l5] = i6;
            }
         }
      } else if (abyte != null) {
         int l2;
         for (int k4 = k1 = 0; k4 < k; k4 = ++k1) {
            for (k4 = l2 = 0; k4 < j; k4 = l2) {
               int j3 = i - (k1 + i1) - 1;
               int l3 = (l2 + j1) * i;
               k4 = aint[l];
               l++;
               int j5 = j3 + l3;
               l2++;
               sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(k4, abyte, j5 * 4);
            }
         }
      } else {
         int i3;
         for (int l4 = k1 = 0; l4 < k; l4 = ++k1) {
            for (int i5 = i3 = 0; i5 < j; i5 = i3) {
               int k3 = i - (k1 + i1) - 1;
               int i4 = (i3 + j1) * i;
               int k2 = (k3 + i4) * 4;
               this.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(k2, 0);
               sprvsea sprvsea = this.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */();
               byte[] abyte1 = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(aint[l]);
               i3++;
               l++;
               sprvsea.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, 4);
            }
         }
      }
   }
}
