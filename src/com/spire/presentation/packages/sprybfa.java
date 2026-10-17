package com.spire.presentation.packages;

public class sprybfa extends sprojfa {
   private byte spr_u2031_;

      public sprybfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, int arg8) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6), (com.spire.presentation.packages.sprvna)(arg7), (int)(arg8));
      return;
   }


   @Override
   public void spr_u2535__u201C__uFEFF__u2014_/* $VF was: spr┵“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1, int k1) {
      int l1;
      for (int j4 = l1 = 0; j4 < l; j4 = ++l1) {
         int i2 = i + this.spr_u00A9_ * l1;
         int j2 = l1 * j1 + i1;
         int k2 = k1;
         int l2 = i2;

         int i3;
         for (int i4 = i3 = 0; i4 < k; i4 = i3) {
            int j3 = l2;
            byte b0 = abyte[j3];
            byte b1 = abyte[++j3];
            byte b2 = abyte[++j3];
            int k3 = 0xFF000000 | (b2 & 255) << 16 | (b1 & 255) << 8 | b0 & 255;
            int l3;
            if ((l3 = this.spr_u203C_.spr_u00A9__u2019_/* $VF was: spr©’ */(k3)) > this.spr_u00B6_) {
               l3 = this.spr_u2046_;
            }

            byte b3 = (byte)(l3 << k2);
            this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF | b3 & 0xFF);
            if ((k2 -= this.spr_u2020_) < 0 || i3 + 1 == k) {
               k2 = this.spr_u203B_;
               abyte1[j2++] = this.spr_u2031_;
               this.spr_u2031_ = 0;
            }

            i3++;
            l2 += this.spr_u2019_;
         }
      }
   }
}
