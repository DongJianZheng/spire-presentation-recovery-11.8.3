package com.spire.presentation.packages;

public enum sprzts {
   spr_u201D_(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("z)p\u0003J!F)J#"), (byte)-1),
   spr_u2018_(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005V\u0018\u007f&]&H5N7G4"), (byte)0),
   spr_u2026_(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005V\u0018l/N5N$[\"]4"), (byte)1);

   private byte spr_u2020_;
   private String spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   static {
      sprzts[] asprzts = new sprzts[3];
      boolean flag = true;
      asprzts[0] = spr_u201D_;
      asprzts[1] = spr_u2018_;
      asprzts[2] = spr_u2026_;
   }

   private sprzts(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
