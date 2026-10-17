package com.spire.presentation.packages;

import java.io.IOException;

public class spragg extends IOException {
   public Exception spr_u2031_;

   public spragg(String s, Exception exception) {
      super(s);
      this.spr_u2031_ = exception;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public Exception spr_u251F__u201D_/* $VF was: spr┟” */() {
      return this.spr_u2031_;
   }

   public spragg(String s) {
      super(s);
   }
}
