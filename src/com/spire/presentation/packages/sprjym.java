package com.spire.presentation.packages;

@sprtea
public abstract class sprjym implements sprdx {
   public sprbqn spr_u2031_bqn;
   private sprdx spr_u2031_;

   @Override
   public sprdx spr_u2511__u00A9_/* $VF was: spr┑© */() {
      if (!this.spr_u2031_.spr_u2518__u00A9_/* $VF was: spr┘© */()) {
         return null;
      }

      this.spr_u2031_ = this.spr_u2031_.spr_u2511__u00A9_/* $VF was: spr┑© */();
      return this;
   }

   @Override
   public boolean spr_u2505__u00AC_/* $VF was: spr┅¬ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2505__u00AC_/* $VF was: spr┅¬ */() : false;
   }

   @sprtea
   public sprdx spr_u244A__u21A0_/* $VF was: spr⑊↠ */() {
      return this.spr_u2031_;
   }

   @Override
   public abstract Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

   public void spr_u251D__u2506_(java.lang.String arg0) {
      com.spire.presentation.packages.sprbqn recoveredValue0 = ((com.spire.presentation.packages.sprjym)(this)).spr_u2031_bqn;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprbqn recoveredValue1 = ((com.spire.presentation.packages.sprjym)(this)).spr_u2031_bqn;
         ((com.spire.presentation.packages.sprbqn)(recoveredValue1)).spr_u25A7__u2506_((java.lang.String)(arg0));
         return;
      }
   }

   @Override
   public boolean spr_u2518__u00A9_/* $VF was: spr┘© */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2518__u00A9_/* $VF was: spr┘© */() : false;
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */() != null) {
         this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u2511__u00A9_/* $VF was: spr┑© */();
      }
   }

   @Override
   public sprdx spr_u2513__u00A9_/* $VF was: spr┓© */() {
      this.spr_u2031_ = this.spr_u2031_.spr_u2513__u00A9_/* $VF was: spr┓© */();
      return this;
   }

   public sprjym(sprdx sprdx) {
      if (sprdx == null) {
         throw new NullPointerException("state");
      }

      this.spr_u2031_ = sprdx;
   }
}
