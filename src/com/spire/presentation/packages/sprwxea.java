package com.spire.presentation.packages;

public class sprwxea extends sprhsea {
   private final int spr_u203C_;

   public sprwxea(int i, int j, int k, int l, int i1) {
      super(i, j, k, i1);
      this.spr_u203C_ = l;
   }

   @Override
   public void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j) {
      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int l;
         i1 = l = aint[i];
         i++;
         byte b0 = (byte)(i1 >> 24);
         byte b1 = (byte)(l >> 16 & 0xFF);
         byte b2 = (byte)(l >> 8 & 0xFF);
         byte b3 = (byte)(l & 0xFF);
         ((sprhsea)this).spr_u203C_[this.spr_u201D_] = b1;
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 1] = b2;
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 2] = b3;
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 3] = b0;
         k++;
         this.spr_u201D_ = this.spr_u201D_ + this.spr_u203C_;
      }
   }
}
