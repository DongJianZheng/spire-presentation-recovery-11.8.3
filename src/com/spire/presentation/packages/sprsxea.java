package com.spire.presentation.packages;

public class sprsxea extends sprloea {
   private final sprkoa spr_u2031_;

   public sprsxea(int i, int j, int k, sprcrfa sprcrfa, sprkoa sprkoa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = sprkoa;
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      this.spr_u2031_.spr_u2522__u2018_/* $VF was: spr┢‘ */(abyte, i, j, k);
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int[] aint3 = new int[1];
         int j1 = 1;
         aint3[0] = i;
         int[] aint2 = aint3;
         byte[] abyte1 = this.spr_u2031_.spr_u2013__u2019_/* $VF was: spr–’ */(abyte, aint2);
         i = aint2[0];
         byte b0 = abyte1[0];
         byte b1 = abyte1[1];
         byte b2 = abyte1[2];
         byte b3 = abyte1[3];
         byte b4 = (byte)(255.0 * (1.0 - (b0 & 0xFF) / 255.0) * (1.0 - (b3 & 0xFF) / 255.0));
         byte b5 = (byte)(255.0 * (1.0 - (b1 & 0xFF) / 255.0) * (1.0 - (b3 & 0xFF) / 255.0));
         byte b6 = (byte)(255.0 * (1.0 - (b2 & 0xFF) / 255.0) * (1.0 - (b3 & 0xFF) / 255.0));
         int object = aint1[0]++;
         j1 = 0xFF000000 | (b4 & 255) << 16 | (b5 & 255) << 8 | b6 & 255;
         l++;
         aint[object] = j1;
      }
   }

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
   }
}
