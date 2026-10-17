package com.spire.presentation.packages;

public final class sprjbs implements sprkq {
   private double spr_u2018_;
   private double spr_u2020_;
   private spryxr spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private sprdxr spr_u2031_;

   public sprjbs(spryxr spryxr, sprdxr sprdxr) {
      this.spr_u201D_ = spryxr.spr_u3181_();
      this.spr_u2018_ = spryxr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u2020_ = this.spr_u201D_ + sprdxr.spr_u2242__u2543_/* $VF was: spr≂╃ */();
      this.spr_u203C_ = this.spr_u2018_ + sprdxr.spr_u2018__u2544_/* $VF was: spr‘╄ */();
      this.spr_u2026_ = spryxr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      this.spr_u2031_ = sprdxr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public sprdxr spr_u215A__u2543_/* $VF was: spr⅚╃ */() {
      return this.spr_u2031_;
   }

   public double spr_u2109__u2513_/* $VF was: spr℉┓ */() {
      return this.spr_u203C_;
   }

   public sprjbs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprjbs(this.spr_u2018_, this.spr_u201D_, this.spr_u203C_, this.spr_u2020_);
   }

   public double spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u2020_;
   }

   public sprjbs(double d0, double d1, double d2, double d3) {
      this.spr_u201D_ = d1;
      this.spr_u2018_ = d0;
      this.spr_u2020_ = d3;
      this.spr_u203C_ = d2;
      this.spr_u2026_ = new spryxr(d0, d1);
      this.spr_u2031_ = new sprdxr(d2 - d0, d3 - d1);
   }

   public double spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u201D_;
   }

   public spryxr spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u2026_;
   }

   public double spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u2018_;
   }
}
