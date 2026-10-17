package com.spire.presentation.packages;

public enum sprhlz {
   spr_u203C_(sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0015Y\u000e^\u0014B\u0015B\t"), (byte)0),
   spr_u2026_(sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0011^\nh-_\u0013C\u001fh)G\u001bT\u001f"), (byte)1);

   private byte spr_u201D_;
   private String spr_u2031_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   static {
      sprhlz[] asprhlz = new sprhlz[2];
      boolean flag = true;
      asprhlz[0] = spr_u203C_;
      asprhlz[1] = spr_u2026_;
   }

   private sprhlz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
