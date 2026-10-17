package com.spire.presentation.packages;

public class sprzxea extends sprhsea {
   private final sprvna spr_u2031_;

   public sprzxea(int i, int j, int k, sprvna sprvna) {
      super(i, j, k, 1);
      if (sprvna == null) {
         throw new sprkyja(sprffea.spr_u2156__u201C_/* $VF was: spr⅖“ */("HMTILX]"));
      }

      this.spr_u2031_ = sprvna;
   }

   @Override
   public void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j) {
      while (j > 0) {
         int k = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u201C_ + 1, j);
         byte b0 = this.spr_u203C_[this.spr_u201D_];

         int l;
         for (int j1 = l = 0; j1 < k; j1 = l) {
            int i1 = this.spr_u2031_.spr_u00A9__u2019_/* $VF was: spr©’ */(aint[i]);
            i++;
            byte b1 = (byte)(1 << this.spr_u201C_);
            sprzxea sprzxea;
            if (i1 == 1) {
               b0 = (byte)(b0 & 0xFF | b1 & 0xFF);
               sprzxea = this;
            } else {
               b0 = (byte)(b0 & 0xFF & (byte)(~(b1 & 255)) & 0xFF);
               sprzxea = this;
            }

            l++;
            sprzxea.spr_u201C_--;
         }

         this.spr_u203C_[this.spr_u201D_] = b0;
         j -= k;
         if (this.spr_u201C_ < 0) {
            this.spr_u201C_ = 7;
            this.spr_u201D_++;
         }
      }
   }
}
