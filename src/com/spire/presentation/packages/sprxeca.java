package com.spire.presentation.packages;

public enum sprxeca {
   spr_u203C_(sprdqz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013c3i"), (byte)0),
   spr_u2031_(sprdqz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012{3S\u001bc3x"), (byte)1),
   spr_u2026_(sprdqz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fi;i/~8b>i"), (byte)2);

   private byte spr_u2018_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   static {
      sprxeca[] asprxeca = new sprxeca[3];
      boolean flag = true;
      asprxeca[0] = spr_u203C_;
      asprxeca[1] = spr_u2031_;
      asprxeca[2] = spr_u2026_;
   }

   private sprxeca(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
