package com.spire.presentation.packages;

public enum sprtfr {
   spr_u2018_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u000ff"), (byte)-1),
   spr_u2031_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"o\b`\n\\$e\u0007f\u0002w"), (byte)0),
   spr_u201C_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\bw\t\\$e\u0007f\u0002w"), (byte)1),
   spr_u00AE_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */(" e\u0015f\u0013\\$e\u0007f\u0002w"), (byte)2),
   spr_u201D_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0000j\u000f\\2f\u0010v\u0004m\u0002f"), (byte)3),
   spr_u00B6_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("(m\u0015f\u0013b\u0002w\bu\u0004\\2f\u0010v\u0004m\u0002f"), (byte)4),
   spr_u2026_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\rj\u0002h>S\u0000q\u0000d\u0013b\u0011k"), (byte)5),
   spr_u2020_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("6j\u0015k>D\u0013l\u0014s"), (byte)6),
   spr_u00A9_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0007w\u0004q>D\u0013l\u0014s"), (byte)7),
   spr_u203C_(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\bn\bm\u0006\\3l\u000ew"), (byte)8);

   private byte spr_u2022_;
   private String spr_u2019_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2022_;
   }

   static {
      sprtfr[] asprtfr = new sprtfr[10];
      boolean flag = true;
      asprtfr[0] = spr_u2018_;
      asprtfr[1] = spr_u2031_;
      asprtfr[2] = spr_u201C_;
      asprtfr[3] = spr_u00AE_;
      asprtfr[4] = spr_u201D_;
      asprtfr[5] = spr_u00B6_;
      asprtfr[6] = spr_u2026_;
      asprtfr[7] = spr_u2020_;
      asprtfr[8] = spr_u00A9_;
      asprtfr[9] = spr_u203C_;
   }

   public static sprtfr spr_u2534__u253A_/* $VF was: spr┴┺ */(long i) {
      sprtfr[] asprtfr = values();

      int a;
      for (int k = a = 0; k < asprtfr.length; k = ++a) {
         if (i == asprtfr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprtfr[a];
         }
      }

      throw new sprdmia(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t$g#&=\"k3#.8g8>&%$+$ 2\u001327."));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2019_;
   }

   private sprtfr(String name, byte value) {
      this.spr_u2019_ = name;
      this.spr_u2022_ = (byte)value;
   }
}
