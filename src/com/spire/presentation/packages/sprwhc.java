package com.spire.presentation.packages;

import java.security.cert.CertificateException;

public class sprwhc extends CertificateException {
   private Throwable spr_u201D_;
   public final com.spire.presentation.packages.sprpqc spr_u2031_;

   public sprwhc(sprpqc sprpqc, String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = sprpqc;
      this.spr_u201D_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u201D_;
   }

   public sprwhc(sprpqc sprpqc, Throwable throwable) {
      this.spr_u2031_ = sprpqc;
      this.spr_u201D_ = throwable;
   }
}
