package com.spire.presentation.packages;

public class sprvrea extends sprloea {
   private final int[][] spr_u2031_;

   public sprvrea(int i, int j, int k, int[][] aint, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = aint;
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int j1 = l = 0; j1 < k; j1 = ++l) {
         int i1 = abyte[i] & 255 | (abyte[i + 1] & 255) << 8;
         int[] aint2 = this.spr_u2031_[i1 & 65535];
         int object = aint1[0]++;
         int k1 = aint2[0];
         i += 2;
         aint[object] = k1;
      }
   }
}
