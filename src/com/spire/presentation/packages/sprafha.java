package com.spire.presentation.packages;

public final class sprafha extends sprboha {
   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u2031_;
      int k = sprmuha.spr_u00A7_;
      if (!sprmuha.spr_u00A9_) {
         j = 0;
         k = sprmuha.spr_u2120__u25A1_/* $VF was: spr℠□ */();
      }

      if (i == k) {
         sprmuha.spr_u2022_ = true;
         return false;
      } else {
         return i > j && charsequence.charAt(i - 1) != '\n' ? false : this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
      }
   }
}
