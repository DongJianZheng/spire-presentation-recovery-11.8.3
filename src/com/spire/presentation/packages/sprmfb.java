package com.spire.presentation.packages;

public class sprmfb extends Exception {
   private Throwable spr_u2031_;

   public sprmfb(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprmfb(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
