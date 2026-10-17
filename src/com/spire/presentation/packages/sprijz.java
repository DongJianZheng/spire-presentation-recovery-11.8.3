package com.spire.presentation.packages;

public enum sprijz {
   spr_u201C_(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f)'!="), (byte)0),
   spr_u201D_(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012;:)="), (byte)1),
   spr_u2026_(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010'>8?-+"), (byte)2),
   spr_u2018_(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00014&<:6"), (byte)3);

   private byte spr_u2020_;
   private String spr_u2031_;

   static {
      sprijz[] asprijz = new sprijz[4];
      boolean flag = true;
      asprijz[0] = spr_u201C_;
      asprijz[1] = spr_u201D_;
      asprijz[2] = spr_u2026_;
      asprijz[3] = spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprijz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
