package com.spire.presentation.packages;

import java.io.IOException;

public class sprwue extends IOException {
   private Throwable spr_u2031_;

   public sprwue(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprwue(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
