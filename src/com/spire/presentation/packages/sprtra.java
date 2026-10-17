package com.spire.presentation.packages;

public class sprtra extends IllegalStateException {
   private Throwable spr_u2031_;

   public sprtra(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
