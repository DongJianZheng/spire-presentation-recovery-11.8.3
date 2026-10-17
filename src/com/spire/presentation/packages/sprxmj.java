package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;

public class sprxmj implements sprkp {
   public final java.security.Provider spr_u201D_;
   public final sprjpj spr_u2031_;

   public sprxmj(sprjpj sprjpj, Provider provider) {
      this.spr_u2031_ = sprjpj;
      this.spr_u201D_ = provider;
   }

   @Override
   public Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return this.spr_u201D_ != null ? Signature.getInstance(this.spr_u2031_.getSigAlgName(), this.spr_u201D_) : Signature.getInstance(this.spr_u2031_.getSigAlgName());
   }
}
