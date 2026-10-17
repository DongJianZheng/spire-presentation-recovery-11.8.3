package com.spire.presentation.packages;

public class sprttga extends sprkcha {
   private boolean spr_u2031_;

   

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (!this.spr_u2031_) {
         return false;
      }

      this.spr_u2031_ = false;
      return true;
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprttga(this, true);
   }

   


   public sprttga(com.spire.presentation.packages.sprzzga arg0, com.spire.presentation.packages.sprdsa arg1) {
      super((com.spire.presentation.packages.sprzzga)(arg0), (com.spire.presentation.packages.sprdsa)(arg1));
      return;
   }

   private sprttga(com.spire.presentation.packages.sprttga arg0, boolean arg1) {
      super((com.spire.presentation.packages.sprkcha)(arg0), (boolean)(((1 & 1) != 0)));
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprttga)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprttga(com.spire.presentation.packages.sprnaha arg0) {
      super((com.spire.presentation.packages.sprnaha)(arg0));
      com.spire.presentation.packages.sprzzga recoveredValue0 = ((com.spire.presentation.packages.sprkcha)(this)).spr_u203C_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprzzga)(recoveredValue0)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
