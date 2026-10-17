package com.spire.presentation.packages;

public class sprbvea implements sprfja {
   private final int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private final sprnrea spr_u2031_;

   @Override
   public void spr_u215E__u2018_/* $VF was: spr⅞‘ */() {
      this.spr_u2518__u2018_/* $VF was: spr┘‘ */(this.spr_u2026_);
   }

   @Override
   public void spr_u251B__u2019_/* $VF was: spr┛’ */(byte[] abyte, int i) {
      this.spr_u2031_.spr_u251B__u2019_/* $VF was: spr┛’ */(abyte, i);
   }

   public sprbvea(sprnrea sprnrea, int i, int j) {
      this.spr_u2026_ = j;
      this.spr_u2031_ = sprnrea;
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
   }

   @Override
   public void spr_u2518__u2018_/* $VF was: spr┘‘ */(int i) {
      this.spr_u201D_ -= i;
      if (this.spr_u201D_ == 0) {
         int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2026_, this.spr_u203C_);
         this.spr_u2031_.spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(j);
         this.spr_u203C_ -= j;
         if (this.spr_u203C_ > 0) {
            this.spr_u201D_ = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2026_, this.spr_u203C_);
            this.spr_u2031_.spr_u2021__u2122__uFEFF__u2014_/* $VF was: spr‡™﻿— */();
         }
      }
   }
}
