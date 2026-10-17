package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class spropg {
   private sprddm spr_u2026_;
   public sprej spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprddm spr_u2031_;

   public sprcf spr_u2326__u2326_/* $VF was: spr⌦⌦ */(spryye spryye) throws sprhjg {
      sprvm sprvm = this.spr_u253E__u232B_/* $VF was: spr┾⌫ */(this.spr_u2031_, this.spr_u2026_);
      if (this.spr_u201D_ != null) {
         boolean flag = true;
         sprvm.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(spryye, this.spr_u201D_));
      } else {
         sprvm.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, spryye);
      }

      return new sprqfg(this, sprvm);
   }

      public spropg(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2026_ = arg1;
      com.spire.presentation.packages.sprej recoveredValue0 = com.spire.presentation.packages.sprifg.spr_u201D_;
      this.spr_u203C_ = recoveredValue0;
      return;
   }


   public abstract sprvm spr_u253E__u232B_/* $VF was: spr┾⌫ */(sprddm sprddm, sprddm sprddm2) throws sprhjg;

   public spropg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public static com.spire.presentation.packages.sprddm spr_u2593__u2326_(com.spire.presentation.packages.spropg arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
