package com.spire.presentation.packages;

public class sprsvha extends sprboha {
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public sprboha spr_u201D_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      if (i > sprmuha.spr_u00B6_[this.spr_u2026_]) {
         int j;
         if ((j = sprmuha.spr_u00B6_[this.spr_u203C_]) < this.spr_u2018_) {
            sprmuha.spr_u00B6_[this.spr_u203C_] = j + 1;
            boolean flag;
            if (!(flag = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence))) {
               sprmuha.spr_u00B6_[this.spr_u203C_] = j;
            }

            return flag;
         }

         if (j < this.spr_u2020_) {
            sprmuha.spr_u00B6_[this.spr_u203C_] = j + 1;
            if (this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
               return true;
            }

            sprmuha.spr_u00B6_[this.spr_u203C_] = j;
            return this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
         }
      }

      return this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   public sprsvha(int i, int j) {
      this.spr_u203C_ = i;
      this.spr_u2026_ = j;
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      sprtlha.spr_u203C_ = false;
      sprtlha.spr_u201D_ = false;
      return false;
   }

   public boolean spr_u2026__u21C6__uFEFF__u2014_/* $VF was: spr…⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00B6_[this.spr_u203C_];
      boolean flag = false;
      sprmuha sprmuhax;
      if (0 < this.spr_u2018_) {
         sprmuha.spr_u00B6_[this.spr_u203C_] = 1;
         sprmuhax = sprmuha;
         flag = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
      } else {
         label17: {
            if (0 < this.spr_u2020_) {
               sprmuha.spr_u00B6_[this.spr_u203C_] = 1;
               if (!(flag = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence))) {
                  sprmuhax = sprmuha;
                  flag = this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
                  break label17;
               }
            } else {
               flag = this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
            }

            sprmuhax = sprmuha;
         }
      }

      sprmuhax.spr_u00B6_[this.spr_u203C_] = j;
      return flag;
   }
}
