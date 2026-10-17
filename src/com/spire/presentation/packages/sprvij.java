package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;

public class sprvij implements sprkp {
   public final java.lang.String spr_u201D_;
   public final sprgoj spr_u2031_;

   public sprvij(sprgoj sprgoj, String s) {
      this.spr_u2031_ = sprgoj;
      this.spr_u201D_ = s;
   }

   @Override
   public Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return this.spr_u201D_ != null ? Signature.getInstance(s, this.spr_u201D_) : Signature.getInstance(s);
   }
}
