package com.spire.presentation.packages;

public class sprypea extends sprhsea {
   private final sprvna spr_u2031_;

   @Override
   public void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = k) {
         l = this.spr_u2031_.spr_u00A9__u2019_/* $VF was: spr©’ */(aint[i]);
         i++;
         sprwofa.spr_u253F__u201D__uFEFF__u2014_/* $VF was: spr┿”﻿— */(l & 65535, this.spr_u203C_, this.spr_u201D_);
         k++;
         this.spr_u201D_ += 2;
      }
   }

   public sprypea(int i, int j, int k, sprvna sprvna) {
      super(i, j, k, 16);
      if (sprvna == null) {
         throw new sprkyja(sprnzja.spr_u2156__u201C_/* $VF was: spr⅖“ */("IwUsMb\\"));
      }

      this.spr_u2031_ = sprvna;
   }
}
