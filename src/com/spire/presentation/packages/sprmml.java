package com.spire.presentation.packages;

public class sprmml extends Exception {
   private Throwable spr_u2031_;

   public sprmml(String s) {
      super(s);
   }

   public sprmml(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprmml() {
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
