package com.spire.presentation.packages;

import java.util.HashMap;

public enum sprtoja {
   spr_u2020_(32768),
   spr_u2026_(16384),
   spr_u2018_(128),
   spr_u00B6_(64),
   spr_u201C_(32),
   spr_u2019_(256);

   private int spr_u201D_;
   private static HashMap<Integer, sprtoja> spr_u2031_;

   static {
      sprtoja[] asprtoja = new sprtoja[6];
      boolean flag = true;
      asprtoja[0] = spr_u2020_;
      asprtoja[1] = spr_u2026_;
      asprtoja[2] = spr_u2018_;
      asprtoja[3] = spr_u00B6_;
      asprtoja[4] = spr_u201C_;
      asprtoja[5] = spr_u2019_;
   }

   public static sprtoja spr_u25A1__u233C__uFEFF__u2014_/* $VF was: spr□⌼﻿— */(int i) {
      return spr_u233C__u233E__uFEFF__u2014_/* $VF was: spr⌼⌾﻿— */().get(i);
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   private sprtoja(int arg2) {
      this.spr_u201D_ = arg2;
      spr_u233C__u233E__uFEFF__u2014_().put(arg2, this);
   }
   private static synchronized java.util.HashMap<java.lang.Integer, com.spire.presentation.packages.sprtoja> spr_u233C__u233E__uFEFF__u2014_() {
      java.util.HashMap recoveredValue0 = com.spire.presentation.packages.sprtoja.spr_u2031_;
      if (recoveredValue0 != null) {
         java.util.HashMap recoveredValue1 = com.spire.presentation.packages.sprtoja.spr_u2031_;
         return (java.util.HashMap<java.lang.Integer, com.spire.presentation.packages.sprtoja>)((java.util.HashMap)(recoveredValue1));
      } else {
         java.util.HashMap recoveredValue3 = new java.util.HashMap();
         com.spire.presentation.packages.sprtoja.spr_u2031_ = recoveredValue3;
         java.util.HashMap recoveredValue4 = com.spire.presentation.packages.sprtoja.spr_u2031_;
         return (java.util.HashMap<java.lang.Integer, com.spire.presentation.packages.sprtoja>)((java.util.HashMap)(recoveredValue4));
      }
   }

}
