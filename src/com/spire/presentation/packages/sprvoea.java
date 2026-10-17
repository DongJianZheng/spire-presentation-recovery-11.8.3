package com.spire.presentation.packages;

public class sprvoea extends sprloea {
   public sprjsea spr_u2031_ = new sprpxea();

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         int i2 = abyte[i] & 255;
         i++;
         double d0 = i2 / 255.0;
         int l1 = abyte[i] & 255;
         i++;
         double d1 = l1 / 255.0;
         int k1 = abyte[i] & 255;
         i++;
         double d2 = k1 / 255.0;
         j1 = abyte[i] & 255;
         i++;
         double d3 = j1 / 255.0;
         double[] adouble2 = new double[4];
         int i1 = 1;
         adouble2[0] = d0;
         adouble2[1] = d1;
         adouble2[2] = d2;
         adouble2[3] = d3;
         double[] adouble = adouble2;
         double[] adouble3 = new double[3];
         i1 = 1;
         double[] adouble1 = adouble3;
         this.spr_u2031_.spr_u201D__u00A7__uFEFF__u2014_/* $VF was: spr”§﻿— */(adouble, adouble1);
         byte b0 = (byte)(adouble1[0] * 255.0);
         byte b1 = (byte)(adouble1[1] * 255.0);
         byte b2 = (byte)(adouble1[2] * 255.0);
         k1 = (int)(aint1[0]++);
         i1 = 0xFF000000 | (b0 & 255) << 16 | (b1 & 255) << 8 | b2 & 255;
         l++;
         aint[k1] = i1;
      }
   }

   public sprvoea(int i, int j, int k, sprcrfa sprcrfa, byte[] abyte) {
      super(i, j, k, sprcrfa);
      this.spr_u2031_.spr_u2155__u2122__uFEFF__u2014_/* $VF was: spr⅕™﻿— */(sprpmfa.spr_u2522__u201C__uFEFF__u2014_/* $VF was: spr┢“﻿— */().spr_u25D1__u250D_/* $VF was: spr◑┍ */());
      this.spr_u2031_.spr_u2155__u2122__uFEFF__u2014_/* $VF was: spr⅕™﻿— */(sprpmfa.spr_u2013__u201C__uFEFF__u2014_/* $VF was: spr–“﻿— */().spr_u25D1__u250D_/* $VF was: spr◑┍ */());
   }
}
