package com.spire.presentation.packages;

public class sprglg extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprglg(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprglg(String s) {
      this(s, null);
   }
}
