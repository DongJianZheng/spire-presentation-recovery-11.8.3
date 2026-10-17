package com.spire.presentation.packages;

public class sprbuea extends sprhsea {
   public sprbuea(int i, int j, int k) {
      super(i, j, k, 24);
   }

   @Override
   public void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j) {
      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int l;
         int j1 = l = aint[i];
         i++;
         byte b0 = (byte)(j1 >> 16 & 0xFF);
         byte b1 = (byte)(l >> 8 & 0xFF);
         byte b2 = (byte)(l & 0xFF);
         this.spr_u203C_[this.spr_u201D_++] = b0;
         this.spr_u203C_[this.spr_u201D_++] = b1;
         byte[] abyte = this.spr_u203C_;
         j1 = this.spr_u201D_++;
         k++;
         abyte[j1] = b2;
      }
   }
}
