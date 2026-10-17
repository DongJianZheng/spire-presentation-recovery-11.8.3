package com.spire.presentation.packages;

public class sprxyea extends sprfqea {
   @Override
   public void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j) {
      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int l;
         i1 = l = aint[i];
         i++;
         byte b0 = (byte)(i1 >> 16 & 0xFF);
         byte b1 = (byte)(l >> 8 & 0xFF);
         byte b2;
         byte b3 = b2 = (byte)(l & 0xFF);
         ((sprhsea)this).spr_u203C_[this.spr_u201D_] = (byte)((b0 & 255) - (this.spr_u2031_ & 255));
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 1] = (byte)((b1 & 255) - (this.spr_u203C_ & 255));
         ((sprhsea)this).spr_u203C_[this.spr_u201D_ + 2] = (byte)((b2 & 255) - (this.spr_u2026_ & 255));
         this.spr_u201D_ += 3;
         k++;
         this.spr_u2031_ = b0;
         this.spr_u203C_ = b1;
         this.spr_u2026_ = b3;
      }

      this.spr_u2517__u2122__uFEFF__u2014_/* $VF was: spr┗™﻿— */(j);
   }

   public sprxyea(int i, int j) {
      super(i, j, 24);
   }
}
