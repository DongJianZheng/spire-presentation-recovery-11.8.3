package com.spire.presentation.packages;

public enum sprumz {
   spr_u2020_("Left", (byte)0),
   spr_u203C_(sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fi\u001eb\u0018"), (byte)1),
   spr_u2018_("Right", (byte)2),
   spr_u2031_(sprxfca.spr_u2156__u201C_/* $VF was: spr⅖“ */("(J\nP"), (byte)3);

   private byte spr_u2026_;
   private String spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   static {
      sprumz[] asprumz = new sprumz[4];
      boolean flag = true;
      asprumz[0] = spr_u2020_;
      asprumz[1] = spr_u203C_;
      asprumz[2] = spr_u2018_;
      asprumz[3] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprumz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
