package com.spire.presentation.packages;

public enum sprlmz {
   spr_u00B6_(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u00138\u0015-"), (byte)0),
   spr_u2019_("End", (byte)1),
   spr_u2018_("Left", (byte)2),
   spr_u201D_("Right", (byte)3),
   spr_u2026_(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("M2`#k%"), (byte)4),
   spr_u2031_(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d{$z>h."), (byte)5);

   private String spr_u201C_;
   private byte spr_u203C_;

   static {
      sprlmz[] asprlmz = new sprlmz[6];
      boolean flag = true;
      asprlmz[0] = spr_u00B6_;
      asprlmz[1] = spr_u2019_;
      asprlmz[2] = spr_u2018_;
      asprlmz[3] = spr_u201D_;
      asprlmz[4] = spr_u2026_;
      asprlmz[5] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   private sprlmz(String name, byte value) {
      this.spr_u201C_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
