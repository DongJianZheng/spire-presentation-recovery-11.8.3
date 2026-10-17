package com.spire.presentation.packages;

public enum sprwss {
   spr_u2031_(sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("-E\rO"), (byte)0),
   spr_u203C_(sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */(",]\ru/C\rO"), (byte)1),
   spr_u2026_(sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("1O\u0005O\u0011X\u0006D\u0000O"), (byte)2);

   private byte spr_u2020_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   static {
      sprwss[] asprwss = new sprwss[3];
      boolean flag = true;
      asprwss[0] = spr_u2031_;
      asprwss[1] = spr_u203C_;
      asprwss[2] = spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprwss(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
