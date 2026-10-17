package com.spire.presentation.packages;

public class sprixh extends Exception {
   private Throwable spr_u2031_;

   public sprixh(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprixh(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
