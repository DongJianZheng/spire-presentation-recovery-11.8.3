package com.spire.presentation.packages;

import java.io.IOException;

public class sprpcb extends IOException {
   private Throwable spr_u2031_;

   public sprpcb(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprpcb(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
