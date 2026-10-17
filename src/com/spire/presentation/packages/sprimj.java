package com.spire.presentation.packages;

import java.security.InvalidKeyException;

public class sprimj extends InvalidKeyException {
   public final java.lang.Exception spr_u201D_;
   public final sprukj spr_u2031_;

   public sprimj(sprukj sprukj, String s, Exception exception) {
      super(s);
      this.spr_u2031_ = sprukj;
      this.spr_u201D_ = exception;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u201D_;
   }
}
