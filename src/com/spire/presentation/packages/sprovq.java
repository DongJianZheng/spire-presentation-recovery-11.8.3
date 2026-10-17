package com.spire.presentation.packages;

public class sprovq implements sprkq {
   private double[] spr_u2031_;

   public void spr_u2156__u252D_/* $VF was: spr⅖┭ */(double d0) {
      this.spr_u2031_[3] = d0;
   }

   public double[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      return (double[])this.spr_u2031_.clone();
   }

   public double spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u2031_[3];
   }

   public sprovq() {
      double[] adouble = new double[6];
      boolean flag = true;
      adouble[0] = 1.0;
      adouble[1] = 0.0;
      adouble[2] = 0.0;
      adouble[3] = 1.0;
      adouble[4] = 0.0;
      adouble[5] = 0.0;
      this.spr_u2031_ = adouble;
   }

   public void spr_u250C__u252C_/* $VF was: spr┌┬ */(double d0) {
      this.spr_u2031_[5] = d0;
   }

   public void spr_u2542__u252C_/* $VF was: spr╂┬ */(double d0, double d1, double[] adouble, double[] adouble1) {
      adouble[0] = this.spr_u2026__u00A9_/* $VF was: spr…© */() * d0 + this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * d1 + this.spr_u2589__u252D_/* $VF was: spr▉┭ */();
      adouble1[0] = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * d0 + this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * d1 + this.spr_u2154__u252D_/* $VF was: spr⅔┭ */();
   }

   public sprovq(double[] adouble) {
      if (adouble.length != 6) {
         throw new IllegalArgumentException();
      }

      this.spr_u2031_ = adouble;
   }

   public void spr_u3180__u252D_/* $VF was: sprㆀ┭ */(double d0) {
      this.spr_u2031_[0] = d0;
   }

   public int spr_u2519__u252C_/* $VF was: spr┙┬ */() {
      double d0 = 1.0E-5;
      if (this.spr_u2122__u251A_/* $VF was: spr™┚ */(this.spr_u2512__u00AC_/* $VF was: spr┒¬ */(), 0.0, d0)
         && this.spr_u2122__u251A_/* $VF was: spr™┚ */(this.spr_u2532__u00AC_/* $VF was: spr┲¬ */(), 0.0, d0)) {
         if (this.spr_u2026__u00A9_/* $VF was: spr…© */() > 0.0 && this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() > 0.0) {
            return 0;
         }

         if (this.spr_u2026__u00A9_/* $VF was: spr…© */() < 0.0 && this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() < 0.0) {
            return 180;
         }
      } else if (this.spr_u2122__u251A_/* $VF was: spr™┚ */(this.spr_u2026__u00A9_/* $VF was: spr…© */(), 0.0, d0)
         && this.spr_u2122__u251A_/* $VF was: spr™┚ */(this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */(), 0.0, d0)) {
         if (this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() < 0.0 && this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() > 0.0) {
            return 90;
         }

         if (this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() > 0.0 && this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() < 0.0) {
            return 270;
         }
      }

      return 0;
   }

   public void spr_u3027__u252D_/* $VF was: spr〧┭ */(double d0, double d1, double[] adouble, double[] adouble1) {
      adouble[0] = this.spr_u2026__u00A9_/* $VF was: spr…© */() * d0 + this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * d1;
      adouble1[0] = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * d0 + this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * d1;
   }

   public double spr_u2154__u252D_/* $VF was: spr⅔┭ */() {
      return this.spr_u2031_[5];
   }

   public double spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_[i];
   }

   public double spr_u2589__u252D_/* $VF was: spr▉┭ */() {
      return this.spr_u2031_[4];
   }

   public void spr_u2520__u252C_/* $VF was: spr┠┬ */(double d0, double d1, double[] adouble, double[] adouble1) {
      adouble[0] = (
            this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * d0
               - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * d1
               + this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * this.spr_u2154__u252D_/* $VF was: spr⅔┭ */()
         )
         / (this.spr_u2026__u00A9_/* $VF was: spr…© */() * this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * this.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
      adouble1[0] = (
            this.spr_u2026__u00A9_/* $VF was: spr…© */() * d1 - this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * d0 + this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * this.spr_u2589__u252D_/* $VF was: spr▉┭ */()
         )
         / (this.spr_u2026__u00A9_/* $VF was: spr…© */() * this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * this.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
   }

   public sprovq spr_u25D1__u252C_/* $VF was: spr◑┬ */(sprovq sprovq) {
      sprovq sprovqx = new sprovq();
      sprovqx.spr_u3180__u252D_/* $VF was: sprㆀ┭ */(
         this.spr_u2026__u00A9_/* $VF was: spr…© */() * sprovq.spr_u2026__u00A9_/* $VF was: spr…© */() + this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * sprovq.spr_u2532__u00AC_/* $VF was: spr┲¬ */()
      );
      sprovqx.spr_u253E__u252D_/* $VF was: spr┾┭ */(
         this.spr_u2026__u00A9_/* $VF was: spr…© */() * sprovq.spr_u2512__u00AC_/* $VF was: spr┒¬ */() + this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * sprovq.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */()
      );
      sprovqx.spr_u252E__u252D_/* $VF was: spr┮┭ */(
         this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * sprovq.spr_u2026__u00A9_/* $VF was: spr…© */() + this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * sprovq.spr_u2532__u00AC_/* $VF was: spr┲¬ */()
      );
      sprovqx.spr_u2156__u252D_/* $VF was: spr⅖┭ */(
         this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * sprovq.spr_u2512__u00AC_/* $VF was: spr┒¬ */() + this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * sprovq.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */()
      );
      sprovqx.spr_u2447__u252C_/* $VF was: spr⑇┬ */(
         this.spr_u2589__u252D_/* $VF was: spr▉┭ */() * sprovq.spr_u2026__u00A9_/* $VF was: spr…© */()
            + this.spr_u2154__u252D_/* $VF was: spr⅔┭ */() * sprovq.spr_u2532__u00AC_/* $VF was: spr┲¬ */()
            + sprovq.spr_u2589__u252D_/* $VF was: spr▉┭ */()
      );
      sprovqx.spr_u250C__u252C_/* $VF was: spr┌┬ */(
         this.spr_u2589__u252D_/* $VF was: spr▉┭ */() * sprovq.spr_u2512__u00AC_/* $VF was: spr┒¬ */()
            + this.spr_u2154__u252D_/* $VF was: spr⅔┭ */() * sprovq.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */()
            + sprovq.spr_u2154__u252D_/* $VF was: spr⅔┭ */()
      );
      return sprovqx;
   }

   public double spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_[0];
   }

   public void spr_u21C6__u252C_/* $VF was: spr⇆┬ */(double d0, double d1, double[] adouble, double[] adouble1) {
      adouble[0] = this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * d0 + this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * d1;
      adouble1[0] = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * d0 + this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * d1;
   }

   public double spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u2031_[1];
   }

   @sprtea
   @Deprecated
   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprovq((double[])this.spr_u2031_.clone());
   }

   public double spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return this.spr_u2031_[2];
   }

   public void spr_u253E__u252D_/* $VF was: spr┾┭ */(double d0) {
      this.spr_u2031_[1] = d0;
   }

   public void spr_u252E__u252D_/* $VF was: spr┮┭ */(double d0) {
      this.spr_u2031_[2] = d0;
   }

   public void spr_u2447__u252C_/* $VF was: spr⑇┬ */(double d0) {
      this.spr_u2031_[4] = d0;
   }

   public void spr_u258B__u252C_/* $VF was: spr▋┬ */(double d0, double d1, double[] adouble, double[] adouble1) {
      adouble[0] = (this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * d0 - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * d1)
         / (this.spr_u2026__u00A9_/* $VF was: spr…© */() * this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * this.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
      adouble1[0] = (this.spr_u2026__u00A9_/* $VF was: spr…© */() * d1 - this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * d0)
         / (this.spr_u2026__u00A9_/* $VF was: spr…© */() * this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * this.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
   }

   private boolean spr_u2122__u251A_(double val1, double val2, double precision) {
      return Math.abs(val1 - val2) <= precision;
   }
}
