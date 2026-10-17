package com.spire.presentation.packages;

public class sprgdfa extends sprmbfa {
   private byte spr_u2031_;

      public sprgdfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprvna arg3, com.spire.presentation.packages.sprkmfa arg4, com.spire.presentation.packages.sprcrfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, com.spire.presentation.packages.sprkmfa arg8, int arg9, com.spire.presentation.packages.sprwaa arg10, int arg11) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg5)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprvna)(arg3), (com.spire.presentation.packages.sprkmfa)(arg4), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (int)(arg6), (com.spire.presentation.packages.sprvna)(arg7), (com.spire.presentation.packages.sprkmfa)(arg8), (int)(arg9), (com.spire.presentation.packages.sprwaa)(arg10), (int)(arg11));
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = k * this.spr_u2018_;
      int l1 = (j + k1 - 1) / 8;
      int i2 = j / 8;
      int j2 = l1 - i2 + 1;
      int k2;
      int l2 = (k2 = this.spr_u2018_ / this.spr_u2020_) * 8;
      int i3 = 8 / k2;
      int j3 = j % l2 / 8;
      int k3 = (((sprshfa)this).spr_u00B6_.spr_u2109__u2513_/* $VF was: spr℉┓ */() * this.spr_u2018_ - 1) / 8;
      boolean flag = l1 == k3;

      int l3;
      for (int j5 = l3 = 0; j5 < l; j5 = ++l3) {
         int i4 = i + this.spr_u00A9_ * l3;
         int j4 = l3 * j1 + i1;
         int k4 = j3;

         int l4;
         for (int i5 = l4 = 0; i5 < j2; i5 = ++l4) {
            byte b0 = abyte[i4];
            i4++;
            byte b1 = (byte)((this.spr_u2019_[b0 & 0xFF] & 255) >> i3 * k4);
            int k5 = this.spr_u2031_ & 255;
            int l5 = b1 & 255;
            k4++;
            this.spr_u2031_ = (byte)(k5 | l5);
            if (k4 == k2) {
               k4 = 0;
               abyte1[j4++] = this.spr_u2031_;
               this.spr_u2031_ = 0;
            }
         }

         if (flag && k4 > 0) {
            abyte1[j4] = this.spr_u2031_;
            this.spr_u2031_ = 0;
         }
      }
   }
}
