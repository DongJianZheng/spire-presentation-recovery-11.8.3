package com.spire.presentation.packages;

public class sprlyea extends sprloea {
   public final int spr_u2031_;

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         byte b0 = (byte)(255.0 * (1.0 - (abyte[i] & 0xFF) / 255.0) * (1.0 - (abyte[i + 3] & 0xFF) / 255.0));
         byte b1 = (byte)(255.0 * (1.0 - (abyte[i + 1] & 0xFF) / 255.0) * (1.0 - (abyte[i + 3] & 0xFF) / 255.0));
         byte b2 = (byte)(255.0 * (1.0 - (abyte[i + 2] & 0xFF) / 255.0) * (1.0 - (abyte[i + 3] & 0xFF) / 255.0));
         aint[aint1[0]++] = 0xFF000000 | (b0 & 255) << 16 | (b1 & 255) << 8 | b2 & 255;
         l++;
         i += this.spr_u2031_;
      }
   }

   public sprlyea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = i / 8;
   }
}
