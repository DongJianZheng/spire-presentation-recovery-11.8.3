package com.spire.presentation.packages;

@sprtea
public class sprhfaa {
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public void spr_u2516__u25A9_/* $VF was: spr┖▩ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public static sprmqja spr_u322D__u20DF__u25A9_/* $VF was: spr㈭⃟▩ */(sprhfaa sprhfaa) {
      double d5;
      double d6;
      double d14;
      label32: {
         double a = sprhfaa.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         double ax = sprhfaa.spr_u2030__u2328_/* $VF was: spr‰⌨ */();
         double axx;
         double d4 = axx = sprhfaa.spr_u2535__uFE3C_/* $VF was: spr┵︼ */();
         d5 = axx;
         d6 = axx;
         double d3 = axx <= 0.5 ? axx * (1.0 + ax) : axx + ax - axx * ax;
         if (d3 > 0.0) {
            double d7 = axx + axx - d3;
            double d8 = (d3 - d7) / d3;
            double d13;
            int j = (int)(d13 = a * 6.0);
            double d9 = d13 - j;
            double d10 = d3 * d8 * d9;
            double d11 = d7 + d10;
            double d12 = d3 - d10;
            switch (j) {
               case 0:

                  d4 = d3;
                  d5 = d11;
                  d6 = d7;
                  d14 = d4;
                  break label32;
               case 1:
                  d4 = d12;
                  d5 = d3;
                  d6 = d7;
                  d14 = d4;
                  break label32;
               case 2:
                  d4 = d7;
                  d5 = d3;
                  d6 = d11;
                  d14 = d4;
                  break label32;
               case 3:
                  d4 = d7;
                  d5 = d12;
                  d6 = d3;
                  d14 = d4;
                  break label32;
               case 4:
                  d4 = d11;
                  d5 = d7;
                  d6 = d3;
                  d14 = d4;
                  break label32;
               case 5:
                  d4 = d3;
                  d5 = d7;
                  d6 = d12;
            }
         }

         d14 = d4;
      }

      int k = sprpkja.spr_u25A2__u2444__uFEFF__u2014_/* $VF was: spr▢⑄﻿— */(d14 * 255.0) & 255;
      int i = sprpkja.spr_u25A2__u2444__uFEFF__u2014_/* $VF was: spr▢⑄﻿— */(d5 * 255.0) & 255;
      int l = sprpkja.spr_u25A2__u2444__uFEFF__u2014_/* $VF was: spr▢⑄﻿— */(d6 * 255.0) & 255;
      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(k, i, l);
   }

   public static sprhfaa spr_u25A6__u25A9_/* $VF was: spr▦▩ */(sprmqja sprmqja) {
      double a = (sprmqja.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 0xFF) / 255.0;
      double ax = (sprmqja.spr_u2584__u2020_/* $VF was: spr▄† */() & 0xFF) / 255.0;
      double d2 = (sprmqja.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 0xFF) / 255.0;
      double d9 = 0.0;
      double d10 = 0.0;
      double d11 = 0.0;
      double axx = Math.max(Math.max(a, ax), d2);
      double axxx;
      if ((d11 = ((axxx = Math.min(Math.min(a, ax), d2)) + axx) / 2.0) <= 0.0) {
         return new sprhfaa(d9, d10, d11);
      }

      double axxxx;
      d10 = axxxx = axx - axxx;
      if (d10 > 0.0) {
         d10 /= d11 <= 0.5 ? axx + axxx : 2.0 - axx - axxx;
         double axxxxx = (axx - a) / axxxx;
         double axxxxxx = (axx - ax) / axxxx;
         double axxxxxxx = (axx - d2) / axxxx;
         double d12;
         if (a == axx) {
            d9 = ax == axxx ? 5.0 + axxxxxxx : 1.0 - axxxxxx;
            d12 = d9;
         } else if (ax == axx) {
            d9 = d2 == axxx ? 1.0 + axxxxx : 3.0 - axxxxxxx;
            d12 = d9;
         } else {
            d9 = a == axxx ? 3.0 + axxxxxx : 5.0 - axxxxx;
            d12 = d9;
         }

         d9 = d12 / 6.0;
         return new sprhfaa(d9, d10, d11);
      } else {
         return new sprhfaa(d9, d10, d11);
      }
   }

   public void spr_u222C__u25A9_/* $VF was: spr∬▩ */(double d0) {
      this.spr_u201D_ = d0;
   }

   public void spr_u2578__u257A_/* $VF was: spr╸╺ */(double d0) {
      this.spr_u2031_ = d0;
   }

   public double spr_u2030__u2328_/* $VF was: spr‰⌨ */() {
      return this.spr_u201D_;
   }

   public double spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2031_;
   }

   public sprhfaa(double d0, double d1, double d2) {
      this.spr_u2031_ = d0;
      this.spr_u201D_ = d1;
      this.spr_u203C_ = d2;
   }

   public double spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u203C_;
   }
}
