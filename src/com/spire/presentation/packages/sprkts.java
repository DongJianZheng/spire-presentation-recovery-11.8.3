package com.spire.presentation.packages;

public final class sprkts extends sprlfs {
   private double spr_u2031_;

   public sprkts() {
      this(0.0);
   }

   public void spr_u252D__u2026_/* $VF was: spr┭… */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\\\u001f\\\u0000X\u0019X\u001f\u001d\u0003\\\u0000XW\u001d\u001b\\\u0001H\b"));
      }

      this.spr_u2031_ = d0;
   }

   public double spr_u2159__u00B6_/* $VF was: spr⅙¶ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprkts(this.spr_u2031_);
   }

   public sprkts(double d0) {
      this.spr_u2031_ = d0;
   }
}
