package com.spire.presentation.packages;

public enum sprnlz {
   spr_u2020_(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u000bu\u0013"), (byte)0),
   spr_u2026_(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("7|\bz\u0000"), (byte)1),
   spr_u2018_(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */(" {\u0012f\u0006a\u0003"), (byte)2),
   spr_u201D_(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("#f\u0006r\u0013"), (byte)3);

   private byte spr_u201C_;
   private String spr_u203C_;

   static {
      sprnlz[] asprnlz = new sprnlz[4];
      boolean flag = true;
      asprnlz[0] = spr_u2020_;
      asprnlz[1] = spr_u2026_;
      asprnlz[2] = spr_u2018_;
      asprnlz[3] = spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   private sprnlz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
