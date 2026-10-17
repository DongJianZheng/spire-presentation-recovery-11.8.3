package com.spire.presentation.packages;

public class sprjkha extends sprboha {
   public int spr_u2031_;

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      sprtlha.spr_u203C_ = false;
      sprtlha.spr_u201D_ = false;
      return false;
   }

   public sprjkha(sprboha sprboha) {
      super.spr_u2031_ = sprboha;
      sprtlha sprtlha = new sprtlha();
      super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      this.spr_u2031_ = sprtlha.spr_u2031_;
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      if (i > sprmuha.spr_u00A7_ - this.spr_u2031_) {
         sprmuha.spr_u2022_ = true;
         return false;
      }

      boolean flag = false;
      int j = sprmuha.spr_u00A7_ - this.spr_u2031_;
      int k = i;

      while (true) {
         if (k > j) {
            
            break;
         }

         if (flag = super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            
            break;
         }

         if (i == j) {
            sprmuha.spr_u2022_ = true;
         }

         k = ++i;
      }

      if (flag) {
         sprmuha.spr_u203C_ = i;
         sprmuha.spr_u00AE_[0] = sprmuha.spr_u203C_;
         sprmuha.spr_u00AE_[1] = sprmuha.spr_u2122_;
      }

      return flag;
   }
}
