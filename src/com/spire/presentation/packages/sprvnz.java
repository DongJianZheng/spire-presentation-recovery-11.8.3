package com.spire.presentation.packages;

public enum sprvnz {
   spr_u2020_("Left", (byte)0),
   spr_u203C_(sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0001\u001f\u0010\u0014\u0016"), (byte)1),
   spr_u2026_("Right", (byte)2),
   spr_u00B6_("Top", (byte)3),
   spr_u2018_("Bottom", (byte)4);

   private byte spr_u201D_;
   private String spr_u2031_;

   static {
      sprvnz[] asprvnz = new sprvnz[5];
      boolean flag = true;
      asprvnz[0] = spr_u2020_;
      asprvnz[1] = spr_u203C_;
      asprvnz[2] = spr_u2026_;
      asprvnz[3] = spr_u00B6_;
      asprvnz[4] = spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprvnz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
