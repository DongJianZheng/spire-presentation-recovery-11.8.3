package com.spire.presentation.packages;

import java.io.IOException;

public class spreng extends IOException {
   private Throwable spr_u2031_;

   public spreng(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
