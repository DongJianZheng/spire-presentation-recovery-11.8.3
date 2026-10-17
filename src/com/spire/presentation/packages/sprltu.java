package com.spire.presentation.packages;

public enum sprltu {
   spr_u2018_(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("A.P%r)z%p"), 0L),
   spr_u203C_(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("!w\bu3|"), 1L),
   spr_u2026_(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("u#].b!x)p"), 2L);

   private String spr_u2020_;
   private long spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public static sprltu spr_u2476__u2578_/* $VF was: spr⑶╸ */(long i) {
      sprltu[] asprltu = values();

      int a;
      for (int k = a = 0; k < asprltu.length; k = ++a) {
         if (i == asprltu[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprltu[a];
         }
      }

      throw new sprdmia(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e{`|!b%44|)g`g9y\"{,{'m\u0014m0q"));
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   static {
      sprltu[] asprltu = new sprltu[3];
      boolean flag = true;
      asprltu[0] = spr_u2018_;
      asprltu[1] = spr_u203C_;
      asprltu[2] = spr_u2026_;
   }

   private sprltu(String name, long value) {
      this.spr_u2020_ = name;
      this.spr_u201D_ = value;
   }
}
