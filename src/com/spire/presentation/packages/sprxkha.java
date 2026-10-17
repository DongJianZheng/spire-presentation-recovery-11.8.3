package com.spire.presentation.packages;

public class sprxkha extends sprmpca {
   private String spr_u201D_;
   private String spr_u2031_;

   public sprxkha(String s) {
      super(s);
   }

   @Override
   public String getMessage() {
      if (this.spr_u201D_ != null) {
         if (this.spr_u2031_ != null && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_, sprraia.spr_u201D_)) {
            String s = sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r9D:Uv_9Ev]9P2\u0011\"H&Tv\u0016-\u0001+\u0016vW$^;\u00117B%T;S:Hv\u0016-\u0000+\u0016x");
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = this.spr_u201D_;
            aobject[1] = this.spr_u2031_;
            return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
         } else {
            String s1 = sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012A$B5\u000e?A%\u000e=A0JqZ(^4\u000evUaSv\u0000");
            Object[] aobject1 = new Object[1];
            boolean flag1 = true;
            aobject1[0] = this.spr_u201D_;
            return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1);
         }
      } else {
         return super.getMessage();
      }
   }

   public sprxkha(String s, String s1) {
      this();
      this.spr_u201D_ = s;
      this.spr_u2031_ = s1;
   }

   public String spr_u2528__u232E_/* $VF was: spr┨⌮ */() {
      return this.spr_u201D_ == null ? sprraia.spr_u201D_ : this.spr_u201D_;
   }

   public sprxkha() {
      super(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0011\"H&Tv]9P2\u00113I5T&E?^8\u0011>P%\u00119R5D$C3Ux"));
   }

   public sprxkha(String s, sprcqq sprcqq) {
      super(s, sprcqq);
   }
}
