package com.spire.presentation.packages;

public class sprvmd extends Exception {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprvmd(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprvmd(String s) {
      super(s);
   }

   public sprvmd() {
   }
}
