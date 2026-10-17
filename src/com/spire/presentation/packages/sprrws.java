package com.spire.presentation.packages;

public enum sprrws {
   spr_u2018_(sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("VYvS"), (byte)0),
   spr_u2031_(sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("WAvi^YvB"), (byte)1),
   spr_u203C_(sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("JS~SjD}X{S"), (byte)2);

   private byte spr_u2020_;
   private String spr_u201D_;

   static {
      sprrws[] asprrws = new sprrws[3];
      boolean flag = true;
      asprrws[0] = spr_u2018_;
      asprrws[1] = spr_u2031_;
      asprrws[2] = spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprrws(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
