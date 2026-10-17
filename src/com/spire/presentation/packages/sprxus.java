package com.spire.presentation.packages;

public enum sprxus {
   spr_u2026_(sprutr.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0012~\u0018"), (byte)0),
   spr_u203C_(sprutr.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\n~\"V\u0014|\u0011"), (byte)1),
   spr_u201D_(sprutr.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0018v\u0018b\u000fu\u0013s\u0018"), (byte)2);

   private String spr_u2018_;
   private byte spr_u2031_;

   static {
      sprxus[] asprxus = new sprxus[3];
      boolean flag = true;
      asprxus[0] = spr_u2026_;
      asprxus[1] = spr_u203C_;
      asprxus[2] = spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   private sprxus(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
