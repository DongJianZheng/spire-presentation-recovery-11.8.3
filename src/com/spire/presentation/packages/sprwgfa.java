package com.spire.presentation.packages;

public class sprwgfa extends sprshfa {
   private static final int spr_u201D_ = 2;

      public sprwgfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int i3 = k1 = 0; i3 < l; i3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;
         byte b0 = 0;

         int j2;
         for (int l2 = j2 = 0; l2 < k; l2 = ++j2) {
            int k2 = abyte[l1 + b0] & 255 | (abyte[l1 + b0 + 1] & 255) << 8;
            byte b1 = (byte)(8.225806451612904 * ((k2 & 31744) >> 10) + 0.5);
            byte b2 = (byte)(8.225806451612904 * ((k2 & 992) >> 5) + 0.5);
            byte b3 = (byte)(8.225806451612904 * (k2 & 31) + 0.5);
            abyte1[i2++] = (byte)(0.2126 * (b1 & 0xFF) + 0.7152 * (b2 & 0xFF) + 0.0722 * (b3 & 0xFF));
            int j3 = i2++;
            b0 += 2;
            abyte1[j3] = -1;
         }
      }
   }
}
