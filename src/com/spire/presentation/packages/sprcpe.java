package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;

public class sprcpe extends CertificateEncodingException {
   public Throwable spr_u2031_;

   public sprcpe(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
