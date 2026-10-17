package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;

public class sprihk extends sprehk {
   private final String spr_u2031_;

   public sprihk(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchProviderException, NoSuchAlgorithmException {
      return Signature.getInstance(s, this.spr_u2031_);
   }
}
