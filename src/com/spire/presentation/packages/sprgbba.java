package com.spire.presentation.packages;

public enum sprgbba {
   spr_u201D_(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\f[\u0000T\u0017"), (byte)0),
   spr_u2020_(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("7P\u0006A\u0004[\u0002Y\u0000"), (byte)1),
   spr_u203C_(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0004Q\fT\t"), (byte)2),
   spr_u201C_(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0004A\r"), (byte)3);

   private byte spr_u2026_;
   private String spr_u2031_;

   static {
      sprgbba[] asprgbba = new sprgbba[4];
      boolean flag = true;
      asprgbba[0] = spr_u201D_;
      asprgbba[1] = spr_u2020_;
      asprgbba[2] = spr_u203C_;
      asprgbba[3] = spr_u201C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprgbba(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
