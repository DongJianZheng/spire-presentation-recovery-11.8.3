package com.spire.presentation.packages;

public final class sprlds {
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public double spr_u2533__u2546_/* $VF was: spr┳╆ */() {
      return this.spr_u203C_;
   }

   public double spr_u2031__u2546_/* $VF was: spr‱╆ */() {
      return this.spr_u201D_;
   }

   public double spr_u2523__u2546_/* $VF was: spr┣╆ */() {
      return this.spr_u2031_;
   }

   public sprlds(sprkbs sprkbs) {
      double a = sprkbs.spr_u252D__u2544_/* $VF was: spr┭╄ */()[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double ax = sprkbs.spr_u252D__u2544_/* $VF was: spr┭╄ */()[0].spr_u3181_();
      double axx = sprkbs.spr_u252D__u2544_/* $VF was: spr┭╄ */()[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double axxx = sprkbs.spr_u252D__u2544_/* $VF was: spr┭╄ */()[1].spr_u3181_();
      double axxxx = sprkbs.spr_u252D__u2544_/* $VF was: spr┭╄ */()[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d5 = sprkbs.spr_u252D__u2544_/* $VF was: spr┭╄ */()[2].spr_u3181_();
      double d6 = a * a + ax * ax;
      double d7 = axx * axx + axxx * axxx;
      double d8 = axxxx * axxxx + d5 * d5;
      double d9 = a * (axxx - d5) - ax * (axx - axxxx) + (axx * d5 - axxx * axxxx);
      double d10 = d6 * (axxx - d5) - ax * (d7 - d8) + (d7 * d5 - axxx * d8);
      double axxxxx = d6 * (axx - axxxx) - a * (d7 - d8) + (d7 * axxxx - axx * d8);
      this.spr_u201D_ = d10 / (2.0 * d9);
      this.spr_u2031_ = -axxxxx / (2.0 * d9);
      double axxxxxx = this.spr_u2031__u2546_/* $VF was: spr‱╆ */() - a;
      double axxxxxxx = this.spr_u2523__u2546_/* $VF was: spr┣╆ */() - ax;
      this.spr_u203C_ = axxxxxx * axxxxxx + axxxxxxx * axxxxxxx;
   }
}
