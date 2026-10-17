package com.spire.presentation.packages;

public final class sprzxha extends sprekha {
   public final int spr_u2031_;

   public sprzxha(int i) {
      super(null);
      this.spr_u2031_ = i;
   }

   @Override
   public boolean spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(int i) {
      return (this.spr_u2031_ & 1 << Character.getType(i)) != 0;
   }
}
