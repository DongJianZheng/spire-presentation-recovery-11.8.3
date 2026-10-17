package com.spire.presentation.packages;

public class sprjiq {
   private double[] spr_u00A9_;
   private double[] spr_u2019_;
   private int spr_u00B6_;
   private spryja spr_u201C_;
   private double[] spr_u2018_;
   private double spr_u2020_;
   private boolean spr_u2026_ = false;
   private double spr_u203C_;
   private sprenq[] spr_u201D_;
   private double[] spr_u2031_;

   public sprenq[] spr_u215A__u252F_/* $VF was: spr⅚┯ */() {
      return this.spr_u201D_;
   }

   public void spr_u3020__u2530_/* $VF was: spr〠┰ */(double d0, double d1) {
      double d2 = d0;
      double d3 = d1;
      sprjiq sprjiq;
      switch (this.spr_u00B6_) {
         case 0:
            sprjiq = this;


            this.spr_u2020_ = d2;
            this.spr_u203C_ = d3;
            break;
         case 1:
            sprjiq = this;
            this.spr_u2031_[this.spr_u00B6_ - 1] = d2 + this.spr_u2020_;
            this.spr_u2018_[this.spr_u00B6_ - 1] = d3 + this.spr_u203C_;
            break;
         case 2:
         case 3:
            sprjiq = this;
            this.spr_u2031_[this.spr_u00B6_ - 1] = d2;
            this.spr_u2018_[this.spr_u00B6_ - 1] = d3;
            break;
         case 4:
         case 5:
         case 6:
            this.spr_u00A9_[this.spr_u00B6_ - 4] = d2;
            this.spr_u2019_[this.spr_u00B6_ - 4] = d3;
         default:
            sprjiq = this;
      }

      sprjiq.spr_u00B6_++;
   }

   public void spr_u25A2__u252F_/* $VF was: spr▢┯ */() {
      this.spr_u2026_ = true;
      this.spr_u00B6_ = 0;
      sprenq[] asprenq = new sprenq[2];
      boolean flag2 = true;
      this.spr_u201D_ = asprenq;
      double[] adouble3 = new double[3];
      boolean flag3 = true;
      this.spr_u2018_ = adouble3;
      double[] adouble2 = new double[3];
      boolean flag1 = true;
      this.spr_u2031_ = adouble2;
      double[] adouble1 = new double[3];
      boolean flag = true;
      this.spr_u2019_ = adouble1;
      double[] adouble = new double[3];
      flag2 = true;
      this.spr_u00A9_ = adouble;
   }

   public boolean spr_u2019__u252E_/* $VF was: spr’┮ */() {
      return this.spr_u2026_;
   }

   public sprjiq(spryja spryja) {
      this.spr_u201C_ = spryja;
   }

   public void spr_u253D__u252F_/* $VF was: spr┽┯ */() {
      this.spr_u201D_[0] = spreoq.spr_u2595__u252D_/* $VF was: spr▕┭ */(this.spr_u201C_, this.spr_u2031_[0], this.spr_u2018_[0], this.spr_u2031_[1], this.spr_u2018_[1], this.spr_u2031_[2], this.spr_u2018_[2]);
      this.spr_u201D_[1] = spreoq.spr_u2595__u252D_/* $VF was: spr▕┭ */(this.spr_u201C_, this.spr_u00A9_[0], this.spr_u2019_[0], this.spr_u00A9_[1], this.spr_u2019_[1], this.spr_u00A9_[2], this.spr_u2019_[2]);
      this.spr_u2026_ = false;
   }
}
