package com.spire.presentation.packages;

public enum sprdiz {
   spr_u00B6_(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b(.2"), (byte)0),
   spr_u201C_("Normal", (byte)1),
   spr_u2020_("Bold", (byte)2),
   spr_u2019_(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e533"), (byte)3),
   spr_u203C_(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00178>4/0"), (byte)4),
   spr_u2026_(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t2496"), (byte)5);

   private String spr_u2018_;
   private byte spr_u201D_;

   static {
      sprdiz[] asprdiz = new sprdiz[6];
      boolean flag = true;
      asprdiz[0] = spr_u00B6_;
      asprdiz[1] = spr_u201C_;
      asprdiz[2] = spr_u2020_;
      asprdiz[3] = spr_u2019_;
      asprdiz[4] = spr_u203C_;
      asprdiz[5] = spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   private sprdiz(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
