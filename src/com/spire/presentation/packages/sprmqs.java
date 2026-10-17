package com.spire.presentation.packages;

public enum sprmqs {
   spr_u2018_(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("KDf"), (byte)0),
   spr_u201D_(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("jkKaOxG\u007fFn"), (byte)1),
   spr_u2019_(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y]hwY@kXo"), (byte)2),
   spr_u00B6_(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("EDowI@kZ~wODoEoF~"), (byte)3),
   spr_u2020_(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("|oP~wODoEoF~"), (byte)4),
   spr_u203C_(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("MZkXbAiwODoEoF~"), (byte)5);

   private byte spr_u201C_;
   private String spr_u2026_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   static {
      sprmqs[] asprmqs = new sprmqs[6];
      boolean flag = true;
      asprmqs[0] = spr_u2018_;
      asprmqs[1] = spr_u201D_;
      asprmqs[2] = spr_u2019_;
      asprmqs[3] = spr_u00B6_;
      asprmqs[4] = spr_u2020_;
      asprmqs[5] = spr_u203C_;
   }

   private sprmqs(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
