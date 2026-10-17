package com.spire.presentation.packages;

public enum sprdpx {
   spr_u2018_(spruaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0016\r\u001c"), 0),
   spr_u2020_(spruaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0010\u0010\f\u0002\u0015<<\u000f\u001c\u000e\u001c\r\r"), 1),
   spr_u201D_(spruaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\n\u0014\u0006&-\u0016\u0007\u001c"), 2),
   spr_u203C_(spruaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\f\r\r\n\u0014\u0006&-\u0016\u0007\u001c<+\u0006\u001f"), 3);

   private int spr_u2026_;
   private String spr_u2031_;

   private sprdpx(String value, int code) {
      this.spr_u2031_ = value;
      this.spr_u2026_ = code;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   static {
      sprdpx[] asprdpx = new sprdpx[4];
      boolean flag = true;
      asprdpx[0] = spr_u2018_;
      asprdpx[1] = spr_u2020_;
      asprdpx[2] = spr_u201D_;
      asprdpx[3] = spr_u203C_;
   }

   public static sprdpx spr_u2042__u2585_/* $VF was: spr⁂▅ */(long i) {
      sprdpx[] asprdpx = values();

      int a;
      for (int k = a = 0; k < asprdpx.length; k = ++a) {
         if (i == asprdpx[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprdpx[a];
         }
      }

      throw new sprdmia(
         spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ">\u0019P\u001e\u0011\u0000\u0015V\u0004\u001e\u0019\u0005P\u0005\t\u001b\u0012\u0019\u001c\u0019\u0017\u000f$\u000f\u0000\u0013"
         )
      );
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }
}
