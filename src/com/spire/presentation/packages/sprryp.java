package com.spire.presentation.packages;

public class sprryp {
   private double[][] spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_ = false;
   private double[][] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u253D__u252F_/* $VF was: spr┽┯ */() {
      this.spr_u2026_ = false;
   }

   public void spr_u25A2__u252F_/* $VF was: spr▢┯ */() {
      this.spr_u2026_ = true;
      this.spr_u2018_ = (double[][])null;
      this.spr_u203C_ = (double[][])null;
   }

   public double[][] spr_u251F__u252F_/* $VF was: spr┟┯ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2019__u252E_/* $VF was: spr’┮ */() {
      return this.spr_u2026_;
   }

   public double[][] spr_u2109__u2530_/* $VF was: spr℉┰ */() {
      return this.spr_u2018_;
   }

   public void spr_u2155__u252F_/* $VF was: spr⅕┯ */(double d0) {
      double d1 = d0;
      if (this.spr_u2018_ == null) {
         this.spr_u2031_ = (int)d1;
         double[][] adouble = new double[this.spr_u2031_][];
         boolean flag = true;
         this.spr_u2018_ = adouble;
      } else {
         if (this.spr_u2031_ > 0) {
            this.spr_u2018_[this.spr_u2018_.length - this.spr_u2031_][this.spr_u2020_] = Math.abs(d1);
            if (d1 < 0.0) {
               this.spr_u2031_--;
               this.spr_u2020_ = 0;
               return;
            }
         } else {
            if (this.spr_u203C_ == null) {
               this.spr_u201D_ = (int)d1;
               double[][] adouble1 = new double[this.spr_u201D_][];
               boolean flag1 = true;
               this.spr_u203C_ = adouble1;
               return;
            }

            if (this.spr_u201D_ > 0) {
               this.spr_u203C_[this.spr_u203C_.length - this.spr_u201D_][this.spr_u2020_] = Math.abs(d1);
               if (d1 < 0.0) {
                  this.spr_u201D_--;
                  this.spr_u2020_ = 0;
               }
            }
         }
      }
   }
}
