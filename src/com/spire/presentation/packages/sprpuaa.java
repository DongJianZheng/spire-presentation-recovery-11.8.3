package com.spire.presentation.packages;

public enum sprpuaa {
   spr_u00AE_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0012\u000b\u0013\u0004\u0017\u0002\u0018"), 0L),
   spr_u00B6_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f# \u000e\b\t\u0017\u0015\t\u001b"), 1L),
   spr_u2018_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#&\u0018\r\t\u0014\b84\u0006\u0012\u0003\u0010\u0002\u000f"), 2L),
   spr_u2122_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#3\u0019\u001f\b"), 4L),
   spr_u2019_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#1\u0019\u0015\b\u000e\u001f\u0002\u000f"), 8L),
   spr_u2020_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#$\u000e\b\f\u0017\u0015\t\u001b"), 16L),
   spr_u203C_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#4\u0019\u000b\u0019\u0004\b"), 32L),
   spr_u2022_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#7\u0013\u0014\u0015\u0013\u0015\b\u0012"), 64L),
   spr_u2031_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#&\u000f\u0017\u0019\u0004\b8.\u0006\b\u000e\u0013"), 128L),
   spr_u2021_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#5\u0013\u0013\u001d\u0013\u0015\b\u0012"), 256L),
   spr_u2026_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b\u001f\f#2\u0012\u0000\u000e\b\t\u0017\u0015\t\u001b"), 512L);

   private long spr_u00A9_;
   private String spr_u201C_;

   public static sprpuaa spr_u2594__u3180_/* $VF was: spr▔ㆀ */(long i) {
      sprpuaa[] asprpuaa = values();

      int a;
      for (int k = a = 0; k < asprpuaa.length; k = ++a) {
         if (i == asprpuaa[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprpuaa[a];
         }
      }

      throw new sprdmia(
         sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ")\u0013G\u0014\u0006\n\u0002\\\u0013\u0014\u000e\u000fG\u000f\u0013\u000e\u000e\u0012\u0000=\u000b\u0015\u0000\u0012\n\u0019\t\b"
         )
      );
   }

   static {
      sprpuaa[] asprpuaa = new sprpuaa[11];
      boolean flag = true;
      asprpuaa[0] = spr_u00AE_;
      asprpuaa[1] = spr_u00B6_;
      asprpuaa[2] = spr_u2018_;
      asprpuaa[3] = spr_u2122_;
      asprpuaa[4] = spr_u2019_;
      asprpuaa[5] = spr_u2020_;
      asprpuaa[6] = spr_u203C_;
      asprpuaa[7] = spr_u2022_;
      asprpuaa[8] = spr_u2031_;
      asprpuaa[9] = spr_u2021_;
      asprpuaa[10] = spr_u2026_;
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00A9_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   private sprpuaa(String name, long value) {
      this.spr_u201C_ = name;
      this.spr_u00A9_ = value;
   }
}
