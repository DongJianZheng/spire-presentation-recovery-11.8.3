package com.spire.presentation.packages;

import java.security.InvalidParameterException;

public final class sprcgga {
   public double[] spr_u203C_;
   public double[][] spr_u201D_;
   public static final double spr_u2031_ = 1.0E-6;

   public void spr_u215A__u2026_/* $VF was: spr⅚… */() throws sprtyfa {
      int i = this.spr_u201D_.length;

      int j;
      for (int k3 = j = 0; k3 < i; k3 = ++j) {
         int k = j;
         double d0 = Math.abs(this.spr_u201D_[j][j]);

         int l;
         for (int k1 = l = j + 1; k1 < i; k1 = ++l) {
            if (Math.abs(this.spr_u201D_[l][j]) > d0) {
               d0 = Math.abs(this.spr_u201D_[l][j]);
               k = l;
            }
         }

         if (d0 < 1.0E-6) {
            throw new sprtyfa();
         }

         this.spr_u2595__u2021__uFEFF__u2014_/* $VF was: spr▕‡﻿— */(j, k);

         for (int l1 = l = j + 1; l1 < i; l1 = l) {
            double[] adouble = this.spr_u201D_[j];
            int l3 = l;
            double d4 = adouble[l] / this.spr_u201D_[j][j];
            l++;
            adouble[l3] = d4;
         }

         this.spr_u203C_[j] = this.spr_u203C_[j] / this.spr_u201D_[j][j];
         this.spr_u201D_[j][j] = 1.0;

         for (int i2 = l = j + 1; i2 < i; i2 = l) {
            double d1 = this.spr_u201D_[l][j];

            int i1;
            for (int j2 = i1 = j; j2 < i; j2 = i1) {
               double[] adouble1 = this.spr_u201D_[l];
               int i3 = i1;
               double d2 = adouble1[i1] - this.spr_u201D_[j][i1] * this.spr_u201D_[l][j];
               i1++;
               adouble1[i3] = d2;
            }

            int j3 = l;
            double d3 = this.spr_u203C_[l] - this.spr_u203C_[j] * d1;
            l++;
            this.spr_u203C_[j3] = d3;
         }
      }

      int j1;
      for (int k2 = j = i - 1; k2 >= 0; k2 = --j) {
         for (int l2 = j1 = j - 1; l2 >= 0; l2 = j1) {
            this.spr_u203C_[j1] = this.spr_u203C_[j1] - this.spr_u203C_[j] * this.spr_u201D_[j1][j];
            double[] adouble2 = this.spr_u201D_[j1];
            j1--;
            adouble2[j] = 0.0;
         }
      }
   }

   public void spr_u2595__u2021__uFEFF__u2014_/* $VF was: spr▕‡﻿— */(int i, int j) {
      double[] adouble = this.spr_u201D_[i];
      double d0 = this.spr_u203C_[i];
      this.spr_u201D_[i] = this.spr_u201D_[j];
      this.spr_u203C_[i] = this.spr_u203C_[j];
      this.spr_u201D_[j] = adouble;
      this.spr_u203C_[j] = d0;
   }

   public sprcgga(int i) {
      if (i < 0) {
         throw new InvalidParameterException(
            sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001e'\t/\u0019j\u0006?\u0018>K(\u000ej\f8\u000e+\u001f/\u0019j\u001f\"\n$K0\u000e8\u0004")
         );
      }

      double[][] adouble1 = new double[i][];
      boolean flag = true;
      this.spr_u201D_ = adouble1;

      int j;
      for (int l = j = 0; l < i; l = j) {
         int k = j;
         double[] adouble2 = new double[i];
         boolean flag1 = true;
         j++;
         this.spr_u201D_[k] = adouble2;
      }

      double[] adouble = new double[i];
      flag = true;
      this.spr_u203C_ = adouble;
   }
}
