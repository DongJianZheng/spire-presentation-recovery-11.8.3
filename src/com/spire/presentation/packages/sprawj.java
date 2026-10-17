package com.spire.presentation.packages;

import java.security.InvalidKeyException;

public class sprawj extends InvalidKeyException {
   public final java.lang.Exception spr_u201D_;
   public final sprcvj spr_u2031_;

   public sprawj(sprcvj sprcvj, String s, Exception exception) {
      super(s);
      this.spr_u2031_ = sprcvj;
      this.spr_u201D_ = exception;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u201D_;
   }
}
