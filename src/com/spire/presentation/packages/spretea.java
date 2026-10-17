package com.spire.presentation.packages;

public class spretea extends sprfqea {
   private final int spr_u203C_;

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
         byte b3;
         byte b4 = b3 = (byte)(l & 0xFF);
         ((sprhsea)this).spr_u203C_[this.spr_u201D_] = (byte)((b1 & 255) - (this.spr_u2031_ & 255));
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 1] = (byte)((b2 & 255) - (this.spr_u203C_ & 255));
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 2] = (byte)((b3 & 255) - (this.spr_u2026_ & 255));
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 3] = (byte)((b0 & 255) - (this.spr_u201D_ & 255));
         this.spr_u201D_ = (byte)(this.spr_u201D_ + this.spr_u203C_);
         this.spr_u201D_ = b0;
         k++;
         this.spr_u2031_ = b1;
         super.spr_u203C_ = b2;
         this.spr_u2026_ = b4;
      }

      this.spr_u2517__u2122__uFEFF__u2014_/* $VF was: spr┗™﻿— */(j);
   }

   public spretea(int i, int j, int k, int l) {
      super(i, j, k);
      this.spr_u203C_ = l;
   }
}
