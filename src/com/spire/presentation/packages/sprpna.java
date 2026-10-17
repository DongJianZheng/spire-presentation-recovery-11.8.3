package com.spire.presentation.packages;

public class sprpna extends Exception {
   public Throwable spr_u2031_;

   public sprpna(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
