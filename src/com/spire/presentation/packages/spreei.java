package com.spire.presentation.packages;

public class spreei extends RuntimeException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public spreei(Throwable throwable) {
      super(throwable.toString());
      this.spr_u2031_ = throwable;
   }
}
