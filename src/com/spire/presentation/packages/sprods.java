package com.spire.presentation.packages;

public final class sprods extends sprlfs {
   private double spr_u201D_;
   private double spr_u2031_;

   public double spr_u2159__u00B6_/* $VF was: spr⅙¶ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprods(this.spr_u201D_, this.spr_u2031_);
   }

   public void spr_u252D__u2026_/* $VF was: spr┭… */(double d0) {
      this.spr_u201D_ = d0;
   }

   public double spr_u2502__u2520_/* $VF was: spr│┠ */() {
      return this.spr_u2031_;
   }

   public void spr_u3027__u2527_/* $VF was: spr〧┧ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(
            sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u000e\u0017\u000e\b\n\u0011\n\u0017O\u000b\u000e\b\n_O\u0013\u000e\t\u001a\u0000")
         );
      }

      this.spr_u2031_ = d0;
   }

   public sprods(double d0, double d1) {
      this.spr_u201D_ = d0;
      this.spr_u2031_ = d1;
   }
}
