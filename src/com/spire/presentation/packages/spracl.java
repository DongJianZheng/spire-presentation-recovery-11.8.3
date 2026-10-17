package com.spire.presentation.packages;

import java.io.IOException;

public final class spracl extends IllegalArgumentException {
   public final java.io.IOException spr_u2031_;

   public spracl(String s, IOException ioexception) {
      super(s);
      this.spr_u2031_ = ioexception;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
