package com.spire.presentation.packages;

public enum sprfgz {
   spr_u2031_("Top", (byte)0),
   spr_u203C_(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("f^OSGR"), (byte)1),
   spr_u00B6_("Bottom", (byte)2),
   spr_u2020_(sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u000fC\u0015"), (byte)3),
   spr_u2026_(sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001bD\u001f[\u0013Y\u001f"), (byte)4);

   private byte spr_u2018_;
   private String spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   static {
      sprfgz[] asprfgz = new sprfgz[5];
      boolean flag = true;
      asprfgz[0] = spr_u2031_;
      asprfgz[1] = spr_u203C_;
      asprfgz[2] = spr_u00B6_;
      asprfgz[3] = spr_u2020_;
      asprfgz[4] = spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprfgz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
