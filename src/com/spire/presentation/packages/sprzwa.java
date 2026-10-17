package com.spire.presentation.packages;

public class sprzwa extends RuntimeException {
   private Throwable spr_u2031_;

   public sprzwa(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
