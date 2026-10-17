package com.spire.presentation.packages;

public enum sprvjz {
   spr_u2020_(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\"m("), (byte)0),
   spr_u201D_("Bottom", (byte)1),
   spr_u2026_(sprjjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012+?:4<"), (byte)2),
   spr_u201C_("Top", (byte)3);

   private byte spr_u203C_;
   private String spr_u2031_;

   static {
      sprvjz[] asprvjz = new sprvjz[4];
      boolean flag = true;
      asprvjz[0] = spr_u2020_;
      asprvjz[1] = spr_u201D_;
      asprvjz[2] = spr_u2026_;
      asprvjz[3] = spr_u201C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprvjz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
