package com.spire.presentation.packages;

public final class sprfzr extends sprtbs {
   private double spr_u2031_;

   public void spr_u258E__u250F_/* $VF was: spr▎┏ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("_X}Xb\\{\\}\u0019aXb\\5\u0019yXcLj"));
      }

      this.spr_u2031_ = d0;
   }

   public sprfzr(double d0) {
      this.spr_u258E__u250F_/* $VF was: spr▎┏ */(d0);
   }

   public double spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprtbs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprfzr(this.spr_u2031_);
   }
}
