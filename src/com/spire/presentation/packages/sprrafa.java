package com.spire.presentation.packages;

public class sprrafa extends sprojfa {
   private byte spr_u2031_;

   @Override
   public void spr_u2535__u201C__uFEFF__u2014_/* $VF was: spr┵“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1, int k1) {
      int l1;
      for (int i5 = l1 = 0; i5 < l; i5 = ++l1) {
         int i2 = i + this.spr_u00A9_ * l1;
         int j2 = l1 * j1 + i1;
         int k2 = k1;

         int l2;
         for (int l4 = l2 = 0; l4 < k; l4 = ++l2) {
            int i3 = l2 * this.spr_u2019_;
            int j3 = abyte[i2 + i3] & 255 | (abyte[i2 + i3 + 1] & 255) << 8;
            int k3 = (int)(8.225806451612904 * ((j3 & 31744) >> 10) + 0.5);
            int l3 = (int)(8.225806451612904 * ((j3 & 992) >> 5) + 0.5);
            int i4 = (int)(8.225806451612904 * (j3 & 31) + 0.5);
            int j4 = 0xFF000000 | k3 << 16 | l3 << 8 | i4;
            int k4;
            if ((k4 = this.spr_u203C_.spr_u00A9__u2019_/* $VF was: spr©’ */(j4)) > this.spr_u00B6_) {
               k4 = this.spr_u2046_;
            }

            byte b0 = (byte)(k4 << k2);
            this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF | b0 & 0xFF);
            if ((k2 -= this.spr_u2020_) < 0 || l2 + 1 == k) {
               k2 = this.spr_u203B_;
               abyte1[j2++] = this.spr_u2031_;
               this.spr_u2031_ = 0;
            }
         }
      }
   }

      public sprrafa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, int arg8) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6), (com.spire.presentation.packages.sprvna)(arg7), (int)(arg8));
      return;
   }

}
