package com.spire.presentation.packages;

public class sprlfea {
   private static final int spr_u00A9_ = 8;
   private double[] spr_u2019_;
   private sprtgea spr_u00B6_;
   public final sprtgea spr_u201C_;
   private int spr_u2018_;
   private double[] spr_u2020_;
   private double[] spr_u2026_;
   private int spr_u203C_ = -1000000;
   private double[] spr_u201D_;
   public final sprndea spr_u2031_;

   public void spr_u258F__u00AC__uFEFF__u2014_/* $VF was: spr▏¬﻿— */(int i, sprtgea sprtgea, double d0, int[] aint, boolean j) {
      this.spr_u203C_ = i;
      this.spr_u2026_[sprtgea.spr_u00B6_] = d0;
      if (aint != null) {
         double d2 = i == 0 ? 0.0 : 0.3;
         double d3 = 1.0 - d2;
         double d4 = 0.0;

         int k;
         for (int l = k = 0; l < 256; l = ++k) {
            double d1 = (double)aint[k] / this.spr_u2031_.spr_u2021_;
            d1 = this.spr_u2020_[k] * d2 + d1 * d3;
            if (j) {
               d4 += d1 > 1.0E-8 ? d1 * Math.log(d1) : 0.0;
            } else {
               this.spr_u2020_[k] = d1;
            }
         }

         this.spr_u2019_[sprtgea.spr_u00B6_] = -d4;
      }
   }

   public sprtgea spr_u222B__u00AC__uFEFF__u2014_/* $VF was: spr∫¬﻿— */(int i, boolean j) {
      sprlfea sprlfea;
      label36: {
         if (this.spr_u00B6_ == null) {
            if (i == 0) {
               sprlfea = this;
               this.spr_u00B6_ = sprtgea.spr_u2019_;
               break label36;
            }

            double d0 = Double.MAX_VALUE;

            int k;
            for (int l = k = 0; l < 5; l = ++k) {
               double d1 = j ? this.spr_u2019_[k] : this.spr_u2026_[k];
               if ((d1 = d1 / this.spr_u201D_[k]) <= d0) {
                  d0 = d1;
                  this.spr_u00B6_ = sprtgea.spr_u2444__u00A9__uFEFF__u2014_/* $VF was: spr⑄©﻿— */(k);
               }
            }
         }

         sprlfea = this;
      }

      if (sprlfea.spr_u201C_ == sprtgea.spr_u201D_) {
         this.spr_u00B6_ = sprtgea.spr_u2444__u00A9__uFEFF__u2014_/* $VF was: spr⑄©﻿— */((this.spr_u00B6_.spr_u00B6_ + 1) % 5);
      }

      return this.spr_u00B6_;
   }

   public void spr_u2516__u00AC__uFEFF__u2014_/* $VF was: spr┖¬﻿— */(double d0, double d1, double d2, double d3, double d4) {
      double[] adouble = new double[5];
      boolean flag = true;
      adouble[0] = d0;
      adouble[1] = d1;
      adouble[2] = d2;
      adouble[3] = d3;
      adouble[4] = d4;
      this.spr_u201D_ = adouble;
   }

   public sprlfea(sprndea sprndea, sprtgea sprtgea) {
      double[] adouble3 = new double[5];
      boolean flag3 = true;
      this.spr_u2026_ = adouble3;
      double[] adouble2 = new double[5];
      boolean flag1 = true;
      this.spr_u2019_ = adouble2;
      double[] adouble1 = new double[5];
      boolean flag = true;
      adouble1[0] = 1.1;
      adouble1[1] = 1.1;
      adouble1[2] = 1.1;
      adouble1[3] = 1.1;
      adouble1[4] = 1.2;
      this.spr_u201D_ = adouble1;
      this.spr_u2018_ = -1;
      double[] adouble = new double[256];
      boolean flag2 = true;
      this.spr_u2020_ = adouble;
      this.spr_u2031_ = sprndea;
      this.spr_u201C_ = sprtgea;
      sprtgea sprtgeax;
      if (sprtgea.spr_u00B6_ < 0) {
         if ((sprndea.spr_u2020_ >= 8 || sprndea.spr_u2021_ >= 8) && !sprndea.spr_u201C_ && sprndea.spr_u00AE_ >= 8) {
            this.spr_u00B6_ = sprtgea.spr_u00AE_;
            sprtgeax = sprtgea;
         } else {
            this.spr_u00B6_ = sprtgea.spr_u2026_;
            sprtgeax = sprtgea;
         }
      } else {
         this.spr_u00B6_ = sprtgea;
         sprtgeax = sprtgea;
      }

      if (sprtgeax == sprtgea.spr_u203C_) {
         this.spr_u2018_ = 8;
      }

      if (sprtgea == sprtgea.spr_u2031_) {
         this.spr_u2018_ = 1;
      }
   }

   public boolean spr_u322D__u20DF__u00AC__uFEFF__u2014_/* $VF was: spr㈭⃟¬﻿— */() {
      return this.spr_u2018_ > 0;
   }

   public boolean spr_u250C__u00AC__uFEFF__u2014_/* $VF was: spr┌¬﻿— */(int i) {
      if (this.spr_u2018_ > 0 && this.spr_u203C_ + this.spr_u2018_ <= i) {
         this.spr_u00B6_ = null;
         return true;
      } else {
         return false;
      }
   }
}
