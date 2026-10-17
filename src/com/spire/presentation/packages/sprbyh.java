package com.spire.presentation.packages;

import java.security.cert.CRLException;

public class sprbyh extends CRLException {
   public Throwable spr_u2031_;

   public sprbyh(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
