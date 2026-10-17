package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;

public class sprvxj {
   private SecureRandom spr_u201D_;
   private sprrr spr_u2031_ = new sprrul();

   public sprizj spr_u2535__u2013_/* $VF was: spr┵– */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }

      return new sprizj(this.spr_u201D_, this.spr_u2031_, null);
   }

   public sprvxj spr_u2509__uFEFF__u2014_/* $VF was: spr┉﻿— */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public sprvxj spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprkhi(provider);
      return this;
   }

   public sprvxj spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprxil(s);
      return this;
   }
}
