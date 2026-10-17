package com.spire.presentation.packages;

public class sprxoz {
   public double spr_u2020_ = Double.NaN;
   public double spr_u2026_;
   private String spr_u203C_;
   public double spr_u201D_;
   public double spr_u2031_ = Double.NaN;

   public void spr_u251A__u2591_/* $VF was: spr┚░ */(sprzmz sprzmz) {
      if (!Double.isNaN(this.spr_u2020_) && !Double.isNaN(this.spr_u2031_) && !Double.isNaN(this.spr_u2026_) && !Double.isNaN(this.spr_u201D_)) {
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("x1", this.spr_u203C_, this.spr_u2020_);
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("y1", this.spr_u203C_, this.spr_u2031_);
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("x2", this.spr_u203C_, this.spr_u2026_);
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("y2", this.spr_u203C_, this.spr_u201D_);
      }
   }

   public double spr_u2528__uFE3C_/* $VF was: spr┨︼ */() {
      return this.spr_u2031_;
   }

   public void spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz sprzmz) {
      if (sprzmz != null) {
         this.spr_u2020_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("x1", this.spr_u203C_, Double.NaN);
         this.spr_u2031_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("y1", this.spr_u203C_, Double.NaN);
         this.spr_u2026_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("x2", this.spr_u203C_, Double.NaN);
         this.spr_u201D_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("y2", this.spr_u203C_, Double.NaN);
      } else {
         this.spr_u2020_ = this.spr_u2031_ = this.spr_u2026_ = this.spr_u201D_ = Double.NaN;
      }
   }

   public double spr_u25A2__uFE3B_/* $VF was: spr▢︻ */() {
      return this.spr_u2020_;
   }

   public void spr_u232B__u252C_/* $VF was: spr⌫┬ */(double d0) {
      this.spr_u2031_ = d0;
   }

   public sprxoz(sprzmz sprzmz) {
      this.spr_u2026_ = Double.NaN;
      this.spr_u201D_ = Double.NaN;
      this.spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
      if (sprzmz != null) {
         this.spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz);
      }
   }

   public double spr_u252B__uFE3C_/* $VF was: spr┫︼ */() {
      return this.spr_u2026_;
   }

   public sprxoz() {
      this.spr_u2026_ = Double.NaN;
      this.spr_u201D_ = Double.NaN;
      this.spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   }

   public void spr_u2535__u252D_/* $VF was: spr┵┭ */(double d0) {
      this.spr_u2020_ = d0;
   }

   public void spr_u2590__u252C_/* $VF was: spr▐┬ */(double d0) {
      this.spr_u2026_ = d0;
   }

   public double spr_u2584__uFE3B_/* $VF was: spr▄︻ */() {
      return this.spr_u201D_;
   }

   public void spr_u2550__u252C_/* $VF was: spr═┬ */(double d0) {
      this.spr_u201D_ = d0;
   }
}
