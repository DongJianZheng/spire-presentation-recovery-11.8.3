package com.spire.presentation.packages;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;

public class sprxbi extends CertPathValidatorException implements sprhy {
   private Throwable spr_u2031_;

   public sprxbi(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprxbi(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprxbi(String s, Throwable throwable, CertPath certpath, int i) {
      super(s, throwable, certpath, i);
      this.spr_u2031_ = throwable;
   }
}
