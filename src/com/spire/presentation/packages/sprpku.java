package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;

public enum sprpku {
   spr_u203C_(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fy\u000er,~$r."), 0L),
   spr_u201D_(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("+c\u001en:r\u000by3"), 1L),
   spr_u2031_(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("+c\u001en:r\u000by3"), 2L);

   private String spr_u2020_;
   private long spr_u2026_;

   static {
      sprpku[] asprpku = new sprpku[3];
      boolean flag = true;
      asprpku[0] = spr_u203C_;
      asprpku[1] = spr_u201D_;
      asprpku[2] = spr_u2031_;
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public static sprpku spr_u2536__u2578_/* $VF was: spr┶╸ */(long i) {
      sprpku[] asprpku = values();

      int a;
      for (int k = a = 0; k < asprpku.length; k = ++a) {
         if (i == asprpku[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprpku[a];
         }
      }

      throw new sprdmia(
         PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ")\u0018G\u001f\u0006\u0001\u0002W\u0013\u001f\u000e\u0004G\u0004\u001e\u001a\u0005\u0018\u000b\u0018\u0000\u000e3\u000e\u0017\u0012"
         )
      );
   }

   private sprpku(String name, long value) {
      this.spr_u2020_ = name;
      this.spr_u2026_ = value;
   }
}
