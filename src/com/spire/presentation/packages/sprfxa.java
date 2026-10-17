package com.spire.presentation.packages;

public class sprfxa extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprfxa(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprfxa(String s) {
      super(s);
   }
}
