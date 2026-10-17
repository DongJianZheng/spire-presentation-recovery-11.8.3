package com.spire.presentation.packages;

public enum sprcdr {
   spr_u2031_(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("$=\u0004<\u0004?\u0015"), (byte)0),
   spr_u2018_(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u000e#\u0005"), (byte)1),
   spr_u2020_(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0004%\u00154\u0013"), (byte)2);

   private String spr_u2026_;
   private byte spr_u203C_;

   public static sprcdr spr_u2594__u2539_/* $VF was: spr▔┹ */(int i) {
      sprcdr[] asprcdr = values();

      int a;
      for (int k = a = 0; k < asprcdr.length; k = ++a) {
         if (i == asprcdr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprcdr[a];
         }
      }

      throw new sprdmia(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u000eq\t0\u00174A%\t8\u0012q\u0012%\u00138\u000f6 =\b6\u000f<\u0004?\u0015"));
   }

   static {
      sprcdr[] asprcdr = new sprcdr[3];
      boolean flag = true;
      asprcdr[0] = spr_u2031_;
      asprcdr[1] = spr_u2018_;
      asprcdr[2] = spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   private sprcdr(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
