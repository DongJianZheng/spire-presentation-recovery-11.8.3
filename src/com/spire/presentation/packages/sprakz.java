package com.spire.presentation.packages;

public enum sprakz {
   spr_u2018_(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0016:\u00189"), (byte)0),
   spr_u2019_(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u000e>\n$"), (byte)1),
   spr_u203C_(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("48\u001d2\u000b9"), (byte)2),
   spr_u201C_(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("=2\u001a8\u000b6\r>\u000f2"), (byte)3),
   spr_u2026_(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("*4\u000b>\t#"), (byte)4),
   spr_u2031_(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("*.\n#\u001c:"), (byte)5);

   private byte spr_u2020_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   static {
      sprakz[] asprakz = new sprakz[6];
      boolean flag = true;
      asprakz[0] = spr_u2018_;
      asprakz[1] = spr_u2019_;
      asprakz[2] = spr_u203C_;
      asprakz[3] = spr_u201C_;
      asprakz[4] = spr_u2026_;
      asprakz[5] = spr_u2031_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprakz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
