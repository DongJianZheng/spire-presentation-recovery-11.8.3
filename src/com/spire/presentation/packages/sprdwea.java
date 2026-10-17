package com.spire.presentation.packages;

public class sprdwea extends sprhsea {
   private final sprvna spr_u2031_;

   public sprdwea(int i, int j, int k, sprvna sprvna) {
      super(i, j, k, 8);
      if (sprvna == null) {
         throw new sprkyja(sprimz.spr_u2156__u201C_/* $VF was: spr⅖“ */("jgvcnr\u007f"));
      }

      this.spr_u2031_ = sprvna;
   }

   @Override
   public void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = (byte)this.spr_u2031_.spr_u00A9__u2019_/* $VF was: spr©’ */(aint[i]);
         i++;
         byte b0 = (byte)i1;
         byte[] abyte = this.spr_u203C_;
         i1 = this.spr_u201D_++;
         k++;
         abyte[i1] = b0;
      }
   }
}
