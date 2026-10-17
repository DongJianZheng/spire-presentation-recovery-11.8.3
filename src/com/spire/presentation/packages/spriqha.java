package com.spire.presentation.packages;

public final class spriqha extends sprboha {
   public int spr_u201D_;
   public int spr_u2031_;

   public spriqha(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j + j;
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j;
      if ((j = sprmuha.spr_u00B6_[this.spr_u2031_]) >= 0) {
         int k = sprmuha.spr_u00AE_[this.spr_u201D_];
         int l = sprmuha.spr_u00AE_[this.spr_u201D_ + 1];
         sprmuha.spr_u00AE_[this.spr_u201D_] = j;
         sprmuha.spr_u00AE_[this.spr_u201D_ + 1] = i;
         if (super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            return true;
         }

         sprmuha.spr_u00AE_[this.spr_u201D_] = k;
         sprmuha.spr_u00AE_[this.spr_u201D_ + 1] = l;
         return false;
      } else {
         sprmuha.spr_u2122_ = i;
         return true;
      }
   }
}
