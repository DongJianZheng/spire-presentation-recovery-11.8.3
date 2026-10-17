package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;

public enum spryvq {
   spr_u201D_(TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\b\t\u0002"), (byte)-1),
   spr_u203C_(TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0006\u0015\u0002\t\u0013"), (byte)0),
   spr_u2018_(TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0006\u001e\b\u0012\u0013"), (byte)1);

   private byte spr_u2020_;
   private String spr_u2026_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   public static spryvq spr_u2535__u2539_/* $VF was: spr┵┹ */(int i) {
      spryvq[] aspryvq = values();

      int a;
      for (int k = a = 0; k < aspryvq.length; k = ++a) {
         if (i == aspryvq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return aspryvq[a];
         }
      }

      throw new sprdmia(
         TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ")\bG\u000f\u0006\u0011\u0002G\u0013\u000f\u000e\u0014G\u0014\u001e\n\u0005\b\u000b\b\u0000\u001e3\u001e\u0017\u0002"
         )
      );
   }

   static {
      spryvq[] aspryvq = new spryvq[3];
      boolean flag = true;
      aspryvq[0] = spr_u201D_;
      aspryvq[1] = spr_u203C_;
      aspryvq[2] = spr_u2018_;
   }

   private spryvq(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
