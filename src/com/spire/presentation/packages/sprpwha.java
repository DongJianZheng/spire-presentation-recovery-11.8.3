package com.spire.presentation.packages;

public class sprpwha extends sprboha {
   public sprboha spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public sprpwha(sprboha sprboha, int i, int j) {
      this.spr_u203C_ = sprboha;
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u2031_;
      boolean flag = false;
      int k = !sprmuha.spr_u2026_ ? sprmuha.spr_u2031_ : 0;
      int l = Math.max(i - this.spr_u201D_, k);
      int i1 = sprmuha.spr_u203B_;
      sprmuha.spr_u203B_ = i;
      if (sprmuha.spr_u2026_) {
         sprmuha.spr_u2031_ = 0;
      }

      int j1 = i - this.spr_u2031_;

      for (boolean flag1 = flag; !flag1 && j1 >= l; flag1 = flag) {
         flag = this.spr_u203C_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, j1--, charsequence);
      }

      sprmuha.spr_u2031_ = j;
      sprmuha.spr_u203B_ = i1;
      return flag && super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }
}
