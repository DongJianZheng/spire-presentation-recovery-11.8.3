package com.spire.presentation.packages;

public class sprnsd extends sprrsd {
   public Exception spr_u2031_;

   public sprnsd(String s, Exception exception) {
      super(s);
      this.spr_u2031_ = exception;
   }

   @Override
   public Exception spr_u251F__u201D_/* $VF was: spr┟” */() {
      return this.spr_u2031_;
   }

   public sprnsd(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
