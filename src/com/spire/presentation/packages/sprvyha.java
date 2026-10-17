package com.spire.presentation.packages;

public abstract class sprvyha extends sprekha {
   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      if (i < sprmuha.spr_u00A7_) {
         return this.spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(charsequence.charAt(i)) && this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + 1, charsequence);
      }

      sprmuha.spr_u2022_ = true;
      return false;
   }

   private sprvyha() {
      super(null);
   }

   public sprvyha(sprmsha ignored) {
      this();
   }
}
