package com.spire.presentation.packages;

public class sprzwl extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprzwl(String s) {
      super(s);
   }

   public sprzwl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
