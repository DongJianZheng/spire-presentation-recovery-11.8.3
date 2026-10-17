package com.spire.presentation.packages;

public class sprlgfa extends sprshfa {
   private static final int spr_u201D_ = 2;

      public sprlgfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int j3 = k1 = 0; j3 < l; j3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;

         int j2;
         for (int i3 = j2 = 0; i3 < k; i3 = j2) {
            int k2 = j2 * 2;
            int l2 = abyte[l1 + k2] & 255 | (abyte[l1 + k2 + 1] & 255) << 8;
            byte b0 = (byte)(8.225806451612904 * ((l2 & 31744) >> 10) + 0.5);
            byte b1 = (byte)(8.225806451612904 * ((l2 & 992) >> 5) + 0.5);
            byte b2 = (byte)(8.225806451612904 * (l2 & 31) + 0.5);
            abyte1[i2++] = b2;
            abyte1[i2++] = b1;
            abyte1[i2++] = b0;
            int k3 = i2++;
            j2++;
            abyte1[k3] = -1;
         }
      }
   }
}
