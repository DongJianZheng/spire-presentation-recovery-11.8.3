package com.spire.presentation.packages;

import java.security.cert.CRLException;

public class sprxsa extends CRLException {
   public Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprxsa(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
