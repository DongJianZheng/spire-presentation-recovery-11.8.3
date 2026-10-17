package com.spire.presentation.packages;

public class sprvpba implements sprvka {
   private float spr_u00B6_;
   private float spr_u201C_;
   private float spr_u2018_;
   private sprlmba spr_u2020_;
   private sprsnba spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private sprwoba spr_u2031_;

   @Override
   public sprsba spr_u252D__u00B6_/* $VF was: spr┭¶ */() {
      return this.spr_u2026_;
   }

   public void spr_u2578__u25A2_/* $VF was: spr╸▢ */(float f) {
      this.spr_u2018_ = f;
   }

   @Override
   public sprmfa spr_u2539__u00A7_/* $VF was: spr┹§ */() {
      return this.spr_u2031_;
   }

   public void spr_u25A0__u253F_/* $VF was: spr■┿ */(float f) {
      this.spr_u203C_ = f;
   }

   public sprwoba spr_u251C__u2103_/* $VF was: spr├℃ */() {
      return this.spr_u2031_;
   }

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      this.spr_u201D_ = f;
   }

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u201C_ = f;
   }

   public float spr_u25D0__u2544_/* $VF was: spr◐╄ */() {
      float a = this.spr_u2020_.spr_u232E__u2026_/* $VF was: spr⌮… */() / 100.0F;
      return this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() / (1.0F + a);
   }

   public sprsnba spr_u251C__u2109_/* $VF was: spr├℉ */() {
      return this.spr_u2026_;
   }

   public float spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u2018_;
   }

   public float spr_u232B__u2109_/* $VF was: spr⌫℉ */(boolean i, int j, int k) {
      float f = this.spr_u2020_.spr_u232E__u00B6_/* $VF was: spr⌮¶ */() / 100.0F;
      float f1 = 0.0F;
      return (i ? this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / j : this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / j) / (k + f);
   }

   public void spr_u2514__u253F_/* $VF was: spr└┿ */(float f) {
      this.spr_u00B6_ = f;
   }

   public float spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u203C_;
   }

   public sprvpba(sprlmba sprlmba) {
      this.spr_u2020_ = sprlmba;
      this.spr_u2026_ = new sprsnba(sprlmba, sprgeba.spr_u00A9_);
      this.spr_u2031_ = new sprwoba(sprlmba, this, sprgkba.spr_uFE3B_);
      this.spr_u2031_.spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u2031_);
      this.spr_u2031_.spr_u2020__u2018_/* $VF was: spr†‘ */(sprmqja.spr_u2031_);
      this.spr_u2026_.spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u2031_);
      this.spr_u2026_.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031_);
   }

   public float spr_u3181_() {
      return this.spr_u00B6_;
   }

   public sprlmba spr_u252C__u2103_/* $VF was: spr┬℃ */() {
      return this.spr_u2020_;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201C_;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201D_;
   }

   public float spr_u253D__u2103_/* $VF was: spr┽℃ */() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F;
   }
}
