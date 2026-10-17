package com.spire.presentation.packages;

public enum sprvyfa {
   spr_u2026_(""),
   spr_u2020_(" "),
   spr_u2018_("."),
   spr_u201D_(","),
   spr_u201C_("-");

   private String spr_u203C_;

   public String spr_u2447__u201C__uFEFF__u2014_/* $VF was: spr⑇“﻿— */() {
      return this.spr_u203C_;
   }

   static {
      sprvyfa[] asprvyfa = new sprvyfa[5];
      boolean flag = true;
      asprvyfa[0] = spr_u2026_;
      asprvyfa[1] = spr_u2020_;
      asprvyfa[2] = spr_u2018_;
      asprvyfa[3] = spr_u201D_;
      asprvyfa[4] = spr_u201C_;
   }

   private sprvyfa(String arg2) {
      this.spr_u203C_ = arg2;
   }
}
