package com.spire.presentation.packages;

import java.io.IOException;

public class spruyd extends IOException {
   private final Throwable spr_u2031_;

   public spruyd(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public spruyd(String s) {
      super(s);
      this.spr_u2031_ = null;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
