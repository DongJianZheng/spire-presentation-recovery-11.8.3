package com.spire.presentation.packages;

public class sprquha extends sprmpca {
   private static final String spr_u2026_ = "Parameter name: {0}";
   private String spr_u203C_;
   private static final String spr_u201D_ = "Value does not fall within the expected range.";
   private static final long spr_u2031_ = 6998194733006622236L;

   @Override
   public String getMessage() {
      if (this.spr_u203C_ != null && this.spr_u203C_.length() > 0) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, super.getMessage()).append("\n");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.spr_u203C_;
         return stringbuilder.append(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("Parameter name: {0}", aobject)).toString();
      } else {
         return super.getMessage();
      }
   }

   public sprquha() {
      super("Value does not fall within the expected range.");
   }

   public String spr_u2595__u21C6__uFEFF__u2014_/* $VF was: spr▕⇆﻿— */() {
      return this.spr_u203C_;
   }

   public sprquha(String s) {
      super(s);
   }

   public sprquha(String s, String s1) {
      super(s);
      this.spr_u203C_ = s1;
   }

   public sprquha(String s, Throwable throwable) {
      super(s, throwable);
   }

   public sprquha(String s, String s1, Throwable throwable) {
      super(s, throwable);
      this.spr_u203C_ = s1;
   }
}
