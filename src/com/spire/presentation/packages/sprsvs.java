package com.spire.presentation.packages;

public final class sprsvs extends sprlfs {
   private double spr_u2031_;

   public double spr_u2022__u2327_/* $VF was: spr•⌧ */() {
      return this.spr_u2031_;
   }

   public sprsvs() {
      this(0.0);
   }

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprsvs(this.spr_u2031_);
   }

   public void spr_u2510__u2557_/* $VF was: spr┐╗ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^W|WcSzS|\u0016`WcS4\u0016xWbCk"));
      }

      this.spr_u2031_ = d0;
   }

   public sprsvs(double d0) {
      this.spr_u2510__u2557_/* $VF was: spr┐╗ */(d0);
   }
}
