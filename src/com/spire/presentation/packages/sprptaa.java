package com.spire.presentation.packages;

public abstract class sprptaa extends sprdtz {
   private float spr_u2018_;
   private int spr_u2020_;
   public sprqgp spr_u2026_;
   public sprqgp spr_u203C_;
   private float spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2586__u25A0_/* $VF was: spr▆■ */(sprqgp sprqgp) {
      this.spr_u2026_ = sprqgp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      this.spr_u203C_ = sprqgp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      this.spr_u203C_.spr_u2545__u2527_/* $VF was: spr╅┧ */(this.spr_u2500__u00B6_/* $VF was: spr─¶ */() / 576.0F, this.spr_u233A__u00B6_/* $VF was: spr⌺¶ */() / 576.0F, 1);
      this.spr_u2546__u00AC_/* $VF was: spr╆¬ */();
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   public sprptaa(int i, int j, float f, float f1) {
      super(null);
      this.spr_u2018_ = f;
      this.spr_u201D_ = f1;
      this.spr_u2020_ = i;
      this.spr_u2031_ = j;
      this.spr_u2586__u25A0_/* $VF was: spr▆■ */(new sprqgp());
   }

   @Override
   public sprqgp spr_u21A1__u25A1_/* $VF was: spr↡□ */() {
      return this.spr_u2026_;
   }

   @Override
   public float spr_u233A__u00B6_/* $VF was: spr⌺¶ */() {
      return this.spr_u201D_;
   }

   @Override
   public float spr_u2500__u00B6_/* $VF was: spr─¶ */() {
      return this.spr_u2018_;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2020_;
   }
}
