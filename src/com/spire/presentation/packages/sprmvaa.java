package com.spire.presentation.packages;

public enum sprmvaa {
   spr_u203C_(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("H/l\u001fP%z4"), (byte)0),
   spr_u2020_("Top", (byte)1),
   spr_u201C_(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u0003)3\u000b\u0005>\u0004-"), (byte)2),
   spr_u00AE_("Left", (byte)3),
   spr_u2018_(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("_%r4y2"), (byte)4),
   spr_u2022_("Right", (byte)5),
   spr_u201D_(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0003-\u00186\u0001\u0006 <\n-"), (byte)6),
   spr_u2026_("Bottom", (byte)7),
   spr_u00A9_(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("^/h4s-C\u0012u't4"), (byte)8);

   private String spr_u2019_;
   private byte spr_u00B6_;

   static {
      sprmvaa[] asprmvaa = new sprmvaa[9];
      boolean flag = true;
      asprmvaa[0] = spr_u203C_;
      asprmvaa[1] = spr_u2020_;
      asprmvaa[2] = spr_u201C_;
      asprmvaa[3] = spr_u00AE_;
      asprmvaa[4] = spr_u2018_;
      asprmvaa[5] = spr_u2022_;
      asprmvaa[6] = spr_u201D_;
      asprmvaa[7] = spr_u2026_;
      asprmvaa[8] = spr_u00A9_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2019_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00B6_;
   }

   private sprmvaa(String name, byte value) {
      this.spr_u2019_ = name;
      this.spr_u00B6_ = (byte)value;
   }
}
