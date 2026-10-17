package com.spire.presentation.packages;

public enum sprgps {
   spr_u2031_(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */(")6#\u001c\u0019>\u00156\u0019<"), (byte)-1),
   spr_u2020_(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u00101\u0018="), (byte)0),
   spr_u201D_(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0013-\u0012<"), (byte)1),
   spr_u00B6_(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u00149\f="), (byte)2),
   spr_u2026_(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u00123"), (byte)3),
   spr_u203C_(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1=\u00181\u001d\u0007>7\u00133\u00119\u000e3"), (byte)4);

   private byte spr_u2019_;
   private String spr_u2018_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   static {
      sprgps[] asprgps = new sprgps[6];
      boolean flag = true;
      asprgps[0] = spr_u2031_;
      asprgps[1] = spr_u2020_;
      asprgps[2] = spr_u201D_;
      asprgps[3] = spr_u00B6_;
      asprgps[4] = spr_u2026_;
      asprgps[5] = spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   private sprgps(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u2019_ = (byte)value;
   }
}
