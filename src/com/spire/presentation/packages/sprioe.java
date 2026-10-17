package com.spire.presentation.packages;

public class sprioe extends IllegalStateException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprioe(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
