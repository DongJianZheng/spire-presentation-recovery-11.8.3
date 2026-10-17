package com.spire.presentation.packages;

import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;

public class sprmsb extends CertPathBuilderException implements sprcc {
   private Throwable spr_u2031_;

   public sprmsb(String s, Throwable throwable, CertPath certpath, int i) {
      super(s, throwable);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprmsb(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
