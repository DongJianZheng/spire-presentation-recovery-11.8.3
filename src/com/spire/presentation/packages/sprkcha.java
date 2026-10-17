package com.spire.presentation.packages;

public abstract class sprkcha extends sprnaha {
   public sprzzga spr_u203C_;
   public sprzzga spr_u201D_;
   private boolean spr_u2031_;

   public sprkcha(sprkcha sprkcha, boolean i) {
      super(sprkcha);
      if (sprkcha.spr_u203C_ != null) {
         this.spr_u203C_ = i ? sprkcha.spr_u203C_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() : sprkcha.spr_u203C_;
      }

      this.spr_u2031_ = sprkcha.spr_u2031_;
   }

   @Override
   public sprzzga spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      if (this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0) {
         return null;
      }

      this.spr_u201D_ = this.spr_u203C_;
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      if (this.spr_u2031_) {
         if (this.spr_u203C_ == null) {
            return false;
         }

         this.spr_u2031_ = false;
         super.spr_u252A__u2508_/* $VF was: spr┪┈ */(1);
         return true;
      } else {
         return super.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
      }
   }

   public sprkcha(sprzzga sprzzga, sprdsa sprdsa) {
      super(sprdsa);
      this.spr_u203C_ = sprzzga.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   public sprkcha(sprnaha sprnaha) {
      super(sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */());
      if (sprnaha.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0) {
         this.spr_u2031_ = true;
         sprnaha.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
      }

      if (sprnaha.spr_u257A__u2518_/* $VF was: spr╺┘ */() > 0) {
         this.spr_u203C_ = sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }
   }
}
