package com.spire.presentation.packages;

public enum sprtgz {
   spr_u2026_(sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u0004\u0001\u0010\u000e\t"), (byte)0),
   spr_u2031_(sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001a\u0011\u0000\b\u000e\u0011\u0006\u0006"), (byte)1),
   spr_u203C_(sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0000\u0002\f0$\u001a\u0011\u0000\b\u000e\u0011\u0006\u0006"), (byte)2);

   private String spr_u2018_;
   private byte spr_u201D_;

   public static sprtgz spr_u21AE__u2591_/* $VF was: spr↮░ */(int i) {
      sprtgz[] asprtgz = values();

      int a;
      for (int k = a = 0; k < asprtgz.length; k = ++a) {
         if (i == asprtgz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprtgz[a];
         }
      }

      throw new sprdmia(
         sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\nO\r\u000e\u0013\nE\u001b\r\u0006\u0016O\u0016\u001b\u0017\u0006\u000b\b$\u0003\f\b\u000b\u0002\u0000\u0001\u0011")
      );
   }

   static {
      sprtgz[] asprtgz = new sprtgz[3];
      boolean flag = true;
      asprtgz[0] = spr_u2026_;
      asprtgz[1] = spr_u2031_;
      asprtgz[2] = spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   private sprtgz(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
