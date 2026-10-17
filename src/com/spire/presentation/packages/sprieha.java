package com.spire.presentation.packages;

public class sprieha extends sprnaha {
   private sprnaha spr_u2026_;
   private sprfcga spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_;

   

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0 ? null : this.spr_u2026_.spr_u2102__u2511_/* $VF was: sprℂ┑ */();
   }

   @Override
   public String toString() {
      return sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this.spr_u2026_).spr_u2551__u250C_/* $VF was: spr║┌ */();
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u201D_) {
         return false;
      }

      sprieha sprieha = this;

      while (sprieha.spr_u2026_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         switch (this.spr_u2031_) {
            case 0:

               if (this.spr_u203C_.spr_u253D__u203C__uFEFF__u2014_/* $VF was: spr┽‼﻿— */(this.spr_u2026_) == this.spr_u2026_.spr_u201C__u21A0__uFEFF__u2014_/* $VF was: spr“↠﻿— */()) {
                  return true;
               }

               sprieha = this;
               break;
            case 5:
               Object object;
               if ((object = this.spr_u203C_.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(this.spr_u2026_)) instanceof Double) {
                  if ((Double)object == this.spr_u2026_.spr_u201C__u21A0__uFEFF__u2014_/* $VF was: spr“↠﻿— */()) {
                     return true;
                  }

                  sprieha = this;
                  break;
               }

               if (sprpyga.spr_u253F__u2018_/* $VF was: spr┿‘ */(object)) {
                  return true;
               }

               sprieha = this;
               break;
            default:
               if (this.spr_u203C_.spr_u250E__u203C__uFEFF__u2014_/* $VF was: spr┎‼﻿— */(this.spr_u2026_)) {
                  return true;
               }

               sprieha = this;
         }
      }

      this.spr_u201D_ = true;
      return false;
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprieha(this);
   }

   @Override
   public boolean spr_u2328__u21A0__uFEFF__u2014_/* $VF was: spr⌨↠﻿— */() {
      return this.spr_u2026_.spr_u2328__u21A0__uFEFF__u2014_/* $VF was: spr⌨↠﻿— */();
   }


   public sprieha(com.spire.presentation.packages.sprnaha arg0, com.spire.presentation.packages.sprfcga arg1) {
      com.spire.presentation.packages.sprdsa recoveredValue0 = ((com.spire.presentation.packages.sprnaha)(arg0)).spr_u2440__u2030__uFEFF__u2014_();
      super((com.spire.presentation.packages.sprdsa)(recoveredValue0));
      this.spr_u2026_ = arg0;
      this.spr_u203C_ = arg1;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfcga)(arg1)).spr_u257B__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprnaha)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprieha(com.spire.presentation.packages.sprieha arg0) {
      super((com.spire.presentation.packages.sprnaha)(arg0));
      com.spire.presentation.packages.sprnaha recoveredValue0 = ((com.spire.presentation.packages.sprieha)(arg0)).spr_u2026_;
      com.spire.presentation.packages.sprxxga recoveredValue1 = ((com.spire.presentation.packages.sprnaha)(recoveredValue0)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprnaha recoveredValue2 = (com.spire.presentation.packages.sprnaha)((java.lang.Object)(recoveredValue1));
      this.spr_u2026_ = recoveredValue2;
      com.spire.presentation.packages.sprfcga recoveredValue3 = ((com.spire.presentation.packages.sprieha)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprieha)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue4;
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprieha)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue5;
      return;
   }
}
