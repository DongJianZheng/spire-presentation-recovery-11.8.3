package com.spire.presentation.packages;

import javax.crypto.BadPaddingException;

public class sprazh extends BadPaddingException {
   private final Throwable spr_u2031_;

   public sprazh(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
