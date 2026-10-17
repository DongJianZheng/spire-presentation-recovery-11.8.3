package com.spire.presentation.packages;

public enum sprtfz {
   spr_u201D_(sprvdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{<Q-h\rX\u0006e0P1C"), (byte)0),
   spr_u203C_(sprvdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c6G\u0006c6h\u001bX-C6Z"), (byte)1);

   private String spr_u2020_;
   private byte spr_u2026_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   static {
      sprtfz[] asprtfz = new sprtfz[2];
      boolean flag = true;
      asprtfz[0] = spr_u201D_;
      asprtfz[1] = spr_u203C_;
   }

   private sprtfz(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
