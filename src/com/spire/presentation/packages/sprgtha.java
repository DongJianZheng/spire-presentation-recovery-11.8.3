package com.spire.presentation.packages;

public final class sprgtha extends sprcpha {
   public sprgtha(int[] aint) {
      super(aint);
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int[] aint = this.spr_u2031_;
      int j = this.spr_u2031_.length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         if (i + k >= sprmuha.spr_u00A7_) {
            sprmuha.spr_u2022_ = true;
            return false;
         }

         if (aint[k] != charsequence.charAt(i + k)) {
            return false;
         }
      }

      return ((sprboha)this).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + j, charsequence);
   }
}
