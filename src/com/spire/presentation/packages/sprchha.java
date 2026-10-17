package com.spire.presentation.packages;


import com.spire.presentation.packages.sprkcha;
import com.spire.presentation.packages.sprnaha;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxxga;
import com.spire.presentation.packages.sprzzga;
public class sprchha extends sprkcha {
   private sprzzga spr_u2026_;
   private sprwvn spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u2510__u21AE__uFEFF__u2014_/* $VF was: spr┐↮﻿— */();
      }

      return this.spr_u201D_.size() + 1;
   }

   public sprchha(sprnaha sprnaha) {
      super(sprnaha);
      this.spr_u2026_ = sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   @Override
   public boolean spr_u2328__u21A0__uFEFF__u2014_/* $VF was: spr⌨↠﻿— */() {
      return true;
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u201D_ == null) {
         this.spr_u2510__u21AE__uFEFF__u2014_/* $VF was: spr┐↮﻿— */();
      }

      if (this.spr_u2031_ == -1) {
         return false;
      } else if (this.spr_u2031_-- == 0) {
         this.spr_u203C_.spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */(this.spr_u2026_);
         return true;
      } else {
         this.spr_u203C_.spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */((sprzzga)this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2031_));
         return true;
      }
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprchha(this);
   }

   private /* synthetic */ void spr_u2510__u21AE__uFEFF__u2014_() {
        sprzzga sprzzga2;
        this.spr_u201D_ = new sprwvn();
        sprzzga sprzzga3 = sprzzga2 = this.spr_u2026_.spr_u322E__u20DE__u2013_();
        while (sprzzga3.spr_u2586__u2122_() != 0 && sprzzga2.spr_u322B__u20E1__u06E9__uFEFF__u2014_()) {
            sprzzga sprzzga4 = sprzzga2;
            sprzzga3 = sprzzga4;
            this.spr_u201D_.spr_u3028__u00AC_((Object)sprzzga4.spr_u322E__u20DE__u2013_());
        }
        this.spr_u2031_ = this.spr_u201D_.size();
    }
}
