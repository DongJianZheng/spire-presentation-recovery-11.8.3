package com.spire.presentation.packages;

@sprtea
public class sprxap implements sprbv {
   private String spr_u203C_;
   private sprsso spr_u201D_;
   private byte spr_u2031_ = 1;

   @sprtea
   public void spr_u2580__u2122_/* $VF was: spr▀™ */(boolean i) {
      this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF & 223 | (i ? 1 : 0) << 5);
   }

   @sprtea
   public void spr_u3028__u2516_/* $VF was: spr〨┖ */(sprsso sprsso) {
      this.spr_u201D_ = sprsso;
   }

   public sprxap() {
      this.spr_u201D_ = new sprsso();
   }

   @sprtea
   public boolean spr_u2595__u2122_/* $VF was: spr▕™ */() {
      return (this.spr_u2031_ & 255 & 32) >> 5 != 0;
   }

   @sprtea
   public sprsso spr_u2530__u2516_/* $VF was: spr┰┖ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u203C_ = s;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
   }

   @sprtea
   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u203C_;
   }
}
