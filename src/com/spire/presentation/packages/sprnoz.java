package com.spire.presentation.packages;

public enum sprnoz {
   spr_u201D_("True", (byte)0),
   spr_u2020_(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@8`2"), (byte)1),
   spr_u2018_(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014a9j>z>a9"), (byte)2);

   private String spr_u203C_;
   private byte spr_u2031_;

   static {
      sprnoz[] asprnoz = new sprnoz[3];
      boolean flag = true;
      asprnoz[0] = spr_u201D_;
      asprnoz[1] = spr_u2020_;
      asprnoz[2] = spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   private sprnoz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
