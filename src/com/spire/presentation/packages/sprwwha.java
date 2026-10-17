package com.spire.presentation.packages;

public final class sprwwha extends sprboha {
   public int spr_u2031_;

   public sprwwha(int i) {
      this.spr_u2031_ = i;
   }

   public boolean spr_u21A0__u21C7__uFEFF__u2014_/* $VF was: spr↠⇇﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00B6_[this.spr_u2031_];
      sprmuha.spr_u00B6_[this.spr_u2031_] = ~i;
      boolean flag = super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
      sprmuha.spr_u00B6_[this.spr_u2031_] = j;
      return flag;
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00B6_[this.spr_u2031_];
      sprmuha.spr_u00B6_[this.spr_u2031_] = i;
      boolean flag = super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
      sprmuha.spr_u00B6_[this.spr_u2031_] = j;
      return flag;
   }
}
