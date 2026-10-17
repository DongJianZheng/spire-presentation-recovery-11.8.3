package com.spire.presentation.packages;

public class sprgtea extends sprloea {
   private final int[][] spr_u2031_;

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l = 0;

      while (l < k) {
         int i1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(k - l, (8 - j) / this.spr_u250F__u00A7__uFEFF__u2014_/* $VF was: spr┏§﻿— */());
         int[] aint2 = this.spr_u2031_[abyte[i] & 0xFF];
         int j1 = j / this.spr_u250F__u00A7__uFEFF__u2014_/* $VF was: spr┏§﻿— */();

         int k1;
         for (int l1 = k1 = 0; l1 < i1; l1 = k1) {
            int object = aint1[0]++;
            int i2 = aint2[j1];
            j1++;
            k1++;
            aint[object] = i2;
         }

         l += i1;
         if ((j += i1 * this.spr_u250F__u00A7__uFEFF__u2014_/* $VF was: spr┏§﻿— */()) == 8) {
            i++;
            j = 0;
         }
      }
   }

   public sprgtea(int i, int j, int k, int[][] aint, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = aint;
   }
}
