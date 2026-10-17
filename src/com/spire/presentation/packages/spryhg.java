package com.spire.presentation.packages;

public class spryhg extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public spryhg(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public spryhg(String s) {
      super(s);
   }
}
