package com.spire.presentation.packages;

public class sprcsl extends Exception {
   private Throwable spr_u2031_;

   public sprcsl(String s) {
      this(s, null);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprcsl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
