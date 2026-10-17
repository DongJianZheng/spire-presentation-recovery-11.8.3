package com.spire.presentation.packages;

public class sprvxha extends sprcpha {
   public sprvxha(int[] aint) {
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

         char c0 = charsequence.charAt(i + k);
         if (aint[k] != c0 && aint[k] != sprzwha.spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(c0)) {
            return false;
         }
      }

      return ((sprboha)this).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + j, charsequence);
   }
}
