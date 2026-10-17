package com.spire.presentation.packages;

public class sprese extends Exception {
   public Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprese(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
