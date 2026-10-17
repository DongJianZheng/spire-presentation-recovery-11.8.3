package com.spire.presentation.packages;

public enum sprbmz {
   spr_u2020_(spryym.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0000s\u001a"), (byte)0),
   spr_u2031_(spryym.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014`\u0010"), (byte)1);

   private byte spr_u203C_;
   private String spr_u201D_;

   static {
      sprbmz[] asprbmz = new sprbmz[2];
      boolean flag = true;
      asprbmz[0] = spr_u2020_;
      asprbmz[1] = spr_u2031_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprbmz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
