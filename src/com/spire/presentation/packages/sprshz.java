package com.spire.presentation.packages;

public enum sprshz {
   spr_u203C_(spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("l#C N<\\%A+"), (byte)0),
   spr_u201D_(spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("|)_-]-[%A+"), (byte)1);

   private byte spr_u2020_;
   private String spr_u2026_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   static {
      sprshz[] asprshz = new sprshz[2];
      boolean flag = true;
      asprshz[0] = spr_u203C_;
      asprshz[1] = spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   private sprshz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
