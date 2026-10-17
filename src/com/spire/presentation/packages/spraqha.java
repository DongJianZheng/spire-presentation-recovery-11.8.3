package com.spire.presentation.packages;

public final class spraqha extends sprboha {
   public boolean spr_u2031_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00A9_ ? sprmuha.spr_u00A7_ : sprmuha.spr_u2120__u25A1_/* $VF was: spr℠□ */();
      if (!this.spr_u2031_) {
         if (i < j - 2) {
            return false;
         }

         if (i == j - 2) {
            if (charsequence.charAt(i) != '\r') {
               return false;
            }

            if (charsequence.charAt(i + 1) != '\n') {
               return false;
            }
         }
      }

      if (i < j) {
         char c0;
         if ((c0 = charsequence.charAt(i)) == '\n') {
            if (i > 0 && charsequence.charAt(i - 1) == '\r') {
               return false;
            }

            if (this.spr_u2031_) {
               return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
            }
         } else {
            if (c0 != '\r' && c0 != 133 && (c0 | 1) != 8233) {
               return false;
            }

            if (this.spr_u2031_) {
               return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
            }
         }
      }

      sprmuha.spr_u201D_ = sprmuha.spr_u2022_ = true;
      return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   public spraqha(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      return sprtlha.spr_u201D_;
   }
}
