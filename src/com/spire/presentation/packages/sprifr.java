package com.spire.presentation.packages;

public enum sprifr {
   spr_u2026_(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" ^\u0000T"), (byte)-1),
   spr_u201D_(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */("=P\u0003T1r\u0002X\rZ"), (byte)0),
   spr_u2018_(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"P\u001dE1r\u0002X\rZ"), (byte)1),
   spr_u2020_(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" T\u0016E1r\u0002X\rZ"), (byte)2);

   private byte spr_u201C_;
   private String spr_u203C_;

   static {
      sprifr[] asprifr = new sprifr[4];
      boolean flag = true;
      asprifr[0] = spr_u2026_;
      asprifr[1] = spr_u201D_;
      asprifr[2] = spr_u2018_;
      asprifr[3] = spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public static sprifr spr_u25CD__u2539_/* $VF was: spr◍┹ */(long i) {
      sprifr[] asprifr = values();

      int a;
      for (int k = a = 0; k < asprifr.length; k = ++a) {
         if (i == asprifr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprifr[a];
         }
      }

      throw new sprdmia(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cBrE3[7\r&E;^r^+@0B>B5T\u0006T\"H"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   private sprifr(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
