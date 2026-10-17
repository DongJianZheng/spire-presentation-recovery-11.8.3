package com.spire.presentation.packages;

import java.io.IOException;

public class sprcpb extends IOException implements sprcc {
   private Throwable spr_u2031_;

   public sprcpb(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
