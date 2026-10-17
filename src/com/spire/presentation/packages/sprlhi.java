package com.spire.presentation.packages;

public class sprlhi extends Exception implements sprhy {
   private Throwable spr_u2031_;

   public sprlhi(String s) {
      this(s, null);
   }

   public sprlhi(String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = throwable;
   }

   public Throwable spr_u251F__u201D_/* $VF was: spr┟” */() {
      return this.spr_u2031_;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u2031_;
   }
}
