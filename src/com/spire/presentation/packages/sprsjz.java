package com.spire.presentation.packages;

public enum sprsjz {
   spr_u2018_(sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"i\u001er"), (byte)0),
   spr_u2020_(sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<`\u0015l\u0004h"), (byte)1),
   spr_u203C_(sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7d\u0002q"), (byte)2);

   private String spr_u2026_;
   private byte spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   static {
      sprsjz[] asprsjz = new sprsjz[3];
      boolean flag = true;
      asprsjz[0] = spr_u2018_;
      asprsjz[1] = spr_u2020_;
      asprsjz[2] = spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   private sprsjz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
