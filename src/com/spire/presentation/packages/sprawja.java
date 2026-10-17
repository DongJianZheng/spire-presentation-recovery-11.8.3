package com.spire.presentation.packages;

public class sprawja extends sprquha {
   private Object spr_u203C_;
   private static final String spr_u201D_ = "Actual value was {0}.";
   private static final String spr_u2031_ = "Specified argument was out of the range of valid values.";

   @Override
   public String getMessage() {
      if (this.spr_u203C_ == null) {
         return super.getMessage();
      }

      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u203C_;
      String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("Actual value was {0}.", aobject);
      return super.getMessage() == null ? s : new StringBuilder().insert(0, super.getMessage()).append("\n").append(s).toString();
   }

   public sprawja() {
      super("Specified argument was out of the range of valid values.");
   }

   public sprawja(String s, Throwable throwable) {
      super(s, throwable);
   }

   public sprawja(String s, String s1) {
      super(s1, s);
   }

   public sprawja(String s) {
      super("Specified argument was out of the range of valid values.", s);
   }

   public sprawja(String s, Object object, String s1) {
      super(s1, s);
      this.spr_u203C_ = object;
   }
}
