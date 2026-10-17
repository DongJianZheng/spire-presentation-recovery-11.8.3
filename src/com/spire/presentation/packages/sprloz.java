package com.spire.presentation.packages;

public enum sprloz {
   spr_u2026_(spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("61\u0019+\u00180"), (byte)0),
   spr_u2020_(spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u001a)"), (byte)1);

   private byte spr_u203C_;
   private String spr_u2031_;

   static {
      sprloz[] asprloz = new sprloz[2];
      boolean flag = true;
      asprloz[0] = spr_u2026_;
      asprloz[1] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprloz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
