package com.spire.presentation.packages;

@sprtea
public abstract class sprman implements sprdx {
   private sprdx spr_u203C_;
   public sprbqn spr_u2031_bqn;
   private int spr_u201D_;
   private sprdx spr_u2031_ = null;

   @Override
   public boolean spr_u2505__u00AC_/* $VF was: spr┅¬ */() {
      return this.spr_u2031_ != null;
   }

   public sprman(int i) {
      this.spr_u203C_ = null;
      this.spr_u201D_ = i;
   }

   @Override
   public sprdx spr_u2513__u00A9_/* $VF was: spr┓© */() {
      this.spr_u2031_ = (sprman)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      ((sprman)this.spr_u2031_).spr_u203C_ = this;
      return this.spr_u215A__u2506_/* $VF was: spr⅚┆ */();
   }

   @Override
   public abstract Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

   @Override
   public boolean spr_u2518__u00A9_/* $VF was: spr┘© */() {
      return this.spr_u203C_ != null;
   }

   @Override
   public sprdx spr_u2511__u00A9_/* $VF was: spr┑© */() {
      return this.spr_u2519__u2506_/* $VF was: spr┙┆ */();
   }

   public sprdx spr_u2519__u2506_/* $VF was: spr┙┆ */() {
      return this.spr_u203C_;
   }

   public int spr_u215A__uFEFF__u2014_/* $VF was: spr⅚﻿— */() {
      return this.spr_u201D_;
   }

   public abstract void spr_u215D__u2122_/* $VF was: spr⅝™ */();

   public sprdx spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      return this.spr_u2031_;
   }
}
