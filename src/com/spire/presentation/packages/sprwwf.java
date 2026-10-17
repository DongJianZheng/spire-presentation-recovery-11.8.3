package com.spire.presentation.packages;

public class sprwwf extends sprixf {
   public sprwwf(int i, int j) {
      super(i, j);
   }

   @Override
   public short[] spr_u00AE__u2247_/* $VF was: spr®≇ */(byte[] abyte) {
      short[] ashort1 = new short[this.spr_u2031_ * this.spr_u2031_];
      short short1 = 1;
      short[] ashort = ashort1;
      byte[] abyte3 = new byte[16];
      short1 = 1;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[16];
      short1 = 1;
      byte[] abyte2 = abyte3;
      sprael sprael = new sprael();
      int k = 0;
      boolean flag = true;
      sprael.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprtpk(abyte));

      for (int i = 0; k < this.spr_u2031_; k = ++i) {
         sprpxe.spr_u2514__u222C_/* $VF was: spr└∬ */((short)i, abyte1, 0);

         byte b0;
         for (byte b1 = b0 = 0; b1 < this.spr_u2031_; b1 = b0) {
            sprpxe.spr_u2514__u222C_/* $VF was: spr└∬ */(b0, abyte1, 2);
            sprael.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte2, 0);
            int j = 0;

            for (int l = j; l < 8; l = j) {
               int i1 = i * this.spr_u2031_ + b0 + j;
               short1 = (short)(sprpxe.spr_u253B__u222C_/* $VF was: spr┻∬ */(abyte2, 2 * j) & this.spr_u201D_ - 1);
               j++;
               ashort[i1] = short1;
            }

            b0 += 8;
         }
      }

      return ashort;
   }
}
