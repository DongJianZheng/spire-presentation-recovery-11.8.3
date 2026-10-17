package com.spire.presentation.packages;

public enum sprxiz {
   spr_u2020_(sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0013\u000b\u000b\u0018\u000e\u001d"), (byte)0),
   spr_u201D_(sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0019\u000f\u0019\u000b\u000f\u001c"), (byte)1);

   private byte spr_u203C_;
   private String spr_u2031_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   static {
      sprxiz[] asprxiz = new sprxiz[2];
      boolean flag = true;
      asprxiz[0] = spr_u2020_;
      asprxiz[1] = spr_u201D_;
   }

   private sprxiz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
