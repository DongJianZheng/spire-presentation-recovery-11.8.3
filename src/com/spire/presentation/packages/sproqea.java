package com.spire.presentation.packages;

public class sproqea extends sprloea {
   public final int spr_u2031_;

   public sproqea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = i / 8;
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int l1 = l = 0; l1 < k; l1 = l) {
         byte b0;
         if ((b0 = abyte[i + 3]) == 0) {
            aint[aint1[0]++] = 0;
            l1 = i;
         } else {
            double d0 = 255.0 / (b0 & 0xFF);
            int i1 = (int)((abyte[i] & 0xFF) * d0 + 0.5);
            int j1 = (int)((abyte[i + 1] & 0xFF) * d0 + 0.5);
            int k1 = (int)((abyte[i + 2] & 0xFF) * d0 + 0.5);
            if (i1 > 255) {
               i1 = 255;
            }

            if (j1 > 255) {
               j1 = 255;
            }

            if (k1 > 255) {
               k1 = 255;
            }

            aint[aint1[0]++] = (b0 & 255) << 24 | i1 << 16 | j1 << 8 | k1;
            l1 = i;
         }

         l++;
         i = l1 + this.spr_u2031_;
      }
   }
}
