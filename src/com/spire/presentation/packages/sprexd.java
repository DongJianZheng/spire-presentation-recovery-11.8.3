package com.spire.presentation.packages;

public class sprexd extends Exception {
   private Throwable spr_u2031_;

   public sprexd(String s) {
      super(s);
   }

   public sprexd(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
