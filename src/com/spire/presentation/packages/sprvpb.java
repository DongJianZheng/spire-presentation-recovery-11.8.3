package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;

public class sprvpb extends CertificateEncodingException implements sprcc {
   private Throwable spr_u2031_;

   public sprvpb(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
