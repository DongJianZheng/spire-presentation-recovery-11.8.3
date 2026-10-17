package com.spire.presentation.packages;

@sprtea
public final class sprdjn {
   public double spr_u2020_;
   public double spr_u2026_;
   public double spr_u203C_;
   public static sprdjn spr_u201D_ = new sprdjn(0.0, 0.0);
   public double spr_u2031_;

   public sprdjn() {
   }

   public sprdjn(double d0, double d1, double d2, double d3) {
      this.spr_u203C_ = d0;
      this.spr_u2020_ = d1;
      this.spr_u2031_ = d3;
      this.spr_u2026_ = d2;
   }

   public sprdjn(double d0, double d1) {
      this.spr_u203C_ = d0;
      this.spr_u2020_ = d1;
      this.spr_u2031_ = 0.0;
      this.spr_u2026_ = 0.0;
   }
}
