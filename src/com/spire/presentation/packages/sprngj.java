package com.spire.presentation.packages;

import java.security.KeyStoreException;

public class sprngj extends KeyStoreException {
   private final Exception spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprngj(String s, Exception exception) {
      super(s);
      this.spr_u2031_ = exception;
   }
}
