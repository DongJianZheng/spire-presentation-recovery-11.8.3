package com.spire.presentation.packages;

import java.security.cert.CertificateException;

public class sprpkj extends CertificateException {
   private Throwable spr_u2031_;

   public sprpkj(Throwable throwable) {
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprpkj(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
