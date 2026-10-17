package com.spire.presentation.packages;

import java.util.regex.Matcher;

public class sprzxja {
   private String spr_u2026_;
   private String spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u254B__u250E_/* $VF was: spr╋┎ */(String s) {
      this.spr_u2026_ = s;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public static sprzxja[] spr_u00AE__u244A__uFEFF__u2014_/* $VF was: spr®⑊﻿— */(sprheka sprheka) {
      return sprheka.spr_u2510__u250E_/* $VF was: spr┐┎ */();
   }

   public int spr_u2476__uFE34_/* $VF was: spr⑶︴ */() {
      return this.spr_u201D_;
   }

   public sprzxja(String s, String s1) {
      this.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      this.spr_u254B__u250E_/* $VF was: spr╋┎ */(s1);
      Matcher matcher;
      if ((matcher = spricka.spr_u2031_.matcher(s1)) != null && matcher.matches()) {
         this.spr_u201D_ = Integer.parseInt(matcher.group(1));
         this.spr_u2031_ = Integer.parseInt(matcher.group(2));
      } else {
         throw new IllegalArgumentException(
            sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */("/d\u0010k\nc\u0002*\u0010o\u0014y\u000fe\b&Fc\u0012*\u0015b\t\u007f\nnFf\u000fa\u0003*W$T*\txF;H8H9G")
         );
      }
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u203C_ = s;
   }

   public String spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   public int spr_u25A2__uFE34_/* $VF was: spr▢︴ */() {
      return this.spr_u2031_;
   }
}
