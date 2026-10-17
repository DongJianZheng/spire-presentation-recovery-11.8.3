package com.spire.presentation.packages;

public class spreoha extends sprnaha {
   private sprzzga spr_u2031_;

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0 ? null : this.spr_u2031_;
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new spreoha(this);
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u2031_ == null) {
         return false;
      } else {
         return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0 ? this.spr_u2031_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */() : this.spr_u2031_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */();
      }
   }

   public spreoha(sprnaha sprnaha) {
      super(sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */());
      this.spr_u2031_ = sprnaha.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0 ? sprnaha.spr_u2529__u21A1__uFEFF__u2014_/* $VF was: spr┩↡﻿— */() : sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */();
      if (this.spr_u2031_ != null && this.spr_u2031_.spr_u224B__u2030_/* $VF was: spr≋‰ */()) {
         this.spr_u2031_ = this.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      } else {
         this.spr_u2031_ = null;
      }
   }
}
