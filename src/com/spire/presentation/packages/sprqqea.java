package com.spire.presentation.packages;

public class sprqqea extends sprloea {
   private final sprkoa spr_u2031_;

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i2 = l = 0; i2 < k; i2 = l) {
         int[] aint3 = new int[1];
         int j2 = 1;
         aint3[0] = i;
         int[] aint2 = aint3;
         byte[] abyte1 = this.spr_u2031_.spr_u2013__u2019_/* $VF was: spr–’ */(abyte, aint2);
         i = aint2[0];
         int i1 = abyte1[3] & 255;
         int j1 = abyte1[0] & 255;
         int k1 = abyte1[1] & 255;
         int l1 = abyte1[2] & 255;
         int object = aint1[0]++;
         j2 = i1 << 24 | j1 << 16 | k1 << 8 | l1;
         l++;
         aint[object] = j2;
      }
   }

   public sprqqea(int i, int j, int k, sprcrfa sprcrfa, sprkoa sprkoa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = sprkoa;
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      this.spr_u2031_.spr_u2522__u2018_/* $VF was: spr┢‘ */(abyte, i, j, k);
   }

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
   }
}
