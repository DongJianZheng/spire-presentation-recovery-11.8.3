package com.spire.presentation.packages;

public final class sprwaea implements sprjea {
   private final float spr_u201C_;
   private final float spr_u2018_;
   private final float spr_u2020_;
   private final float spr_u2026_;
   private final sprjea spr_u203C_;
   private final float spr_u201D_;
   private final float spr_u2031_;

   @Override
   public void spr_u250F__u2013_/* $VF was: spr┏– */(float f, float f1) {
      this.spr_u203C_.spr_u250F__u2013_/* $VF was: spr┏– */(f * this.spr_u2020_ + f1 * this.spr_u2026_ + this.spr_u201D_, f * this.spr_u2018_ + f1 * this.spr_u201C_ + this.spr_u2031_);
   }

   @Override
   public void spr_u257D__u2018_/* $VF was: spr╽‘ */(float f, float f1, float f2, float f3) {
      this.spr_u203C_
         .spr_u257D__u2018_/* $VF was: spr╽‘ */(
            f * this.spr_u2020_ + f1 * this.spr_u2026_ + this.spr_u201D_,
            f * this.spr_u2018_ + f1 * this.spr_u201C_ + this.spr_u2031_,
            f2 * this.spr_u2020_ + f3 * this.spr_u2026_ + this.spr_u201D_,
            f2 * this.spr_u2018_ + f3 * this.spr_u201C_ + this.spr_u2031_
         );
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public void spr_u21C6__u2019_/* $VF was: spr⇆’ */(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u203C_
         .spr_u21C6__u2019_/* $VF was: spr⇆’ */(
            f * this.spr_u2020_ + f1 * this.spr_u2026_ + this.spr_u201D_,
            f * this.spr_u2018_ + f1 * this.spr_u201C_ + this.spr_u2031_,
            f2 * this.spr_u2020_ + f3 * this.spr_u2026_ + this.spr_u201D_,
            f2 * this.spr_u2018_ + f3 * this.spr_u201C_ + this.spr_u2031_,
            f4 * this.spr_u2020_ + f5 * this.spr_u2026_ + this.spr_u201D_,
            f4 * this.spr_u2018_ + f5 * this.spr_u201C_ + this.spr_u2031_
         );
   }

   public sprwaea(sprjea sprjea, float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u203C_ = sprjea;
      this.spr_u2020_ = f;
      this.spr_u2026_ = f1;
      this.spr_u201D_ = f2;
      this.spr_u2018_ = f3;
      this.spr_u201C_ = f4;
      this.spr_u2031_ = f5;
   }

   @Override
   public void spr_u2243__u00A9_/* $VF was: spr≃© */(float f, float f1) {
      this.spr_u203C_.spr_u2243__u00A9_/* $VF was: spr≃© */(f * this.spr_u2020_ + f1 * this.spr_u2026_ + this.spr_u201D_, f * this.spr_u2018_ + f1 * this.spr_u201C_ + this.spr_u2031_);
   }

   @Override
   public void spr_u2509__u2018_/* $VF was: spr┉‘ */() {
      this.spr_u203C_.spr_u2509__u2018_/* $VF was: spr┉‘ */();
   }

   public long spr_u224C__u2120_/* $VF was: spr≌℠ */() {
      return 0L;
   }
}
