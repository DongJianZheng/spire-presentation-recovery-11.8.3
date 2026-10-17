package com.spire.presentation.packages;

public class sprgnq implements sprcla {
   private double spr_u203C_;
   private double spr_u201D_;
   private spryuq spr_u2031_;

   @Override
   public sprcla spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprgnq(this.spr_u201D_, this.spr_u203C_);
   }

   @Override
   public void spr_u2046__u2122_/* $VF was: spr⁆™ */(sprovq sprovq) {
      double[] adouble2 = new double[1];
      boolean flag = true;
      adouble2[0] = this.spr_u201D_;
      double[] adouble = adouble2;
      adouble2 = new double[1];
      flag = true;
      adouble2[0] = this.spr_u203C_;
      double[] adouble1 = adouble2;
      sprovq.spr_u2542__u252C_/* $VF was: spr╂┬ */(this.spr_u201D_, this.spr_u203C_, adouble, adouble1);
      this.spr_u201D_ = adouble[0];
      this.spr_u203C_ = adouble2[0];
   }

   public void spr_u2502__u00A9_/* $VF was: spr│© */(double d0) {
      this.spr_u203C_ = d0;
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u201D_;
   }

   public sprgnq(double d0, double d1) {
      this.spr_u201D_ = d0;
      this.spr_u203C_ = d1;
   }

   public double spr_u3181_() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u00A9__u00AE_/* $VF was: spr©® */(double d0, double d1) {
      this.spr_u201D_ += d0;
      this.spr_u203C_ += d1;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprgnq(this.spr_u201D_, this.spr_u203C_);
   }

   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u201D_ = d0;
   }

   @Override
   public spryuq spr_u2109__u00A9_/* $VF was: spr℉© */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u257D__u00A9_/* $VF was: spr╽© */(spryuq spryuq) {
      this.spr_u2031_ = spryuq;
   }
}
