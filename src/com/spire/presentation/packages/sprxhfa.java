package com.spire.presentation.packages;

public class sprxhfa extends sprojfa {
   private byte spr_u2031_;

      public sprxhfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, int arg8) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6), (com.spire.presentation.packages.sprvna)(arg7), (int)(arg8));
      return;
   }


   @Override
   public void spr_u2535__u201C__uFEFF__u2014_/* $VF was: spr┵“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1, int k1) {
      int l1;
      for (int i4 = l1 = 0; i4 < l; i4 = ++l1) {
         int i2 = i + this.spr_u00A9_ * l1;
         int j2 = l1 * j1 + i1;
         int k2 = k1;
         int l2 = i2;

         int i3;
         for (int l3 = i3 = 0; l3 < k; l3 = ++i3) {
            byte b0 = abyte[l2];
            byte b1 = abyte[++l2];
            byte b2 = abyte[++l2];
            l2++;
            int j3 = 0xFF000000 | (b0 & 255) << 16 | (b1 & 255) << 8 | b2 & 255;
            int k3;
            if ((k3 = this.spr_u203C_.spr_u00A9__u2019_/* $VF was: spr©’ */(j3)) > this.spr_u00B6_) {
               k3 = this.spr_u2046_;
            }

            byte b3 = (byte)(k3 << k2);
            this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF | b3 & 0xFF);
            if ((k2 -= this.spr_u2020_) < 0 || i3 + 1 == k) {
               k2 = this.spr_u203B_;
               abyte1[j2++] = this.spr_u2031_;
               this.spr_u2031_ = 0;
            }
         }
      }
   }
}
