package com.spire.presentation.packages;

public enum sprwmz {
   spr_u203C_("Horizontal", (byte)0),
   spr_u2026_("Vertical", (byte)1),
   spr_u2031_(sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0004\u0004\u0003"), (byte)2),
   spr_u201C_(sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0004\u001e\u000e"), (byte)3);

   private byte spr_u2020_;
   private String spr_u201D_;

   static {
      sprwmz[] asprwmz = new sprwmz[4];
      boolean flag = true;
      asprwmz[0] = spr_u203C_;
      asprwmz[1] = spr_u2026_;
      asprwmz[2] = spr_u2031_;
      asprwmz[3] = spr_u201C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprwmz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
