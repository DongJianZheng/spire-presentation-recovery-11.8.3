package com.spire.presentation.packages;

import java.security.cert.CertificateParsingException;

public class sprprl extends CertificateParsingException {
   private Throwable spr_u2031_;

   public sprprl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
