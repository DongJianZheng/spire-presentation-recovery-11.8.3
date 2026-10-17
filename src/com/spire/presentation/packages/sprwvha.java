package com.spire.presentation.packages;

public final class sprwvha extends sprsvha {
   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      if (i > sprmuha.spr_u00B6_[this.spr_u2026_]) {
         int j;
         if ((j = sprmuha.spr_u00B6_[this.spr_u203C_]) < this.spr_u2018_) {
            sprmuha.spr_u00B6_[this.spr_u203C_] = j + 1;
            boolean flag1;
            if (!(flag1 = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence))) {
               sprmuha.spr_u00B6_[this.spr_u203C_] = j;
            }

            return flag1;
         } else {
            if (this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
               return true;
            }

            if (j < this.spr_u2020_) {
               sprmuha.spr_u00B6_[this.spr_u203C_] = j + 1;
               boolean flag;
               if (!(flag = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence))) {
                  sprmuha.spr_u00B6_[this.spr_u203C_] = j;
               }

               return flag;
            } else {
               return false;
            }
         }
      } else {
         return this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
      }
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      sprtlha.spr_u203C_ = false;
      sprtlha.spr_u201D_ = false;
      return false;
   }

   public sprwvha(int i, int j) {
      super(i, j);
   }

   @Override
   public boolean spr_u2026__u21C6__uFEFF__u2014_/* $VF was: spr…⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00B6_[this.spr_u203C_];
      boolean flag = false;
      sprmuha sprmuhax;
      if (0 < this.spr_u2018_) {
         sprmuha.spr_u00B6_[this.spr_u203C_] = 1;
         sprmuhax = sprmuha;
         flag = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
      } else if (this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
         flag = true;
         sprmuhax = sprmuha;
      } else {
         if (0 < this.spr_u2020_) {
            sprmuha.spr_u00B6_[this.spr_u203C_] = 1;
            flag = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
         }

         sprmuhax = sprmuha;
      }

      sprmuhax.spr_u00B6_[this.spr_u203C_] = j;
      return flag;
   }
}
