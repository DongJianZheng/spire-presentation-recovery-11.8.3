package com.spire.presentation.packages;

public final class sprenha extends sprboha {
   public boolean spr_u2031_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00A9_ ? sprmuha.spr_u00A7_ : sprmuha.spr_u2120__u25A1_/* $VF was: spr℠□ */();
      if (i < j) {
         if (charsequence.charAt(i) != '\n') {
            return false;
         }

         if (!this.spr_u2031_ && i != j - 1) {
            return false;
         }

         if (this.spr_u2031_) {
            return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
         }
      }

      sprmuha.spr_u201D_ = sprmuha.spr_u2022_ = true;
      return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      return sprtlha.spr_u201D_;
   }

   public sprenha(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }
}
