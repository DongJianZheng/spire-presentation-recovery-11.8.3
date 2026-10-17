package com.spire.presentation.packages;

public class sprmjha extends sprnaha {
   private sprvz spr_u2031_;

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprmjha(this);
   }

   

   

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      return this.spr_u257A__u2518_/* $VF was: spr╺┘ */() < this.spr_u2031_.size();
   }

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      return this.spr_u2031_.size() != 0 && this.spr_u257A__u2518_/* $VF was: spr╺┘ */() != 0
         ? (sprzzga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u257A__u2518_/* $VF was: spr╺┘ */() - 1)
         : null;
   }


   public sprmjha(com.spire.presentation.packages.sprnaha arg0, com.spire.presentation.packages.sprvz arg1) {
      com.spire.presentation.packages.sprdsa recoveredValue0 = ((com.spire.presentation.packages.sprnaha)(arg0)).spr_u2440__u2030__uFEFF__u2014_();
      super((com.spire.presentation.packages.sprdsa)(recoveredValue0));
      this.spr_u2031_ = arg1;
      return;
   }

   public sprmjha(com.spire.presentation.packages.sprvz arg0, com.spire.presentation.packages.sprdsa arg1) {
      super((com.spire.presentation.packages.sprdsa)(arg1));
      this.spr_u2031_ = arg0;
      return;
   }

   private sprmjha(com.spire.presentation.packages.sprmjha arg0) {
      super((com.spire.presentation.packages.sprnaha)(arg0));
      com.spire.presentation.packages.sprvz recoveredValue0 = ((com.spire.presentation.packages.sprmjha)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
