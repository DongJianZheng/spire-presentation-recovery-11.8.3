package com.spire.presentation.packages;

public class spruef extends Exception {
   private final Throwable spr_u2031_;

   public spruef(String s) {
      this(s, null);
   }

   public spruef(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
