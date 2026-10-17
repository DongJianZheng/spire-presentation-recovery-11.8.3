package com.spire.presentation.packages;

import java.security.cert.CertificateException;

public class sprtnl extends CertificateException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprtnl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
