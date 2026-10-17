package com.spire.presentation.packages;

public final class sprbbs {
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public sprfcs spr_u232B__u2544_/* $VF was: spr⌫╄ */() {
      return new sprfcs(this.spr_u201D_, this.spr_u2031_);
   }

   public double spr_u2109__u2513_/* $VF was: spr℉┓ */() {
      return this.spr_u2026_;
   }

   public sprfcs spr_u250F__u232E_/* $VF was: spr┏⌮ */() {
      return new sprfcs(this.spr_u201D_ + Math.abs(this.spr_u2026_ - this.spr_u201D_) / 2.0, this.spr_u2031_ + Math.abs(this.spr_u203C_ - this.spr_u2031_) / 2.0);
   }

   public double spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u201D_;
   }

      public sprbbs(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_();
      double recoveredValue2 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue3 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_();
      this((double)(recoveredValue0), (double)(recoveredValue1), (double)(recoveredValue2), (double)(recoveredValue3));
      return;
   }


   public double spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u2031_;
   }

   public double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return Math.abs(this.spr_u2026_ - this.spr_u201D_);
   }

      public sprbbs(double arg0, double arg1, double arg2, double arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2026_ = arg2;
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = arg3;
      return;
   }


   public double spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return Math.abs(this.spr_u203C_ - this.spr_u2031_);
   }

      public sprbbs() {
      super();
      return;
   }


   public sprfcs spr_u258E__u2543_/* $VF was: spr▎╃ */() {
      return new sprfcs(this.spr_u2026_, this.spr_u203C_);
   }

   public sprbbs spr_u2021__u2544_/* $VF was: spr‡╄ */(sprfcs sprfcs, double d0) {
      sprubs a = sprfcs.spr_u244A__u2543_/* $VF was: spr⑊╃ */(this.spr_u232B__u2544_/* $VF was: spr⌫╄ */(), sprfcs);
      sprubs sprubsx = sprfcs.spr_u244A__u2543_/* $VF was: spr⑊╃ */(this.spr_u258E__u2543_/* $VF was: spr▎╃ */(), sprfcs);
      return new sprbbs(
         sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(sprfcs, sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(a, d0)),
         sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(sprfcs, sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(sprubsx, d0))
      );
   }

   public double spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u203C_;
   }
}
