package com.spire.presentation.packages;

public class spritl extends Exception {
   private final Throwable spr_u2031_;

   public spritl(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public spritl(String s) {
      this(s, null);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
