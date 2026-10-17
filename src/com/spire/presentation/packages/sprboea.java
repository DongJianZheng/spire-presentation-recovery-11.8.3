package com.spire.presentation.packages;

public class sprboea extends sprhsea {
   private final sprvna spr_u2031_;

   @Override
   public void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j) {
      while (j > 0) {
         int k = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */((this.spr_u201C_ + 1) / 4, j);
         byte b0 = this.spr_u203C_[this.spr_u201D_];

         int l;
         for (int k1 = l = 0; k1 < k; k1 = l) {
            int i1 = this.spr_u2031_.spr_u00A9__u2019_/* $VF was: spr©’ */(aint[i]);
            i++;
            int j1 = this.spr_u201C_ - 3;
            b0 = (byte)((byte)(b0 & 0xFF & (byte)(~(15 << j1)) & 0xFF) & 0xFF | (byte)(i1 << j1) & 0xFF);
            l++;
            this.spr_u201C_ -= 4;
         }

         this.spr_u203C_[this.spr_u201D_] = b0;
         j -= k;
         if (this.spr_u201C_ < 0) {
            this.spr_u201C_ = 7;
            this.spr_u201D_++;
         }
      }
   }

   public sprboea(int i, int j, int k, sprvna sprvna) {
      super(i, j, k, 4);
      if (sprvna == null) {
         throw new sprkyja(sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\fV\bN\u0019_"));
      }

      this.spr_u2031_ = sprvna;
   }
}
