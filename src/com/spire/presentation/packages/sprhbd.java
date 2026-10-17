package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;

public class sprhbd extends sprtuc {
   private final Provider spr_u2031_;

   @Override
   public Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchAlgorithmException {
      return Signature.getInstance(s, this.spr_u2031_);
   }

   public sprhbd(Provider provider) {
      this.spr_u2031_ = provider;
   }
}
