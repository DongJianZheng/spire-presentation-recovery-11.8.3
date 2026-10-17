package com.spire.presentation.packages;

public class sprvvga extends sprnaha {
   private sprnaha spr_u203C_;
   private sprwvn spr_u201D_;
   private int spr_u2031_ = -1;

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprvvga(this);
   }

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      if (this.spr_u203C_ != null) {
         return this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */();
      } else {
         return this.spr_u2031_ < 0 ? null : (sprzzga)this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2031_);
      }
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u203C_ != null) {
         return this.spr_u203C_.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
      }

      if (this.spr_u2031_++ < this.spr_u201D_.size()) {
         return true;
      }

      this.spr_u2031_--;
      return false;
   }

   public sprvvga(sprnaha sprnaha) {
      super(sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */());
      sprnaha sprnahax = sprnaha;
      this.spr_u2031_ = -1;
      this.spr_u201D_ = new sprwvn();

      while (sprnahax.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         sprnahax = sprnaha;
         this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */());
      }

      this.spr_u201D_.sort(sproaha.spr_u2031_);
   }
}
