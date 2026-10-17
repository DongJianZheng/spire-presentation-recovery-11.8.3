package com.spire.presentation.packages;

public final class sprtcf {
   private int spr_u201D_;
   private final int[] spr_u2031_;

   public final sprtcf spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprtcf(this.spr_u2031_, this.spr_u201D_);
   }

   public final sprtcf spr_u251B__u222E_/* $VF was: spr┛∮ */(int i) {
      return new sprtcf(this.spr_u2031_, this.spr_u201D_ + i);
   }

   public final int spr_u2530__u222E_/* $VF was: spr┰∮ */(int i, int j) {
      return this.spr_u2031_[this.spr_u201D_ + i] = j;
   }

   public sprtcf(int[] aint, int i) {
      this.spr_u2031_ = aint;
      this.spr_u201D_ = i;
   }

   public final int spr_u2517__u2020_/* $VF was: spr┗† */(int i) {
      return this.spr_u2031_[this.spr_u201D_ + i];
   }

   public final int spr_u2539__u222D_/* $VF was: spr┹∭ */(int i, long j) {
      return this.spr_u2031_[this.spr_u201D_ + i] = (int)j;
   }

   public final void spr_u233A__u222E_/* $VF was: spr⌺∮ */(int i) {
      this.spr_u201D_ += i;
   }
}
