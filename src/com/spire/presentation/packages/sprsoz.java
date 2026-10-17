package com.spire.presentation.packages;

public enum sprsoz {
   spr_u2026_(sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0013\u0014\u0019"), (byte)0),
   spr_u2020_(sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001f\b\u000e\u0019\b\u000f"), (byte)1),
   spr_u2031_("Lines", (byte)2);

   private String spr_u203C_;
   private byte spr_u201D_;

   static {
      sprsoz[] asprsoz = new sprsoz[3];
      boolean flag = true;
      asprsoz[0] = spr_u2026_;
      asprsoz[1] = spr_u2020_;
      asprsoz[2] = spr_u2031_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   private sprsoz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
