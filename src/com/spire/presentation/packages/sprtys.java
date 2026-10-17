package com.spire.presentation.packages;

public enum sprtys {
   spr_u00B6_(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("3i\u001ej\u0014g\u001f"), (byte)0),
   spr_u2031_(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0004k\u0013c\u0003"), (byte)1),
   spr_u203C_(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("4t\u0003i\u0003"), (byte)2),
   spr_u201D_(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"n\u0010t\u0014b.U\u0005t\u0018h\u0016"), (byte)3),
   spr_u2019_(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0005t\u0018h\u0016"), (byte)4),
   spr_u201C_(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("8h\u001do\u001fc.U\u0005t\u0018h\u0016"), (byte)5);

   private String spr_u2018_;
   private byte spr_u2020_;

   static {
      sprtys[] asprtys = new sprtys[6];
      boolean flag = true;
      asprtys[0] = spr_u00B6_;
      asprtys[1] = spr_u2031_;
      asprtys[2] = spr_u203C_;
      asprtys[3] = spr_u201D_;
      asprtys[4] = spr_u2019_;
      asprtys[5] = spr_u201C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   private sprtys(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
