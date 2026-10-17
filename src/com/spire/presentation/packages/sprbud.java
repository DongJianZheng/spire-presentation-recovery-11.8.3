package com.spire.presentation.packages;

public class sprbud extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprbud(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprbud(String s) {
      super(s);
   }
}
