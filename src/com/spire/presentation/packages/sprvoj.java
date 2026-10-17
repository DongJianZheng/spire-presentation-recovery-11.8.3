package com.spire.presentation.packages;

import java.security.cert.CRLException;

public class sprvoj extends CRLException {
   private final Throwable spr_u2031_;

   public sprvoj(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprvoj(Throwable throwable) {
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
