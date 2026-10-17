package com.spire.presentation.packages;

public enum sprdmz {
   spr_u2026_(sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000f\u000e\b\u0019\u0014\b"), (byte)0),
   spr_u2020_(sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0019\u0002\b"), (byte)1),
   spr_u203C_(sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u000e\u001f\n\u0013\u0013\u000f\u000f"), (byte)2);

   private byte spr_u2018_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   static {
      sprdmz[] asprdmz = new sprdmz[3];
      boolean flag = true;
      asprdmz[0] = spr_u2026_;
      asprdmz[1] = spr_u2020_;
      asprdmz[2] = spr_u203C_;
   }

   private sprdmz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
