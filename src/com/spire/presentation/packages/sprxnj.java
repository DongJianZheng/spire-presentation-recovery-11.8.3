package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;

public class sprxnj implements sprkp {
   public final sprjpj spr_u201D_;
   public final java.lang.String spr_u2031_;

   public sprxnj(sprjpj sprjpj, String s) {
      this.spr_u201D_ = sprjpj;
      this.spr_u2031_ = s;
   }

   @Override
   public Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return this.spr_u2031_ != null ? Signature.getInstance(s, this.spr_u2031_) : Signature.getInstance(s);
   }
}
