package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;

public class sprjjj implements sprkp {
   public final java.security.Provider spr_u201D_;
   public final sprgoj spr_u2031_;

   public sprjjj(sprgoj sprgoj, Provider provider) {
      this.spr_u2031_ = sprgoj;
      this.spr_u201D_ = provider;
   }

   @Override
   public Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchAlgorithmException {
      return this.spr_u201D_ != null ? Signature.getInstance(s, this.spr_u201D_) : Signature.getInstance(s);
   }
}
