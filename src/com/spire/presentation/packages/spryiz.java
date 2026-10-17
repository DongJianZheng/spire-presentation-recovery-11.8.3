package com.spire.presentation.packages;

public enum spryiz {
   spr_u2018_("Normal", (byte)0),
   spr_u2031_(sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0018Q\u0011"), (byte)1),
   spr_u201D_(sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("*M\u0018U\u001c"), (byte)2);

   private byte spr_u2026_;
   private String spr_u203C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   static {
      spryiz[] aspryiz = new spryiz[3];
      boolean flag = true;
      aspryiz[0] = spr_u2018_;
      aspryiz[1] = spr_u2031_;
      aspryiz[2] = spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   private spryiz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
