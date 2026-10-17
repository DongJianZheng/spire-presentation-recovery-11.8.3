package com.spire.presentation.packages;

import javax.crypto.SecretKey;

public class sprpob implements SecretKey {
   private String spr_u2031_;

   @Override
   public byte[] getEncoded() {
      return null;
   }

   @Override
   public String getFormat() {
      return null;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2031_;
   }

   public sprpob(String s) {
      this.spr_u2031_ = s;
   }
}
