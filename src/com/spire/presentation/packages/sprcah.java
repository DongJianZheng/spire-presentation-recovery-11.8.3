package com.spire.presentation.packages;

public class sprcah extends spragg {
   private Throwable spr_u2031_;

   public sprcah(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public sprcah(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
