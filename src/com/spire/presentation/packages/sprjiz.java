package com.spire.presentation.packages;

public enum sprjiz {
   spr_u2026_("Left", (byte)0),
   spr_u2020_(sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */(">E\u0013T\u0018R"), (byte)1),
   spr_u201C_("Right", (byte)2),
   spr_u203C_(sprbql.spr_u2156__u201C_/* $VF was: spr⅖“ */("c_TBU_ECSSxzBBSSU"), (byte)3),
   spr_u2031_(sprbql.spr_u2156__u201C_/* $VF was: spr⅖“ */("rNESDNTRBBitFFUB"), (byte)4);

   private byte spr_u00B6_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00B6_;
   }

   static {
      sprjiz[] asprjiz = new sprjiz[5];
      boolean flag = true;
      asprjiz[0] = spr_u2026_;
      asprjiz[1] = spr_u2020_;
      asprjiz[2] = spr_u201C_;
      asprjiz[3] = spr_u203C_;
      asprjiz[4] = spr_u2031_;
   }

   private sprjiz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u00B6_ = (byte)value;
   }
}
