package com.spire.presentation.packages;

public class sprhtl extends RuntimeException {
   private Throwable spr_u2031_;

   public sprhtl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
