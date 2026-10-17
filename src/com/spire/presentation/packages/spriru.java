package com.spire.presentation.packages;

import com.spire.presentation.SaveToPdfOption;

public enum spriru {
   spr_u2026_(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(";+* \b,\u0000 \n"), 0L),
   spr_u201C_(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0015\u000b7\u001d,\u001d1>7\u00015\u000b7\u001a<,$\t"), 1L),
   spr_u203C_(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("5> \u001c6\u00076\u001a\u0016\u001a7\u000b$\u0003"), 2L),
   spr_u2018_(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("5> \u001c6\u00076\u001a\u0016\u001a7\u000b$\u0003\f\u0000,\u001a"), 3L),
   spr_u2031_(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0015\u000b7\u001d,\u001d1=1\u00017\u000f\"\u000b"), 4L);

   private String spr_u00B6_;
   private long spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   public static spriru spr_u322E__u20DE__u254B_/* $VF was: spr㈮⃞╋ */(long i) {
      spriru[] aspriru = values();

      int a;
      for (int k = a = 0; k < aspriru.length; k = ++a) {
         if (i == aspriru[a].spr_u2540_/* $VF was: spr╀ */()) {
            return aspriru[a];
         }
      }

      throw new sprdmia(
         SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0001e\u0006$\u0018 N1\u0006,\u001de\u001d<\u0003'\u0001)\u0001\"\u0017\u0011\u00175\u000b")
      );
   }

   static {
      spriru[] aspriru = new spriru[5];
      boolean flag = true;
      aspriru[0] = spr_u2026_;
      aspriru[1] = spr_u201C_;
      aspriru[2] = spr_u203C_;
      aspriru[3] = spr_u2018_;
      aspriru[4] = spr_u2031_;
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   private spriru(String name, long value) {
      this.spr_u00B6_ = name;
      this.spr_u201D_ = value;
   }
}
