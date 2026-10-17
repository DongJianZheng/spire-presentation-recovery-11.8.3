package com.spire.presentation.packages;

public final class sprirf {
   private final int spr_u201C_;
   private final int spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final sprlem spr_u203C_;
   private final int spr_u201D_;
   private final sprxl spr_u2031_;

   public int spr_u3027__u2042_/* $VF was: spr〧⁂ */() {
      return this.spr_u2018_;
   }

   public sprlem spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u2026__u222F_/* $VF was: spr…∯ */() {
      return this.spr_u2026_;
   }

   public int spr_u251A__u222F_/* $VF was: spr┚∯ */() {
      return this.spr_u2020_;
   }

   public int spr_u3027__u222E_/* $VF was: spr〧∮ */() {
      return this.spr_u201D_;
   }

   public int spr_u21A1__u2242_/* $VF was: spr↡≂ */() {
      return this.spr_u201C_;
   }

   public sprirf(sprlem sprlem) {
      if (sprlem == null) {
         throw new NullPointerException(sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f#n4O8l4x%+l6qe$g="));
      }

      this.spr_u203C_ = sprlem;
      sprgf sprgf;
      this.spr_u201D_ = sprvof.spr_u2122__u2242_/* $VF was: spr™≂ */(sprgf = sprljf.spr_u2121__u222F_/* $VF was: spr℡∯ */(sprlem));
      this.spr_u2018_ = 16;
      this.spr_u201C_ = (int)Math.ceil((double)(8 * this.spr_u201D_) / sprvof.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u2018_));
      this.spr_u2026_ = (int)Math.floor(sprvof.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u201C_ * (this.spr_u2018_ - 1)) / sprvof.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u2018_)) + 1;
      this.spr_u2020_ = this.spr_u201C_ + this.spr_u2026_;
      this.spr_u2031_ = spretf.spr_u232D__u222F_/* $VF was: spr⌭∯ */(sprgf.spr_u2589_/* $VF was: spr▉ */(), this.spr_u201D_, this.spr_u2018_, this.spr_u2020_);
      if (this.spr_u2031_ == null) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprxbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000 \r/\f5C'\n/\u0007a,\b'a\u0005.\u0011a\u0007(\u0004$\u00105C \u000f&\f3\n5\u000b,Ya"))
               .append(sprgf.spr_u2589_/* $VF was: spr▉ */())
               .toString()
         );
      }
   }

   public sprxl spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u2031_;
   }
}
