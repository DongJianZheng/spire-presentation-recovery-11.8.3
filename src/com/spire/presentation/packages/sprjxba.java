package com.spire.presentation.packages;

public enum sprjxba {
   spr_u2018_(sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X[xQ"), (byte)0),
   spr_u2026_(sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("YCxkP]zX"), (byte)1),
   spr_u201D_(sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("DQpQdFsZuQ"), (byte)2);

   private String spr_u2020_;
   private byte spr_u203C_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      sprjxba[] asprjxba = new sprjxba[3];
      boolean flag = true;
      asprjxba[0] = spr_u2018_;
      asprjxba[1] = spr_u2026_;
      asprjxba[2] = spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   private sprjxba(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
