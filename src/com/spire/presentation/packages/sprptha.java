package com.spire.presentation.packages;

public final class sprptha extends sprboha {
   public sprboha spr_u201D_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      if (this.spr_u201D_ instanceof sprswha) {
         return this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)
            && this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, sprmuha.spr_u2122_, charsequence);
      }

      int j = i;

      while (j <= sprmuha.spr_u00A7_) {
         if (this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence)) {
            return this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, sprmuha.spr_u2122_, charsequence);
         }

         j = i += sprmvha.spr_u2593__u21C6__uFEFF__u2014_/* $VF was: spr▓⇆﻿— */(charsequence, i, 1);
         sprmuha.spr_u203C_++;
      }

      sprmuha.spr_u2022_ = true;
      return false;
   }

   public sprptha(sprboha sprboha) {
      this.spr_u201D_ = sprswha.spr_u2546__u21C7__uFEFF__u2014_/* $VF was: spr╆⇇﻿— */(sprboha);
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      this.spr_u201D_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
      sprtlha.spr_u203C_ = false;
      sprtlha.spr_u201D_ = false;
      return this.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
   }
}
