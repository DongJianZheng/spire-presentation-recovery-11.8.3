package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;

public class sprvkj extends CertificateEncodingException {
   private final Throwable spr_u2031_;

   public sprvkj(Throwable throwable) {
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
