package com.spire.presentation.packages;

public class sprkyl extends RuntimeException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprkyl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
