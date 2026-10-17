package com.spire.presentation.packages;

public enum sprnfba {
   spr_u2031_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bz6z2c3"), -1),
   spr_u2018_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P<`8K\t}0q\u0002Y9m$"), 0),
   spr_u00A7_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P<`8K\t}0q\u0002p9p9K\u0010Y\u0010K\u0010p9m$m$"), 1),
   spr_u201C_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019u)q\u0002@4y8K9K\u0010Y\u0010K\u0010m$m$"), 2),
   spr_u2022_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P<`8K\t}0q\u0002Y\u0010Y\u0002Y9m$m$"), 3),
   spr_u2020_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P<`8K\t}0q\u0002p\u0002Y\u0010K\u0010m$"), 4),
   spr_u2046_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019u)q\u0002@4y8K\u0010Y\u0010K\u0010m$"), 5),
   spr_u2021_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019u)q\u0002@4y8K\u0010K\u0010m$"), 6),
   spr_u2026_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019u)q\u0002@4y8K\u0010K\u0010p9m$K\u0015y0"), 7),
   spr_u00AE_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019u)q\u0002@4y8K\u0010K\u0010p9m$|0y\u0002U\u0010D\u0010"), 8),
   spr_u203C_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019u)q\u0002@4y8K\u0015y0"), 9),
   spr_u00A9_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019u)q\u0002@4y8K\u0015y0g."), 10),
   spr_u201D_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P<`8K\t}0q\u0002|0y\u0002U\u0010D\u0010"), 11),
   spr_u00B6_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P<`8K\t}0q\u0002|0y.g\u0002U\u0010D\u0010"), 12),
   spr_uFE3B_(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P<`8K\t}0q\u0002R4s(f8K\u0012a)"), 13);

   private String spr_u2122_;
   private int spr_u2019_;

   sprnfba(String name, int value) { this.spr_u2122_ = name; this.spr_u2019_ = value; }

   static {
      sprnfba[] asprnfba = new sprnfba[15];
      boolean flag = true;
      asprnfba[0] = spr_u2031_;
      asprnfba[1] = spr_u2018_;
      asprnfba[2] = spr_u00A7_;
      asprnfba[3] = spr_u201C_;
      asprnfba[4] = spr_u2022_;
      asprnfba[5] = spr_u2020_;
      asprnfba[6] = spr_u2046_;
      asprnfba[7] = spr_u2021_;
      asprnfba[8] = spr_u2026_;
      asprnfba[9] = spr_u00AE_;
      asprnfba[10] = spr_u203C_;
      asprnfba[11] = spr_u00A9_;
      asprnfba[12] = spr_u201D_;
      asprnfba[13] = spr_u00B6_;
      asprnfba[14] = spr_uFE3B_;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   public static sprnfba spr_u2021__u322F__u20E0_/* $VF was: spr‡㈯⃠ */(long i) {
      sprnfba[] asprnfba = values();

      int a;
      for (int k = a = 0; k < asprnfba.length; k = ++a) {
         if (i == asprnfba[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprnfba[a];
         }
      }

      throw new sprdmia(sprbco.spr_u2156__u201C_/* $VF was: spr⅖“ */("~<\u0010;Q%UsD;Y \u0010 D!Y=W\u0012\\:W=]6^'"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2122_;
   }
}
