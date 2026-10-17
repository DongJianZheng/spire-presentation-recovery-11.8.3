package com.spire.presentation.packages;

public class spriiq implements spreka {
   private double spr_u2026_;
   private double[] spr_u203C_;
   private double spr_u201D_;
   private double[] spr_u2031_;

   public spriiq(double[] adouble, double[] adouble1, double d0, double d1) {
      if (adouble != null) {
         this.spr_u2031_ = (double[])adouble.clone();
      }

      if (adouble1 != null) {
         this.spr_u203C_ = (double[])adouble1.clone();
      }

      this.spr_u201D_ = d0;
      this.spr_u2026_ = d1;
   }

   @Override
   public boolean spr_u2517__u00AE_/* $VF was: spr┗® */(double d0) {
      int a;
      for (int k1 = a = 0; k1 < this.spr_u2031_.length; k1 = ++a) {
         int ax = a++;
         int k = a;
         if (d0 >= this.spr_u2031_[ax] - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()
               && d0 <= this.spr_u2031_[k] + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()
            || d0 <= this.spr_u2031_[ax] + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()
               && d0 >= this.spr_u2031_[k] - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()) {
            return true;
         }
      }

      for (int j1 = a = 0; j1 < this.spr_u203C_.length; j1 = ++a) {
         int l = a++;
         int i1 = a;
         if (d0 >= this.spr_u203C_[l] - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()
               && d0 <= this.spr_u203C_[i1] + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()
            || d0 <= this.spr_u203C_[l] + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()
               && d0 >= this.spr_u203C_[i1] - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322C__u20DD__u252D_/* $VF was: spr㈬⃝┭ */()) {
            return true;
         }
      }

      return false;
   }

   public double spr_u2503__u252F_/* $VF was: spr┃┯ */() {
      return this.spr_u2026_;
   }

   public double spr_u25D1__u2530_/* $VF was: spr◑┰ */() {
      return this.spr_u201D_;
   }

   @Override
   public double spr_u25A1__u00AE_/* $VF was: spr□® */(double d0) {
      return d0;
   }

   public double[] spr_u2031__u252F_/* $VF was: spr‱┯ */() {
      return this.spr_u2031_;
   }

   public double[] spr_u201C__u252E_/* $VF was: spr“┮ */() {
      return this.spr_u203C_;
   }
}
