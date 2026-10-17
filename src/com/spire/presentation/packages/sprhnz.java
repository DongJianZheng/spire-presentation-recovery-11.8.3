package com.spire.presentation.packages;

public enum sprhnz {
   spr_u2020_(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b,B&"), (byte)0),
   spr_u203C_(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j,^.Y/M\u001cd*H'I-"), (byte)1),
   spr_u201D_(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d*H'I-s\u0002B's\u0013^,X&O7I'"), (byte)2),
   spr_u201C_(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013^,X&O7I'"), (byte)3),
   spr_u2026_(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|1C7I X&H\u001cj,^.Y/M\u001cd*H'I-"), (byte)4);

   private String spr_u00B6_;
   private byte spr_u2018_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   static {
      sprhnz[] asprhnz = new sprhnz[5];
      boolean flag = true;
      asprhnz[0] = spr_u2020_;
      asprhnz[1] = spr_u203C_;
      asprhnz[2] = spr_u201D_;
      asprhnz[3] = spr_u201C_;
      asprhnz[4] = spr_u2026_;
   }

   private sprhnz(String name, byte value) {
      this.spr_u00B6_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
