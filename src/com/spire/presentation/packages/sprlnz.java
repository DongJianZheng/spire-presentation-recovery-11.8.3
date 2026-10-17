package com.spire.presentation.packages;

public enum sprlnz {
   spr_u2018_(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0003U\u0012^\u0014"), (byte)0),
   spr_u2020_("Left", (byte)1),
   spr_u201D_(sprlwba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015.*(1!+"), (byte)2),
   spr_u2031_("Right", (byte)3);

   private byte spr_u2026_;
   private String spr_u203C_;

   static {
      sprlnz[] asprlnz = new sprlnz[4];
      boolean flag = true;
      asprlnz[0] = spr_u2018_;
      asprlnz[1] = spr_u2020_;
      asprlnz[2] = spr_u201D_;
      asprlnz[3] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   private sprlnz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
