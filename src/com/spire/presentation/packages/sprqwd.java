package com.spire.presentation.packages;

import java.io.IOException;

public class sprqwd extends IOException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprqwd(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprqwd(String s) {
      super(s);
   }
}
