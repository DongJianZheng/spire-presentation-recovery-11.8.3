package com.spire.presentation.packages;

@sprtea
public class sprjap implements sprjt {
   private boolean spr_u201D_ = true;
   private sprvrx<String> spr_u2031_;

   @sprtea
   public boolean spr_u2580__u2516_/* $VF was: spr▀┖ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public sprvrx<String> spr_u257C__u2519_/* $VF was: spr╼┙ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprvrx<>();
      }

      return this.spr_u2031_;
   }

   @sprtea
   public void spr_u2242__u251A_/* $VF was: spr≂┚ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.clear();
         this.spr_u2031_ = null;
      }
   }

   @sprtea
   public void spr_u251D__u251A_/* $VF was: spr┝┚ */(sprvrx sprvrx) {
      this.spr_u2031_ = sprvrx;
   }
}
