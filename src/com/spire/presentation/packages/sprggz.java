package com.spire.presentation.packages;

public enum sprggz {
   spr_u201C_(sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001R7_9M"), (byte)0),
   spr_u2026_(sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013]2[%P"), (byte)1),
   spr_u2020_(sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("n2W.J%L"), (byte)2),
   spr_u203C_(sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eQ.["), (byte)3);

   private byte spr_u2018_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   static {
      sprggz[] asprggz = new sprggz[4];
      boolean flag = true;
      asprggz[0] = spr_u201C_;
      asprggz[1] = spr_u2026_;
      asprggz[2] = spr_u2020_;
      asprggz[3] = spr_u203C_;
   }

   private sprggz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
