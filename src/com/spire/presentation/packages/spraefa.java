package com.spire.presentation.packages;

public class spraefa extends sprshfa {
   private static final int spr_u201D_ = 3;

      public spraefa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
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

         int j2;
         for (int l2 = j2 = 0; l2 < k; l2 = j2) {
            int k2 = j2 * 3 + l1;
            byte b0 = abyte[k2];
            byte b1 = abyte[++k2];
            byte b2 = abyte[++k2];
            abyte1[i2++] = b0;
            abyte1[i2++] = b1;
            abyte1[i2++] = b2;
            int j3 = i2++;
            j2++;
            abyte1[j3] = -1;
         }
      }
   }
}
