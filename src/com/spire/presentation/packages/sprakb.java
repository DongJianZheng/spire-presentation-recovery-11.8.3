package com.spire.presentation.packages;

public class sprakb extends Exception implements sprcc {
   private Throwable spr_u2031_;

   public sprakb(String s) {
      this(s, null);
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }

   public sprakb(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public Throwable spr_u251F__u201D_/* $VF was: spr┟” */() {
      return this.spr_u2031_;
   }
}
