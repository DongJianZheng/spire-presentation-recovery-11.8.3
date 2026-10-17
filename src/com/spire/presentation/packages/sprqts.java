package com.spire.presentation.packages;

public enum sprqts {
   spr_u2031_(sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\t'\u00074\u0001+"), (byte)0),
   spr_u2026_(sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\b'\u00122"), (byte)1);

   private String spr_u2020_;
   private byte spr_u203C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      sprqts[] asprqts = new sprqts[2];
      boolean flag = true;
      asprqts[0] = spr_u2031_;
      asprqts[1] = spr_u2026_;
   }

   private sprqts(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
