package com.spire.presentation.packages;

public class sprhbn extends IllegalStateException {
   private Throwable spr_u2031_;

   public sprhbn(String s) {
      super(s);
   }

   public sprhbn(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
