package com.spire.presentation.packages;

public class sprhxga extends sprnaha {
   private sprnaha spr_u2026_;
   private sprnaha spr_u203C_;
   private sprzzga spr_u201D_;
   private sprjnha spr_u2031_;

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprhxga(this);
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      for (sprhxga sprhxga = this;
         sprhxga.spr_u203C_ == null || !this.spr_u203C_.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
         this.spr_u203C_ = this.spr_u2031_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(this.spr_u2026_)
      ) {
         if (!this.spr_u2026_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
            return false;
         }

         sprhxga = this;
      }

      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      } else if (!this.spr_u201D_.spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */(this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */())) {
         this.spr_u201D_ = this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      return true;
   }

   

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u201D_;
   }


   private sprhxga(com.spire.presentation.packages.sprhxga arg0) {
      super((com.spire.presentation.packages.sprnaha)(arg0));
      com.spire.presentation.packages.sprjnha recoveredValue0 = ((com.spire.presentation.packages.sprhxga)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprnaha recoveredValue1 = ((com.spire.presentation.packages.sprhxga)(arg0)).spr_u2026_;
      com.spire.presentation.packages.sprxxga recoveredValue2 = ((com.spire.presentation.packages.sprnaha)(recoveredValue1)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprnaha recoveredValue3 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue2));
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.packages.sprnaha recoveredValue4 = ((com.spire.presentation.packages.sprhxga)(arg0)).spr_u203C_;
      if (recoveredValue4 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprnaha recoveredValue5 = ((com.spire.presentation.packages.sprhxga)(arg0)).spr_u203C_;
         com.spire.presentation.packages.sprxxga recoveredValue6 = ((com.spire.presentation.packages.sprnaha)(recoveredValue5)).spr_u322E__u20DE__u2013_();
         com.spire.presentation.packages.sprnaha recoveredValue7 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue6));
         this.spr_u203C_ = recoveredValue7;
         return;
      }
   }

   public sprhxga(com.spire.presentation.packages.sprnaha arg0, com.spire.presentation.packages.sprjnha arg1) {
      com.spire.presentation.packages.sprdsa recoveredValue0 = ((com.spire.presentation.packages.sprnaha)(arg0)).spr_u2440__u2030__uFEFF__u2014_();
      super((com.spire.presentation.packages.sprdsa)(recoveredValue0));
      this.spr_u2026_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
