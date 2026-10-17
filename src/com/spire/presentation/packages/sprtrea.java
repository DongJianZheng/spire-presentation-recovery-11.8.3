package com.spire.presentation.packages;

public class sprtrea extends sprloea {
   public final int spr_u2031_;

   public sprtrea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa);
      this.spr_u2031_ = i / 8;
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i2 = l = 0; i2 < k; i2 = l) {
         int i1;
         for (int k1 = i1 = 0; k1 < this.spr_u2031_; k1 = i1) {
            int j1 = 24 - 8 * i1;
            int j2 = aint1[0];
            int k2 = aint[aint1[0]];
            int l2 = abyte[i] & 255;
            i++;
            k2 |= l2 << j1;
            i1++;
            aint[j2] = k2;
         }

         int l1 = aint1[0] + 1;
         l++;
         aint1[0] = l1;
      }
   }
}
