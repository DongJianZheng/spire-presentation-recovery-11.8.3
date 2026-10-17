package com.spire.presentation.packages;

public class sprdlz {
   public double spr_u2020_;
   public double spr_u2026_ = Double.NaN;
   public double spr_u203C_;
   private String spr_u201D_;
   public double spr_u2031_ = Double.NaN;

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u2020_ = f;
   }

   public float spr_u3181_() {
      return (float)this.spr_u2031_;
   }

   public void spr_u25A0__u253F_/* $VF was: spr■┿ */(float f) {
      this.spr_u2026_ = f;
   }

   public void spr_u2514__u253F_/* $VF was: spr└┿ */(float f) {
      this.spr_u2031_ = f;
   }

   public float spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return (float)this.spr_u2026_;
   }

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      this.spr_u203C_ = f;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return (float)this.spr_u203C_;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return (float)this.spr_u2020_;
   }

   public void spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz sprzmz) {
      if (sprzmz != null) {
         this.spr_u2026_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("x", this.spr_u201D_, Double.NaN);
         this.spr_u2031_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("y", this.spr_u201D_, Double.NaN);
         this.spr_u2020_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("width", this.spr_u201D_, Double.NaN);
         this.spr_u203C_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("height", this.spr_u201D_, Double.NaN);
      } else {
         this.spr_u2026_ = this.spr_u2031_ = this.spr_u2020_ = this.spr_u203C_ = Double.NaN;
      }
   }

   public sprdlz() {
      this.spr_u2020_ = Double.NaN;
      this.spr_u203C_ = Double.NaN;
      this.spr_u201D_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   }

   public void spr_u251A__u2591_/* $VF was: spr┚░ */(sprzmz sprzmz) {
      if (!Double.isNaN(this.spr_u2026_) && !Double.isNaN(this.spr_u2031_) && !Double.isNaN(this.spr_u2020_) && !Double.isNaN(this.spr_u203C_)) {
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("x", this.spr_u201D_, this.spr_u2026_);
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("y", this.spr_u201D_, this.spr_u2031_);
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("width", this.spr_u201D_, this.spr_u2020_);
         sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("height", this.spr_u201D_, this.spr_u203C_);
      }
   }

   public sprdlz(sprzmz sprzmz) {
      this.spr_u2020_ = Double.NaN;
      this.spr_u203C_ = Double.NaN;
      this.spr_u201D_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
      if (sprzmz != null) {
         this.spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz);
      }
   }
}
