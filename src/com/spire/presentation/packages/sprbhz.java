package com.spire.presentation.packages;

public enum sprbhz {
   spr_u201D_("Normal", (byte)0),
   spr_u2018_("Italic", (byte)1),
   spr_u2031_(sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\"d)y5m"), (byte)2);

   private String spr_u2026_;
   private byte spr_u203C_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   static {
      sprbhz[] asprbhz = new sprbhz[3];
      boolean flag = true;
      asprbhz[0] = spr_u201D_;
      asprbhz[1] = spr_u2018_;
      asprbhz[2] = spr_u2031_;
   }

   public static sprbhz spr_u253F__u2594_/* $VF was: spr┿▔ */(long i) {
      sprbhz[] asprbhz = values();

      int a;
      for (int k = a = 0; k < asprbhz.length; k = ++a) {
         if (i == asprbhz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprbhz[a];
         }
      }

      throw new sprdmia(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007CiD(Z,\f=D _i_0A+C%C.U\u001dU9I"));
   }

   private sprbhz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
