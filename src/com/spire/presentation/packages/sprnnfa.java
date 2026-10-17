package com.spire.presentation.packages;

public class sprnnfa extends sprohfa {
   @Override
   public byte[][] spr_u251F__u201C__uFEFF__u2014_/* $VF was: spr┟“﻿— */(int[] aint) {
      byte[][] abyte2 = new byte[256][];
      boolean flag = true;
      byte[][] abyte = abyte2;
      int i = this.spr_u2019_ * this.spr_u00B6_;

      int j;
      for (int k1 = j = 0; k1 < 256; k1 = ++j) {
         byte[] abyte3 = new byte[i];
         boolean flag1 = true;
         abyte[j] = abyte3;
         int k = 0;

         int l;
         for (int l1 = l = 0; l1 < this.spr_u00B6_; l1 = l) {
            int i1 = j >> 8 - (l + 1) * this.spr_u2018_ & this.spr_u201D_;
            int j1;
            byte b0 = (byte)((j1 = aint[i1]) >> 16 & 0xFF);
            byte b1 = (byte)(j1 >> 8 & 0xFF);
            byte b2 = (byte)(j1 & 0xFF);
            byte b3 = (byte)(0.2126 * (b0 & 0xFF) + 0.7152 * (b1 & 0xFF) + 0.0722 * (b2 & 0xFF));
            abyte[j][k++] = b3;
            abyte[j][k++] = b3;
            byte[] abyte1 = abyte[j];
            int i2 = k++;
            l++;
            abyte1[i2] = b3;
         }
      }

      return abyte;
   }

      public sprnnfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6), (com.spire.presentation.packages.sprvna)(arg7));
      return;
   }

}
