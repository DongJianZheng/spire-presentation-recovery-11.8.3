package com.spire.presentation.packages;

public class sprftea extends sprloea {
   public final int spr_u2031_;

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         aint[aint1[0]++] = (abyte[i + 3] & 255) << 24 | (abyte[i] & 255) << 16 | (abyte[i + 1] & 255) << 8 | abyte[i + 2] & 255;
         l++;
         i += this.spr_u2031_;
      }
   }

   public sprftea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = i / 8;
   }
}
