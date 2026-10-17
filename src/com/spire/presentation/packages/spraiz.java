package com.spire.presentation.packages;

public enum spraiz {
   spr_u201D_("Normal", (byte)0),
   spr_u2020_("Bold", (byte)1);

   private String spr_u2026_;
   private byte spr_u203C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      spraiz[] aspraiz = new spraiz[2];
      boolean flag = true;
      aspraiz[0] = spr_u201D_;
      aspraiz[1] = spr_u2020_;
   }

   private spraiz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
