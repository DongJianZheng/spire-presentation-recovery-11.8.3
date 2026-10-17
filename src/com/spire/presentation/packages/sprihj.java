package com.spire.presentation.packages;

import java.security.KeyStoreException;

public class sprihj extends KeyStoreException {
   private final Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprihj(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
