package com.spire.presentation.packages;

public class sprxyga extends sprnaha {
   private boolean spr_u2020_;
   private sprzzga spr_u2026_;
   private sprnaha spr_u203C_;
   private boolean spr_u201D_;
   private sprnaha spr_u2031_;

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() > 0 ? this.spr_u2026_ : null;
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprxyga(this);
   }

   

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (!this.spr_u201D_) {
         this.spr_u201D_ = this.spr_u203C_.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
      }

      if (!this.spr_u2020_) {
         this.spr_u2020_ = this.spr_u2031_.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
      }

      if (!this.spr_u201D_ && !this.spr_u2020_) {
         return false;
      }

      if (!this.spr_u2020_) {
         this.spr_u201D_ = false;
         this.spr_u252B__u21A0__uFEFF__u2014_/* $VF was: spr┫↠﻿— */(this.spr_u203C_);
         return true;
      }

      if (!this.spr_u201D_) {
         this.spr_u2020_ = false;
         this.spr_u252B__u21A0__uFEFF__u2014_/* $VF was: spr┫↠﻿— */(this.spr_u2031_);
         return true;
      }

      switch (this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322F__u20E0__uFE3B__uFEFF__u2014_/* $VF was: spr㈯⃠︻﻿— */(this.spr_u2031_.spr_u2102__u2511_/* $VF was: sprℂ┑ */())) {
         case 0:
         case 3:

            this.spr_u201D_ = false;
            this.spr_u252B__u21A0__uFEFF__u2014_/* $VF was: spr┫↠﻿— */(this.spr_u203C_);
            return true;
         case 1:
            this.spr_u2020_ = false;
            this.spr_u252B__u21A0__uFEFF__u2014_/* $VF was: spr┫↠﻿— */(this.spr_u2031_);
            return true;
         case 2:
            this.spr_u201D_ = this.spr_u2020_ = false;
            this.spr_u252B__u21A0__uFEFF__u2014_/* $VF was: spr┫↠﻿— */(this.spr_u2031_);
            return true;
         default:
            throw new spreica(sprwcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("D7x*{;71x+77v/g:yq"));
      }
   }

   private void spr_u252B__u21A0__uFEFF__u2014_(sprxxga arg0) {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = arg0.spr_u2102__u2511_().spr_u322E__u20DE__u2013_();
      } else {
         if (!this.spr_u2026_.spr_u2530__u06E9__uFEFF__u2014_(arg0.spr_u2102__u2511_())) {
            this.spr_u2026_ = arg0.spr_u2102__u2511_().spr_u322E__u20DE__u2013_();
         }

      }
   }


   private sprxyga(com.spire.presentation.packages.sprxyga arg0) {
      super((com.spire.presentation.packages.sprnaha)(arg0));
      com.spire.presentation.packages.sprnaha recoveredValue0 = ((com.spire.presentation.packages.sprxyga)(arg0)).spr_u203C_;
      com.spire.presentation.packages.sprxxga recoveredValue1 = ((com.spire.presentation.packages.sprnaha)(recoveredValue0)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprnaha recoveredValue2 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue1));
      this.spr_u203C_ = recoveredValue2;
      com.spire.presentation.packages.sprnaha recoveredValue3 = ((com.spire.presentation.packages.sprxyga)(arg0)).spr_u2031_;
      com.spire.presentation.packages.sprxxga recoveredValue4 = ((com.spire.presentation.packages.sprnaha)(recoveredValue3)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprnaha recoveredValue5 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprxyga)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue6;
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprxyga)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue7;
      com.spire.presentation.packages.sprzzga recoveredValue8 = ((com.spire.presentation.packages.sprxyga)(arg0)).spr_u2026_;
      if (recoveredValue8 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprzzga recoveredValue9 = ((com.spire.presentation.packages.sprxyga)(arg0)).spr_u2026_;
         com.spire.presentation.packages.sprzzga recoveredValue10 = ((com.spire.presentation.packages.sprzzga)(recoveredValue9)).spr_u322E__u20DE__u2013_();
         this.spr_u2026_ = recoveredValue10;
         return;
      }
   }

   public sprxyga(com.spire.presentation.packages.sprnaha arg0, com.spire.presentation.packages.sprnaha arg1, com.spire.presentation.packages.sprnaha arg2) {
      com.spire.presentation.packages.sprdsa recoveredValue0 = ((com.spire.presentation.packages.sprnaha)(arg0)).spr_u2440__u2030__uFEFF__u2014_();
      super((com.spire.presentation.packages.sprdsa)(recoveredValue0));
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }
}
