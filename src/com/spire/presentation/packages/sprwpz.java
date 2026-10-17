package com.spire.presentation.packages;

public enum sprwpz {
   spr_u00B6_(sprbco.spr_u2156__u201C_/* $VF was: spr⅖“ */("q S;Q!"), (byte)0),
   spr_u201C_(sprbco.spr_u2156__u201C_/* $VF was: spr⅖“ */("s;Q!"), (byte)1),
   spr_u201D_(sprbco.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015B2]6"), (byte)2),
   spr_u2026_(sprbco.spr_u2156__u201C_/* $VF was: spr⅖“ */("`2W6"), (byte)3),
   spr_u2031_("Paragraph", (byte)4);

   private String spr_u2018_;
   private byte spr_u2020_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   static {
      sprwpz[] asprwpz = new sprwpz[5];
      boolean flag = true;
      asprwpz[0] = spr_u00B6_;
      asprwpz[1] = spr_u201C_;
      asprwpz[2] = spr_u201D_;
      asprwpz[3] = spr_u2026_;
      asprwpz[4] = spr_u2031_;
   }

   private sprwpz(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
