package com.spire.presentation.packages;

public class sprtxea extends sprloea {
   public final int spr_u2031_;

   public sprtxea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = i / 8;
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int l2 = l = 0; l2 < k; l2 = l) {
         byte b0;
         if ((b0 = abyte[i + 4]) == 0) {
            aint[aint1[0]++] = 0;
            l2 = i;
         } else {
            double d0 = 255.0 / (b0 & 0xFF);
            int i1 = abyte[i] & 255;
            int j1 = abyte[i + 1] & 255;
            int k1 = abyte[i + 2] & 255;
            int l1 = abyte[i + 3] & 255;
            int i2 = (int)(d0 * 255.0 * (1.0 - i1 / 255.0) * (1.0 - l1 / 255.0));
            int j2 = (int)(d0 * 255.0 * (1.0 - j1 / 255.0) * (1.0 - l1 / 255.0));
            int k2 = (int)(d0 * 255.0 * (1.0 - k1 / 255.0) * (1.0 - l1 / 255.0));
            if (i2 > 255) {
               i2 = 255;
            }

            if (j2 > 255) {
               j2 = 255;
            }

            if (k2 > 255) {
               k2 = 255;
            }

            aint[aint1[0]++] = (b0 & 255) << 24 | (i2 & 0xFF) << 16 | (j2 & 0xFF) << 8 | k2 & 0xFF;
            l2 = i;
         }

         l++;
         i = l2 + this.spr_u2031_;
      }
   }
}
