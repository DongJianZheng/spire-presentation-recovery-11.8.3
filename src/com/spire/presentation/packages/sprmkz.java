package com.spire.presentation.packages;

public enum sprmkz {
   spr_u201D_("Simple", (byte)0),
   spr_u2031_(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("KLmJjCd"), (byte)1);

   private byte spr_u2026_;
   private String spr_u203C_;

   static {
      sprmkz[] asprmkz = new sprmkz[2];
      boolean flag = true;
      asprmkz[0] = spr_u201D_;
      asprmkz[1] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   private sprmkz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
