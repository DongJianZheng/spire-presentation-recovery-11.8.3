package com.spire.presentation.packages;

public enum sprwlz {
   spr_u2031_(sprtmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("J%j/"), (byte)0),
   spr_u2020_(sprtmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("W#j-h/"), (byte)1),
   spr_u2018_(sprtmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@%q(h/"), (byte)2);

   private byte spr_u203C_;
   private String spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      sprwlz[] asprwlz = new sprwlz[3];
      boolean flag = true;
      asprwlz[0] = spr_u2031_;
      asprwlz[1] = spr_u2020_;
      asprwlz[2] = spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprwlz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
