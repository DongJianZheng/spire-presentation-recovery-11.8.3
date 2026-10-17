package com.spire.presentation.packages;

public class sprdsha extends sprboha {
   public int spr_u2031_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00AE_[this.spr_u2031_];
      int k = sprmuha.spr_u00AE_[this.spr_u2031_ + 1] - j;
      if (j < 0) {
         return false;
      }

      if (i + k > sprmuha.spr_u00A7_) {
         sprmuha.spr_u2022_ = true;
         return false;
      }

      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         if (charsequence.charAt(i + l) != charsequence.charAt(j + l)) {
            return false;
         }
      }

      return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + k, charsequence);
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      sprtlha.spr_u203C_ = false;
      return super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
   }

   public sprdsha(int i) {
      this.spr_u2031_ = i + i;
   }
}
