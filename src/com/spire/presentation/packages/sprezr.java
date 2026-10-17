package com.spire.presentation.packages;

public final class sprezr implements sprkq {
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public double spr_u2508__u2545_/* $VF was: spr┈╅ */() {
      return this.spr_u203C_;
   }

   public double spr_u215A__u232C_/* $VF was: spr⅚⌬ */() {
      return this.spr_u2031_;
   }

   public double spr_u2154__u232C_/* $VF was: spr⅔⌬ */() {
      return this.spr_u201D_;
   }

   public static sprezr spr_u2592__u2534_/* $VF was: spr▒┴ */() {
      return new sprezr(0.0, 0.0, 0.0);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public void spr_u253A__u2544_/* $VF was: spr┺╄ */(double d0) {
      if (!sprvws.spr_u21A0__u2557_/* $VF was: spr↠╗ */(d0)) {
         throw new IllegalArgumentException(sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":G\u0018G\u0007C\u001eC\u0018\u0006\u0004G\u0007CP\u0006\u001cG\u0006S\u000f"));
      }

      this.spr_u201D_ = d0;
   }

   public void spr_u215F__u2544_/* $VF was: spr⅟╄ */(double d0) {
      if (!sprvws.spr_u21A0__u2557_/* $VF was: spr↠╗ */(d0)) {
         throw new IllegalArgumentException(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0001\u000e\u0001\u0011\u0005\b\u0005\u000e@\u0012\u0001\u0011\u0005F@\n\u0001\u0010\u0015\u0019")
         );
      }

      this.spr_u203C_ = d0;
   }

   public void spr_u2026__u2545_/* $VF was: spr…╅ */(spriba spriba) {
      double d0 = 60000.0;
      spriba.spr_u215D__u00AE_/* $VF was: spr⅝® */(this.spr_u201D_ / d0, this.spr_u2031_ / d0, this.spr_u203C_ / d0);
   }

   public sprezr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprezr(this.spr_u2031_, this.spr_u201D_, this.spr_u203C_);
   }

   public void spr_u2550__u2545_/* $VF was: spr═╅ */(double d0) {
      if (!sprvws.spr_u21A0__u2557_/* $VF was: spr↠╗ */(d0)) {
         throw new IllegalArgumentException(sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":G\u0018G\u0007C\u001eC\u0018\u0006\u0004G\u0007CP\u0006\u001cG\u0006S\u000f"));
      }

      this.spr_u2031_ = d0;
   }

   public sprezr(double d0, double d1, double d2) {
      this.spr_u201D_ = d0;
      this.spr_u2031_ = d1;
      this.spr_u203C_ = d2;
   }
}
