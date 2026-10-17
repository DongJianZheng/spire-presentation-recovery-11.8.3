package com.spire.presentation.packages;

import java.io.IOException;

public class sprwzk extends IOException {
   private final Throwable spr_u201D_;
   private static final long spr_u2031_ = 1L;

   public sprwzk(String s, Throwable throwable) {
      super(s);
      this.spr_u201D_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u201D_;
   }
}
