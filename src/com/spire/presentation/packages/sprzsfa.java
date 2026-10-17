package com.spire.presentation.packages;

public class sprzsfa extends sprohfa {
   private static final int spr_u00A7_ = 31;

      public sprzsfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6), (com.spire.presentation.packages.sprvna)(arg7));
      return;
   }


   @Override
   public byte[][] spr_u251F__u201C__uFEFF__u2014_/* $VF was: spr┟“﻿— */(int[] aint) {
      byte[][] abyte2 = new byte[256][];
      int k3 = 1;
      byte[][] abyte = abyte2;
      int i = this.spr_u2019_ * this.spr_u00B6_;

      int j;
      for (int k2 = j = 0; k2 < 256; k2 = ++j) {
         byte[] abyte4 = new byte[i];
         boolean flag = true;
         abyte[j] = abyte4;
         int k = 0;

         int l;
         for (int l2 = l = 0; l2 < this.spr_u00B6_; l2 = l) {
            int i1 = j >> 8 - (l + 1) * this.spr_u2018_ & this.spr_u201D_;
            int j1;
            int k1 = (j1 = aint[i1]) >> 16 & 0xFF;
            int l1 = j1 >> 8 & 0xFF;
            int i2 = j1 & 0xFF;
            int j2 = 31 & (int)(i2 / 8.225806451612904 + 0.5)
               | (31 & (int)(l1 / 8.225806451612904 + 0.5)) << 5
               | (31 & (int)(k1 / 8.225806451612904 + 0.5)) << 10;
            byte[] abyte3 = abyte[j];
            k3 = k;
            int j3 = j2 & 0xFF;
            k++;
            abyte3[k3] = (byte)j3;
            byte[] abyte1 = abyte[j];
            int i3 = k;
            k3 = j2 & 0xFF00;
            k++;
            byte b0 = (byte)(k3 >> 8);
            l++;
            abyte1[i3] = b0;
         }
      }

      return abyte;
   }
}
