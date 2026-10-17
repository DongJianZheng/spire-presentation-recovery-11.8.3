package com.spire.presentation.packages;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

public class sprbyc implements sprdc {
   private final String spr_u2031_;

   @Override
   public KeyFactory spr_u2158_/* $VF was: spr⅘ */(String s) throws NoSuchProviderException, NoSuchAlgorithmException {
      return KeyFactory.getInstance(s, this.spr_u2031_);
   }

   public sprbyc(String s) {
      this.spr_u2031_ = s;
   }
}
