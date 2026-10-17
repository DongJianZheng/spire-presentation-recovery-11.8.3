package com.spire.presentation.packages;

public enum sprcyba {
   spr_u203C_(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("h&H,"), (byte)0),
   spr_u2018_(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("i>H\u0016j H,"), (byte)1),
   spr_u2020_(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("t,@,T;C'E,"), (byte)2);

   private String spr_u201D_;
   private byte spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   static {
      sprcyba[] asprcyba = new sprcyba[3];
      boolean flag = true;
      asprcyba[0] = spr_u203C_;
      asprcyba[1] = spr_u2018_;
      asprcyba[2] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   private sprcyba(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
