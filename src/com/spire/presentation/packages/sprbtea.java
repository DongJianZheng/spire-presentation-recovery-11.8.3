package com.spire.presentation.packages;

public class sprbtea implements sprfja {
   private final sprmafa spr_u2026_;
   private final int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprbtea(sprmafa sprmafa, int i, int j) {
      this.spr_u203C_ = j;
      this.spr_u2026_ = sprmafa;
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
   }

   @Override
   public void spr_u2518__u2018_/* $VF was: spr┘‘ */(int i) {
      this.spr_u2031_ -= i;
      if (this.spr_u2031_ == 0) {
         this.spr_u2026_.spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u203C_, this.spr_u201D_));
         this.spr_u201D_ = this.spr_u201D_ - this.spr_u203C_;
         if (this.spr_u201D_ > 0) {
            this.spr_u2031_ = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u203C_, this.spr_u201D_);
            this.spr_u2026_.spr_u2021__u2122__uFEFF__u2014_/* $VF was: spr‡™﻿— */();
         }
      }
   }

   @Override
   public void spr_u215E__u2018_/* $VF was: spr⅞‘ */() {
      this.spr_u2518__u2018_/* $VF was: spr┘‘ */(1);
   }

   @Override
   public void spr_u251B__u2019_/* $VF was: spr┛’ */(byte[] abyte, int i) {
      this.spr_u2026_.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte, i);
   }
}
