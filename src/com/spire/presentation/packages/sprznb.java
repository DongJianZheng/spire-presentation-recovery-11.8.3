package com.spire.presentation.packages;

public class sprznb extends RuntimeException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprznb(Throwable throwable) {
      super(throwable.toString());
      this.spr_u2031_ = throwable;
   }
}
