package com.spire.presentation.packages;

public class sprbbha extends sprnaha {
   private sprnaha spr_u2018_;
   private sprjnha spr_u2020_;
   private boolean spr_u2026_;
   private sprnaha spr_u203C_;
   private sprnaha spr_u201D_;
   private spragp spr_u2031_;

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0 ? null : this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */();
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u2026_) {
         return false;
      }

      if (this.spr_u203C_ == null) {
         if (!this.spr_u201D_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
            return false;
         }

         this.spr_u203C_ = this.spr_u2020_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(this.spr_u201D_);
         this.spr_u2031_ = new spragp(spredha.spr_u2031_);
      }

      for (sprbbha sprbbha = this; !sprbbha.spr_u203C_.spr_u258A__u00AC_/* $VF was: spr▊¬ */(); this.spr_u203C_ = this.spr_u2020_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(this.spr_u201D_)) {
         if (this.spr_u2031_.size() > 0) {
            int i = this.spr_u2031_.size() - 1;
            this.spr_u203C_ = (sprnaha)this.spr_u2031_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
            this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
            break;
         }

         if (this.spr_u2018_ != null) {
            this.spr_u203C_ = this.spr_u2018_;
            this.spr_u2018_ = null;
            break;
         }

         if (!this.spr_u201D_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
            this.spr_u2026_ = true;
            return false;
         }

         sprbbha = this;
      }

      boolean flag1 = true;

      while (flag1) {
         flag1 = false;
         if (this.spr_u2018_ == null) {
            boolean flag = false;
            sprbbha sprbbhax = this;

            while (true) {
               if (sprbbhax.spr_u2018_ != null && this.spr_u2018_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
                  
                  break;
               }

               if (!this.spr_u201D_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
                  flag = true;
                  break;
               }

               sprbbhax = this;
               this.spr_u2018_ = this.spr_u2020_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(this.spr_u201D_);
            }

            if (flag) {
               this.spr_u2018_ = null;
            }
         }

         if (this.spr_u2018_ != null) {
            switch (this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322F__u20E0__uFE3B__uFEFF__u2014_/* $VF was: spr㈯⃠︻﻿— */(this.spr_u2018_.spr_u2102__u2511_/* $VF was: sprℂ┑ */())) {
               case 1:

                  this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(this.spr_u203C_, this.spr_u203C_);
                  this.spr_u203C_ = this.spr_u2018_;
                  this.spr_u2018_ = null;
                  flag1 = true;
                  break;
               case 2:
                  if (!this.spr_u2018_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
                     this.spr_u2018_ = null;
                  } else {
                     int j;
                     int k = j = this.spr_u2031_.size();
                     this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(this.spr_u2018_, this.spr_u2018_);
                     if (k != this.spr_u2031_.size()) {
                        this.spr_u2018_ = (sprnaha)this.spr_u2031_.spr_u253C__u250D_/* $VF was: spr┼┍ */(j);
                        this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(j);
                     }
                  }

                  flag1 = true;
            }
         }
      }

      return true;
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprbbha(this);
   }

   


   public sprbbha(com.spire.presentation.packages.sprnaha arg0, com.spire.presentation.packages.sprjnha arg1) {
      com.spire.presentation.packages.sprdsa recoveredValue0 = ((com.spire.presentation.packages.sprnaha)(arg0)).spr_u2440__u2030__uFEFF__u2014_();
      super((com.spire.presentation.packages.sprdsa)(recoveredValue0));
      this.spr_u201D_ = arg0;
      this.spr_u2020_ = arg1;
      return;
   }

   private sprbbha(com.spire.presentation.packages.sprbbha arg0) {
      super((com.spire.presentation.packages.sprnaha)(arg0));
      com.spire.presentation.packages.sprnaha recoveredValue0 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u201D_;
      com.spire.presentation.packages.sprxxga recoveredValue1 = ((com.spire.presentation.packages.sprnaha)(recoveredValue0)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprnaha recoveredValue2 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue1));
      this.spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprnaha recoveredValue3 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u203C_;
      if (recoveredValue3 == null) {
         com.spire.presentation.packages.sprjnha recoveredValue4 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2020_;
         this.spr_u2020_ = recoveredValue4;
         com.spire.presentation.packages.spragp recoveredValue5 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2031_;
         if (recoveredValue5 == null) {
            boolean recoveredValue6 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2026_;
            this.spr_u2026_ = recoveredValue6;
            com.spire.presentation.packages.sprnaha recoveredValue7 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
            if (recoveredValue7 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprnaha recoveredValue8 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprxxga recoveredValue9 = ((com.spire.presentation.packages.sprnaha)(recoveredValue8)).spr_u322E__u20DE__u2013_();
               com.spire.presentation.packages.sprnaha recoveredValue10 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue9));
               this.spr_u2018_ = recoveredValue10;
               return;
            }
         } else {
            com.spire.presentation.packages.spragp recoveredValue11 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2031_;
            java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.spragp)(recoveredValue11)).spr_u322E__u20DE__u2013_();
            com.spire.presentation.packages.spragp recoveredValue13 = (com.spire.presentation.packages.spragp)((java.lang.Object)(recoveredValue12));
            this.spr_u2031_ = recoveredValue13;
            boolean recoveredValue14 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2026_;
            this.spr_u2026_ = recoveredValue14;
            com.spire.presentation.packages.sprnaha recoveredValue15 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
            if (recoveredValue15 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprnaha recoveredValue16 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprxxga recoveredValue17 = ((com.spire.presentation.packages.sprnaha)(recoveredValue16)).spr_u322E__u20DE__u2013_();
               com.spire.presentation.packages.sprnaha recoveredValue18 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue17));
               this.spr_u2018_ = recoveredValue18;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprnaha recoveredValue19 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u203C_;
         com.spire.presentation.packages.sprxxga recoveredValue20 = ((com.spire.presentation.packages.sprnaha)(recoveredValue19)).spr_u322E__u20DE__u2013_();
         com.spire.presentation.packages.sprnaha recoveredValue21 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue20));
         this.spr_u203C_ = recoveredValue21;
         com.spire.presentation.packages.sprjnha recoveredValue22 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2020_;
         this.spr_u2020_ = recoveredValue22;
         com.spire.presentation.packages.spragp recoveredValue23 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2031_;
         if (recoveredValue23 == null) {
            boolean recoveredValue24 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2026_;
            this.spr_u2026_ = recoveredValue24;
            com.spire.presentation.packages.sprnaha recoveredValue25 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
            if (recoveredValue25 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprnaha recoveredValue26 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprxxga recoveredValue27 = ((com.spire.presentation.packages.sprnaha)(recoveredValue26)).spr_u322E__u20DE__u2013_();
               com.spire.presentation.packages.sprnaha recoveredValue28 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue27));
               this.spr_u2018_ = recoveredValue28;
               return;
            }
         } else {
            com.spire.presentation.packages.spragp recoveredValue29 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2031_;
            java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.spragp)(recoveredValue29)).spr_u322E__u20DE__u2013_();
            com.spire.presentation.packages.spragp recoveredValue31 = (com.spire.presentation.packages.spragp)((java.lang.Object)(recoveredValue30));
            this.spr_u2031_ = recoveredValue31;
            boolean recoveredValue32 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2026_;
            this.spr_u2026_ = recoveredValue32;
            com.spire.presentation.packages.sprnaha recoveredValue33 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
            if (recoveredValue33 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprnaha recoveredValue34 = ((com.spire.presentation.packages.sprbbha)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprxxga recoveredValue35 = ((com.spire.presentation.packages.sprnaha)(recoveredValue34)).spr_u322E__u20DE__u2013_();
               com.spire.presentation.packages.sprnaha recoveredValue36 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue35));
               this.spr_u2018_ = recoveredValue36;
               return;
            }
         }
      }
   }
}
