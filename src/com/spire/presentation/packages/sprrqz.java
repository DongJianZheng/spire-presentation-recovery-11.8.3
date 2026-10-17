package com.spire.presentation.packages;

public enum sprrqz {
   spr_u2020_(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("l>A"), (byte)0),
   spr_u2018_("Left", (byte)1),
   spr_u201C_("Right", (byte)2),
   spr_u201D_(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fD _=_7I"), (byte)3);

   private byte spr_u2026_;
   private String spr_u2031_;

   static {
      sprrqz[] asprrqz = new sprrqz[4];
      boolean flag = true;
      asprrqz[0] = spr_u2020_;
      asprrqz[1] = spr_u2018_;
      asprrqz[2] = spr_u201C_;
      asprrqz[3] = spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprrqz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
