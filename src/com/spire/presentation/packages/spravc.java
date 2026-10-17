package com.spire.presentation.packages;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;

public class spravc implements sprdc {
   private final Provider spr_u2031_;

   public spravc(Provider provider) {
      this.spr_u2031_ = provider;
   }

   @Override
   public KeyFactory spr_u2158_/* $VF was: spr⅘ */(String s) throws NoSuchAlgorithmException {
      return KeyFactory.getInstance(s, this.spr_u2031_);
   }
}
