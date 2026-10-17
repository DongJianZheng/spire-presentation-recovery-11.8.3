package com.spire.presentation.packages;

public class sprtuq {
   public static sprtuq spr_u203C_ = new sprtuq(-Double.MAX_VALUE, -Double.MAX_VALUE);
   private double spr_u201D_;
   private double spr_u2031_;

   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u2031_ = d0;
   }

   public double spr_u3181_() {
      return this.spr_u201D_;
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2502__u00A9_/* $VF was: spr│© */(double d0) {
      this.spr_u201D_ = d0;
   }

   public sprtuq(double d0, double d1) {
      this.spr_u233A__u00A9_/* $VF was: spr⌺© */(d0);
      this.spr_u2502__u00A9_/* $VF was: spr│© */(d1);
   }

   @Override
   public boolean equals(Object object) {
      sprtuq a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprtuq.class)) != null
         ? a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() == this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() && a.spr_u3181_() == this.spr_u3181_()
         : super.equals(object);
   }

   @Override
   public int hashCode() {
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      aobject[1] = this.spr_u3181_();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("{0}_{1}", aobject).hashCode();
   }
}
