package com.spire.presentation.packages;

public class sprrua extends Exception {
   public Throwable spr_u2031_;

   public sprrua(String s) {
      super(s);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprrua(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public Exception spr_u251F__u201D_/* $VF was: spr┟” */() {
      return (Exception)this.spr_u2031_;
   }
}
