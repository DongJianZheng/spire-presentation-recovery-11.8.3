package com.spire.presentation.packages;

public class sprnor {
   private float spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u3028__u2540_/* $VF was: spr〨╀ */(int i, int j, boolean k, boolean l) {
      int i1 = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(i * this.spr_u2026_);
      int j1 = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(j * this.spr_u2026_);
      this.spr_u201D_ += i1;
      this.spr_u203C_ += j1;
      sprtpr a = new sprtpr(i1, j1, this.spr_u201D_, this.spr_u203C_, (boolean)k, (boolean)l);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, a);
   }

   public sprnor(float f) {
      this.spr_u2026_ = f;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprtpr spr_u2534_/* $VF was: spr┴ */(int i) {
      return i >= 0 && i < this.spr_u2031_.size() ? (sprtpr)this.spr_u2031_.get(i) : null;
   }
}
