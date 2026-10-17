package com.spire.presentation.packages;

import java.io.IOException;

public class sprboe extends IOException {
   private Throwable spr_u2031_;

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprboe(String s) {
      super(s);
   }

   public sprboe(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }
}
