package com.spire.presentation.packages;

public final class spryss extends sprlfs {
   private double spr_u2031_;

   public double spr_u25A6__u2527_/* $VF was: spr▦┧ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new spryss(this.spr_u2031_);
   }

   public spryss() {
      this(0.0);
   }

   public spryss(double d0) {
      this.spr_u2535__u2547_/* $VF was: spr┵╇ */(d0);
   }

   public void spr_u2535__u2547_/* $VF was: spr┵╇ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(
            sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0000\u0019\u0000\u0006\u0004\u001f\u0004\u0019A\u0005\u0000\u0006\u0004QA\u001d\u0000\u0007\u0014\u000e")
         );
      }

      this.spr_u2031_ = d0;
   }
}
