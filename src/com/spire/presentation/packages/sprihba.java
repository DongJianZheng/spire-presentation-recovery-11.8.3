package com.spire.presentation.packages;

public enum sprihba {
   spr_u2020_("Left", (byte)1),
   spr_u2026_("Right", (byte)2),
   spr_u201C_("Top", (byte)4),
   spr_u2018_("Bottom", (byte)8);

   private byte spr_u201D_;
   private String spr_u2031_;

   static {
      sprihba[] asprihba = new sprihba[4];
      boolean flag = true;
      asprihba[0] = spr_u2020_;
      asprihba[1] = spr_u2026_;
      asprihba[2] = spr_u201C_;
      asprihba[3] = spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprihba(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
