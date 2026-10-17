package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;

public class sprjfi extends CertificateEncodingException implements sprhy {
   private Throwable spr_u2031_;

   public sprjfi(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
