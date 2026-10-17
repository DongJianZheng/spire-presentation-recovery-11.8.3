package com.spire.presentation.packages;

public class sprzza extends RuntimeException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprzza(String s) {
      super(s);
   }

   public sprzza(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
