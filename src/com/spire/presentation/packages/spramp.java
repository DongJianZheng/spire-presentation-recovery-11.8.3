package com.spire.presentation.packages;

@sprtea
public final class spramp {
   private int spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_;

   public void spr_u2021__u2506_/* $VF was: spr‡┆ */(float f) {
      this.spr_u203C_ = f;
   }

   public int spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2026_;
   }

   public float spr_u2030__u2328_/* $VF was: spr‰⌨ */() {
      return this.spr_u201D_;
   }

   public spramp(sprwbp sprwbp) {
      this.spr_u2026_ = sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */();
      this.spr_u2031_ = 0.0F;
      this.spr_u201D_ = 0.0F;
      this.spr_u203C_ = 0.0F;
      float f = sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
      float f1 = sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */();
      float f2 = sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
      float f3;
      if (!((f3 = sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(f, sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(f1, f2))) <= 0.0F)) {
         float f5;
         spramp spramp;
         label29: {
            float f4 = sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(f, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(f1, f2));
            f5 = f3 - f4;
            if (f3 > f4) {
               if (f1 == f3) {
                  spramp = this;
                  this.spr_u2031_ = (f2 - f) / f5 * 60.0F + 120.0F;
               } else if (f2 == f3) {
                  spramp = this;
                  this.spr_u2031_ = (f - f1) / f5 * 60.0F + 240.0F;
               } else if (f2 > f1) {
                  this.spr_u2031_ = (f1 - f2) / f5 * 60.0F + 360.0F;
                  spramp = this;
               } else {
                  this.spr_u2031_ = (f1 - f2) / f5 * 60.0F;
                  spramp = this;
               }

               if (spramp.spr_u2031_ < 0.0F) {
                  spramp = this;
                  this.spr_u2031_ += 360.0F;
                  break label29;
               }
            } else {
               this.spr_u2031_ = 0.0F;
            }

            spramp = this;
         }

         spramp.spr_u2031_ *= 0.7083333F;
         this.spr_u201D_ = f5 / f3 * 255.0F;
         this.spr_u203C_ = f3;
      }
   }

   public sprwbp spr_u2153__u2527_/* $VF was: spr⅓┧ */() {
      double d0 = this.spr_u203C_;
      double d1 = this.spr_u203C_;
      double d2 = this.spr_u203C_;
      if (this.spr_u201D_ != 0.0F) {
         double d3 = this.spr_u203C_;
         double d4 = this.spr_u203C_ * this.spr_u201D_ / 255.0F;
         double d5 = this.spr_u203C_ - d4;
         double d6;
         if ((d6 = this.spr_u2031_ * 360.0F / 255.0F) < 60.0) {
            d0 = d3;
            d1 = d6 * d4 / 60.0 + d5;
            d2 = d5;
         } else if (d6 < 120.0) {
            d0 = -(d6 - 120.0) * d4 / 60.0 + d5;
            d1 = d3;
            d2 = d5;
         } else if (d6 < 180.0) {
            d0 = d5;
            d1 = d3;
            d2 = (d6 - 120.0) * d4 / 60.0 + d5;
         } else if (d6 < 240.0) {
            d0 = d5;
            d1 = -(d6 - 240.0) * d4 / 60.0 + d5;
            d2 = d3;
         } else if (d6 < 300.0) {
            d0 = (d6 - 240.0) * d4 / 60.0 + d5;
            d1 = d5;
            d2 = d3;
         } else if (d6 <= 360.0) {
            d0 = d3;
            d1 = d5;
            d2 = -(d6 - 360.0) * d4 / 60.0 + d5;
         } else {
            d0 = 0.0;
            d1 = 0.0;
            d2 = 0.0;
         }
      }

      return new sprwbp(
         this.spr_u2026_,
         spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(spryxp.spr_u2447__u252B_/* $VF was: spr⑇┫ */(d0, 0.0, 255.0)),
         spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(spryxp.spr_u2447__u252B_/* $VF was: spr⑇┫ */(d1, 0.0, 255.0)),
         spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(spryxp.spr_u2447__u252B_/* $VF was: spr⑇┫ */(d2, 0.0, 255.0))
      );
   }

   public float spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2031_;
   }

   public static sprwbp spr_u251B__u2520_/* $VF was: spr┛┠ */(sprwbp sprwbp, float f) {
      spramp spramp = new spramp(sprwbp);
      spramp.spr_u203C_ += f;
      spramp.spr_u203C_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(spramp.spr_u203C_, 0.0F, 255.0F);
      return spramp.spr_u2153__u2527_/* $VF was: spr⅓┧ */();
   }

   public static sprwbp spr_u2589__u2527_/* $VF was: spr▉┧ */(sprwbp sprwbp, float f) {
      spramp spramp = new spramp(sprwbp);
      spramp.spr_u2031_ += f;
      spramp.spr_u2031_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(spramp.spr_u2031_, 0.0F, 255.0F);
      return spramp.spr_u2153__u2527_/* $VF was: spr⅓┧ */();
   }

   public spramp() {
   }

   public spramp(float f, float f1, float f2) {
      this.spr_u2026_ = 255;
      this.spr_u2031_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(f, 0.0F, 255.0F);
      this.spr_u201D_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(f1, 0.0F, 255.0F);
      this.spr_u203C_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(f2, 0.0F, 255.0F);
   }

   public spramp(int i, float f, float f1, float f2) {
      this.spr_u2026_ = i;
      this.spr_u2031_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(f, 0.0F, 255.0F);
      this.spr_u201D_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(f1, 0.0F, 255.0F);
      this.spr_u203C_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(f2, 0.0F, 255.0F);
   }

   public float spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u203C_;
   }

   public static sprwbp spr_u2557__u2527_/* $VF was: spr╗┧ */(sprwbp sprwbp, float f) {
      spramp spramp = new spramp(sprwbp);
      spramp.spr_u201D_ += f;
      spramp.spr_u201D_ = spryxp.spr_u253A__u2523_/* $VF was: spr┺┣ */(spramp.spr_u201D_, 0.0F, 255.0F);
      return spramp.spr_u2153__u2527_/* $VF was: spr⅓┧ */();
   }
}
