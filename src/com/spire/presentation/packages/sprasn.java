package com.spire.presentation.packages;

@sprtea
public abstract class sprasn extends sprfsn {
   public int spr_u2026_;
   public sprwvn spr_u203C_ = new sprwvn();
   private sprsin spr_u201D_;
   public int spr_u2031_;

   public abstract sprsin spr_u2120__u2509_/* $VF was: spr℠┉ */();

   @sprtea
   public void spr_u2519__u2507_/* $VF was: spr┙┇ */() {
      this.spr_u201D_.spr_u2519__u2507_/* $VF was: spr┙┇ */();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, this.spr_u201D_);
      this.spr_u201D_ = null;
   }

   @sprtea
   public abstract void spr_u322E__u20DE__u00AC_/* $VF was: spr㈮⃞¬ */();

   @sprtea
   public abstract void spr_u215A__u2507_/* $VF was: spr⅚┇ */();

   public sprasn(sprcjn sprcjn) {
      super(sprcjn);
   }

   @sprtea
   public void spr_u2102__u2507_/* $VF was: sprℂ┇ */(sprsqn sprsqn) {
      if (this.spr_u2026_ < sprsqn.spr_u2153__u2509_/* $VF was: spr⅓┉ */()) {
         this.spr_u2026_ = sprsqn.spr_u2153__u2509_/* $VF was: spr⅓┉ */();
      }

      this.spr_u2031_ = this.spr_u2031_ + sprsqn.spr_uFE3C__u250A_/* $VF was: spr︼┊ */();
      this.spr_u201D_ = this.spr_u2120__u2509_/* $VF was: spr℠┉ */();
      this.spr_u201D_.spr_u2102__u2507_/* $VF was: sprℂ┇ */(sprsqn);
   }

   @sprtea
   public sprsin spr_u25D0__u2508_/* $VF was: spr◐┈ */() {
      return this.spr_u201D_;
   }
}
