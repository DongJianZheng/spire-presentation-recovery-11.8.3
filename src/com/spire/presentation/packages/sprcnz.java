package com.spire.presentation.packages;

public enum sprcnz {
   spr_u203C_("Normal", (byte)0),
   spr_u2026_(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\b\u001f\u0015\u000e\b"), (byte)1);

   private byte spr_u2020_;
   private String spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   static {
      sprcnz[] asprcnz = new sprcnz[2];
      boolean flag = true;
      asprcnz[0] = spr_u203C_;
      asprcnz[1] = spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprcnz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
