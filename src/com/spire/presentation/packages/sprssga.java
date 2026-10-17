package com.spire.presentation.packages;

public class sprssga {
   private String spr_u203C_;
   private int spr_u201D_ = 0;
   private int spr_u2031_;

   public String spr_u2584__u203B__uFEFF__u2014_/* $VF was: spr▄※﻿— */(boolean i) {
      sprssga sprssga = this;
      int j = this.spr_u201D_;

      while (sprssga.spr_u201D_ < this.spr_u2031_ && sprmbka.spr_u25A1__u2446__uFEFF__u2014_/* $VF was: spr□⑆﻿— */(this.spr_u203C_, this.spr_u201D_) == i) {
         sprssga = this;
         this.spr_u201D_++;
      }

      return this.spr_u201D_ == j ? null : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u203C_, j, this.spr_u201D_ - j);
   }

   public sprssga(String s) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = s.length();
   }
}
