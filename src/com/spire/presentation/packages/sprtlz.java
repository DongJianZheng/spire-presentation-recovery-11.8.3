package com.spire.presentation.packages;

import com.spire.presentation.SaveToHtmlOption;

public enum sprtlz {
   spr_u2026_(SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u001a\u001b\u0000"), (byte)0),
   spr_u201D_(SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0000\u0003\u001a\u0002\u0001"), (byte)1),
   spr_u2020_(SaveToHtmlOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000e\b\n"), (byte)2);

   private byte spr_u203C_;
   private String spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   static {
      sprtlz[] asprtlz = new sprtlz[3];
      boolean flag = true;
      asprtlz[0] = spr_u2026_;
      asprtlz[1] = spr_u201D_;
      asprtlz[2] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   private sprtlz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
