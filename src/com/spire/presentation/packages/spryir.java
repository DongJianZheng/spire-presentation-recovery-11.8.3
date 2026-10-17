package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdqr;
import com.spire.presentation.packages.sprgpr;
import com.spire.presentation.packages.spronr;
import com.spire.presentation.packages.sprrnr;
public final class spryir {
   private double spr_u2018_;
   private boolean spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public double spr_u253B__u253E_/* $VF was: spr┻┾ */() {
      return this.spr_u201D_;
   }

   public double spr_u2242__u232E_/* $VF was: spr≂⌮ */() {
      return this.spr_u2031_;
   }

   public double spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u2026_ - this.spr_u2031_;
   }

   public spryir(double d0, double d1, double d2, double d3, double d4, boolean i) {
      this.spr_u2026_ = d0;
      this.spr_u201D_ = d1;
      this.spr_u2031_ = d2;
      this.spr_u2018_ = d3;
      this.spr_u203C_ = d4;
      this.spr_u2020_ = (boolean)i;
   }

   public boolean spr_u254B__u253D_/* $VF was: spr╋┽ */() {
      return this.spr_u2020_;
   }

   public double spr_u25CD__u253D_/* $VF was: spr◍┽ */(double d0) {
      return spr_u2538__u253D_/* $VF was: spr┸┽ */(d0, this.spr_u2031_);
   }

   public double spr_u232B__u253D_/* $VF was: spr⌫┽ */() {
      return this.spr_u2031_ * 2.0;
   }

   public spryir() {
   }

   public double spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u201D_ - this.spr_u2031_;
   }

   public double spr_u2447__u253E_/* $VF was: spr⑇┾ */() {
      return this.spr_u2026_;
   }

   public double spr_u00A9__u250B_/* $VF was: spr©┋ */() {
      return this.spr_u2018_;
   }

   public spryir spr_u25A8__u00A9_/* $VF was: spr▨© */(double d0) {
      return new spryir(this.spr_u2026_, this.spr_u201D_, d0, this.spr_u2018_, this.spr_u203C_, this.spr_u2020_);
   }

   public spryir(double d0, sprrnr sprrnr, double d1, double d2, boolean i, spronr spronr) {
      sprgpr sprgpr = sprrnr.spr_u258E__u253E_/* $VF was: spr▎┾ */().spr_u2553__u253E_/* $VF was: spr╓┾ */();
      if (Math.abs(d0) < sprrnr.spr_u215A__u2525_/* $VF was: spr⅚┥ */()) {
         d0 = sprrnr.spr_u215A__u2525_/* $VF was: spr⅚┥ */();
      }

      double a;
      double d4 = Math.sqrt(Math.pow(a = Math.abs(d0 / 2.0), 2.0) - Math.pow(sprrnr.spr_u215A__u2525_/* $VF was: spr⅚┥ */() / 2.0, 2.0));
      spronr spronrx = new spronr(
         sprrnr.spr_u250F__u232E_/* $VF was: spr┏⌮ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprgpr.spr_u2595__u253E_/* $VF was: spr▕┾ */() * d4,
         sprrnr.spr_u250F__u232E_/* $VF was: spr┏⌮ */().spr_u3181_() - sprgpr.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * d4
      );
      spronr spronrx__local75_14 = new spronr(
         sprrnr.spr_u250F__u232E_/* $VF was: spr┏⌮ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgpr.spr_u2595__u253E_/* $VF was: spr▕┾ */() * d4,
         sprrnr.spr_u250F__u232E_/* $VF was: spr┏⌮ */().spr_u3181_() + sprgpr.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * d4
      );
      spronr spronrxx = sprdqr.spr_u2529__u253E_/* $VF was: spr┩┾ */(spronrx__local75_14, spronr) < sprdqr.spr_u2529__u253E_/* $VF was: spr┩┾ */(spronrx__local75_14, spronr) ? spronrx__local75_14 : spronrx__local75_14;
      double d5 = spr_u2538__u253D_/* $VF was: spr┸┽ */(d1, a);
      double d6 = spr_u2538__u253D_/* $VF was: spr┸┽ */(d2, a);
      double d7 = new sprrnr(spronrxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spronrxx.spr_u3181_(), sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */(), sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */())
         .spr_u253A__u253E_/* $VF was: spr┺┾ */();
      double d8 = new sprrnr(spronrxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spronrxx.spr_u3181_(), sprrnr.spr_u233E__u253E_/* $VF was: spr⌾┾ */(), sprrnr.spr_u2578__u253E_/* $VF was: spr╸┾ */())
         .spr_u253A__u253E_/* $VF was: spr┺┾ */();
      this.spr_u2020_ = d0 < 0.0;
      spryir spryir;
      if (i) {
         if (spr_u25A0__u253E_/* $VF was: spr■┾ */(d7, d8) < 180.0) {
            double[] adouble7 = new double[1];
            boolean flag1 = true;
            adouble7[0] = d7;
            double[] adouble = adouble7;
            double[] adouble4 = new double[1];
            flag1 = true;
            adouble4[0] = d8;
            double[] ax = adouble4;
            spr_u2532__u253E_/* $VF was: spr┲┾ */(adouble, ax);
            d7 = adouble[0];
            d8 = adouble4[0];
         }

         d7 += this.spr_u2020_ ? d5 : d6;
         d8 += this.spr_u2020_ ? -d6 : -d5;
         spryir = this;
      } else {
         if (spr_u25A0__u253E_/* $VF was: spr■┾ */(d7, d8) > 180.0) {
            double[] adouble5 = new double[1];
            boolean flag = true;
            adouble5[0] = d7;
            double[] adouble2 = adouble5;
            double[] adouble6 = new double[1];
            flag = true;
            adouble6[0] = d8;
            double[] adouble3 = adouble6;
            spr_u2532__u253E_/* $VF was: spr┲┾ */(adouble2, adouble3);
            d7 = adouble2[0];
            d8 = adouble6[0];
         }

         d7 += this.spr_u2020_ ? d6 : d5;
         d8 += this.spr_u2020_ ? -d5 : -d6;
         spryir = this;
      }

      spryir.spr_u2020_ ^= i;
      this.spr_u2026_ = spronrxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = spronrxx.spr_u3181_();
      this.spr_u2031_ = a;
      this.spr_u2018_ = sprdqr.spr_u257E__u253D_/* $VF was: spr╾┽ */(d7);
      this.spr_u203C_ = sprdqr.spr_u257E__u253D_/* $VF was: spr╾┽ */(d8);
   }

   public double spr_u2013__u253E_/* $VF was: spr–┾ */() {
      return this.spr_u203C_;
   }

   private static double spr_u2538__u253D_(double length, double radius) {
      return (double)180.0F * length / (Math.PI * radius);
   }

   private static /* synthetic */ double spr_u25A0__u253E_(double startAngle, double endAngle) {
        double a = startAngle > endAngle ? endAngle + 360.0 : endAngle;
        return a - startAngle;
    }

   private static /* synthetic */ void spr_u2532__u253E_(double[] first, double[] second) {
        double a = first[0];
        first[0] = second[0];
        second[0] = a;
    }
}
