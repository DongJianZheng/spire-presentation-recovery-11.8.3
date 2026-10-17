package com.spire.presentation.packages;

public class sprsxha extends sprboha {
   public int spr_u2026_;
   public int spr_u203C_;
   public sprboha spr_u201D_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u203B_;
      int k = sprmuha.spr_u2031_;
      boolean flag = false;
      int l = !sprmuha.spr_u2026_ ? sprmuha.spr_u2031_ : 0;
      int i1 = Math.max(i - this.spr_u2026_, l);
      sprmuha.spr_u203B_ = i;
      if (sprmuha.spr_u2026_) {
         sprmuha.spr_u2031_ = 0;
      }

      int j1 = i - this.spr_u203C_;

      for (boolean flag1 = flag; !flag1 && j1 >= i1; flag1 = flag) {
         flag = this.spr_u201D_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, j1--, charsequence);
      }

      sprmuha.spr_u2031_ = k;
      sprmuha.spr_u203B_ = j;
      return !flag && this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   public sprsxha(sprboha sprboha, int i, int j) {
      this.spr_u201D_ = sprboha;
      this.spr_u2026_ = i;
      this.spr_u203C_ = j;
   }
}
