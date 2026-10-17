package com.spire.presentation.packages;

public class sprqza extends sprkza {
   private Throwable spr_u2031_;

   public sprqza(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprqza(String s) {
      super(s);
   }
}
