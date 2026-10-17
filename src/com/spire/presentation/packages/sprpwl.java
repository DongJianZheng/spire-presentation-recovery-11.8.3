package com.spire.presentation.packages;

public class sprpwl extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprpwl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprpwl(String s) {
      super(s);
   }
}
