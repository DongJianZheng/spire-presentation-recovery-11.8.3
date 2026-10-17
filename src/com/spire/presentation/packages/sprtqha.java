package com.spire.presentation.packages;

public final class sprtqha extends sprboha {
   public sprboha spr_u201D_;
   public int spr_u2031_;

   public sprtqha(sprboha sprboha, int i) {
      this.spr_u201D_ = sprboha;
      this.spr_u2031_ = i;
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      if (this.spr_u2031_ != 3) {
         int i = sprtlha.spr_u2031_;
         this.spr_u201D_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
         sprtlha.spr_u2031_ = i;
         sprtlha.spr_u201D_ = false;
         return super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      } else {
         this.spr_u201D_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
         return super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      }
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      switch (this.spr_u2031_) {
         case 0:

            return this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)
                  && super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, sprmuha.spr_u2122_, charsequence)
               || super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
         case 1:
            if (!super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)
               && (
                  !this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)
                     || !super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, sprmuha.spr_u2122_, charsequence)
               )) {
               return false;
            }

            return true;
         case 2:
            if (this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
               i = sprmuha.spr_u2122_;
            }

            return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
         default:
            return this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)
               && super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, sprmuha.spr_u2122_, charsequence);
      }
   }
}
