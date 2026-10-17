package com.spire.presentation.packages;

public final class sprjtha extends sprpwha {
   public sprjtha(sprboha sprboha, int i, int j) {
      super(sprboha, i, j);
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmvha.spr_u2593__u21C6__uFEFF__u2014_/* $VF was: spr▓⇆﻿— */(charsequence, i, -this.spr_u201D_);
      int k = sprmvha.spr_u2593__u21C6__uFEFF__u2014_/* $VF was: spr▓⇆﻿— */(charsequence, i, -this.spr_u2031_);
      int l = sprmuha.spr_u2031_;
      int i1 = !sprmuha.spr_u2026_ ? sprmuha.spr_u2031_ : 0;
      boolean flag = false;
      int j1 = Math.max(i - j, i1);
      int k1 = sprmuha.spr_u203B_;
      sprmuha.spr_u203B_ = i;
      if (sprmuha.spr_u2026_) {
         sprmuha.spr_u2031_ = 0;
      }

      int l1 = i - k;

      for (boolean flag1 = flag; !flag1 && l1 >= j1; flag1 = flag) {
         flag = this.spr_u203C_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, l1, charsequence);
         l1 -= l1 > j1 ? sprmvha.spr_u2593__u21C6__uFEFF__u2014_/* $VF was: spr▓⇆﻿— */(charsequence, l1, -1) : 1;
      }

      sprmuha.spr_u2031_ = l;
      sprmuha.spr_u203B_ = k1;
      return flag && ((sprboha)this).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }
}
