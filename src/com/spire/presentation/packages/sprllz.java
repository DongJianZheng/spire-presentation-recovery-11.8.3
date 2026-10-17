package com.spire.presentation.packages;

public enum sprllz {
   spr_u2020_("Left", (byte)0),
   spr_u2018_(sprasg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yETT_R"), (byte)1),
   spr_u201C_("Right", (byte)2),
   spr_u2026_(sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013G*F0T "), (byte)3);

   private byte spr_u203C_;
   private String spr_u2031_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   static {
      sprllz[] asprllz = new sprllz[4];
      boolean flag = true;
      asprllz[0] = spr_u2020_;
      asprllz[1] = spr_u2018_;
      asprllz[2] = spr_u201C_;
      asprllz[3] = spr_u2026_;
   }

   private sprllz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
