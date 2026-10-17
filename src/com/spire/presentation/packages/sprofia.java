package com.spire.presentation.packages;

public class sprofia extends spreica {
   private static final String spr_u203C_ = "Object name: '{0}'.";
   private String spr_u201D_;
   private static final String spr_u2031_ = "Cannot access a disposed object.";

   public sprofia(String s) {
      this(s, "Cannot access a disposed object.");
   }

   @Override
   public String getMessage() {
      if (this.spr_u201D_ != null && this.spr_u201D_.length() > 0) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, super.getMessage()).append("\n");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.spr_u201D_;
         return stringbuilder.append(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("Object name: '{0}'.", aobject)).toString();
      } else {
         return super.getMessage();
      }
   }

   public String spr_u3020__u3181_/* $VF was: spr〠ㆁ */() {
      return this.spr_u201D_ == null ? "" : this.spr_u201D_;
   }

   public sprofia(String s, String s1) {
      super(s1);
      this.spr_u201D_ = s;
   }

   public sprofia(String s, Throwable throwable) {
      super(s, throwable);
   }
}
