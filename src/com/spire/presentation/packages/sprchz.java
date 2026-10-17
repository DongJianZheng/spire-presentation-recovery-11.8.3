package com.spire.presentation.packages;

public enum sprchz {
   spr_u2026_(sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("?i\u001fc"), (byte)0),
   spr_u2020_(sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u001eq\u0014t\u0012g\u0002c"), (byte)1),
   spr_u201D_(sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0001v\u0014t\u0012g\u0002c"), (byte)2),
   spr_u2018_(sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("2g\u0001o\u0005g\u001do\u000bc"), (byte)3);

   private String spr_u201C_;
   private byte spr_u203C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   static {
      sprchz[] asprchz = new sprchz[4];
      boolean flag = true;
      asprchz[0] = spr_u2026_;
      asprchz[1] = spr_u2020_;
      asprchz[2] = spr_u201D_;
      asprchz[3] = spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   private sprchz(String name, byte value) {
      this.spr_u201C_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
