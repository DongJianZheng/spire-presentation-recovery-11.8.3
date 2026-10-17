package com.spire.presentation.packages;

public class sprvgk extends Exception {
   private static final long spr_u201D_ = 389345256020131488L;
   private Throwable spr_u2031_;

   public sprvgk(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprvgk(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
