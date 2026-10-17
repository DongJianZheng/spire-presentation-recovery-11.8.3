package com.spire.presentation.packages;

import java.security.InvalidKeyException;

public class sprshi extends InvalidKeyException {
   private final Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprshi(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
