package com.spire.presentation.packages;

public class sprjpea implements sprfja {
   private int spr_u2026_;
   private int spr_u203C_;
   private final sprkqea spr_u201D_;
   private final int spr_u2031_;

   public sprjpea(sprkqea sprkqea, int i, int j) {
      this.spr_u201D_ = sprkqea;
      this.spr_u2031_ = j;
      this.spr_u2026_ = i;
      this.spr_u203C_ = j;
   }

   @Override
   public void spr_u2518__u2018_/* $VF was: spr┘‘ */(int i) {
      this.spr_u203C_ -= i;
      if (this.spr_u203C_ == 0) {
         int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2031_, this.spr_u2026_);
         this.spr_u201D_.spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(j);
         this.spr_u2026_ -= j;
         if (this.spr_u2026_ > 0) {
            this.spr_u203C_ = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2031_, this.spr_u2026_);
            this.spr_u201D_.spr_u2021__u2122__uFEFF__u2014_/* $VF was: spr‡™﻿— */();
         }
      }
   }

   @Override
   public void spr_u215E__u2018_/* $VF was: spr⅞‘ */() {
      this.spr_u2518__u2018_/* $VF was: spr┘‘ */(this.spr_u2031_);
   }

   @Override
   public void spr_u251B__u2019_/* $VF was: spr┛’ */(byte[] abyte, int i) {
      this.spr_u201D_.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte, i);
   }
}
