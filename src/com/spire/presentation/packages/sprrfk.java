package com.spire.presentation.packages;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;

public class sprrfk implements spryo {
   private final Provider spr_u2031_;

   @Override
   public KeyFactory spr_u2158_/* $VF was: spr⅘ */(String s) throws NoSuchAlgorithmException {
      return KeyFactory.getInstance(s, this.spr_u2031_);
   }

   public sprrfk(Provider provider) {
      this.spr_u2031_ = provider;
   }
}
