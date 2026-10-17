package com.spire.presentation.packages;

public enum spryzs {
   spr_u2026_(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0005\u0013\u000f"), (byte)0),
   spr_u2020_(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u001d\u001358\f\u001b\u000f\u001e\u001e"), (byte)1),
   spr_u2018_(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000f\u001b\u000f\u000f\u0018\u0018\u0004\u001e\u000f"), (byte)2);

   private byte spr_u201D_;
   private String spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   static {
      spryzs[] aspryzs = new spryzs[3];
      boolean flag = true;
      aspryzs[0] = spr_u2026_;
      aspryzs[1] = spr_u2020_;
      aspryzs[2] = spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   private spryzs(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
