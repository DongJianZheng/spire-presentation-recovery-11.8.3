package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprbgg extends sprkng {
   private SecureRandom spr_u203C_;
   private sprtpk spr_u201D_;
   private spryy spr_u2031_;

   @Override
   public byte[] spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg sprnfg) throws spryhg {
      byte[] abyte = sprqkg.spr_u250F__u232B_/* $VF was: spr┏⌫ */(sprnfg);
      sprbgg sprbgg;
      if (this.spr_u203C_ == null) {
         sprbgg = this;
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u201D_);
      } else {
         sprbgg = this;
         boolean flag = true;
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(this.spr_u201D_, this.spr_u203C_));
      }

      return sprbgg.spr_u2031_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length);
   }

   public sprbgg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public sprbgg(sprddm sprddm, spryy spryy, sprtpk sprtpk) {
      super(sprddm);
      this.spr_u2031_ = spryy;
      this.spr_u201D_ = sprtpk;
   }
}
