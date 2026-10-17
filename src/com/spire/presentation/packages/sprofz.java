package com.spire.presentation.packages;

public enum sprofz {
   spr_u2031_(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a;:1"), (byte)0),
   spr_u2018_(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001196;''10"), (byte)1),
   spr_u201D_(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011:3&5\"10"), (byte)2);

   private String spr_u2026_;
   private byte spr_u203C_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   static {
      sprofz[] asprofz = new sprofz[3];
      boolean flag = true;
      asprofz[0] = spr_u2031_;
      asprofz[1] = spr_u2018_;
      asprofz[2] = spr_u201D_;
   }

   public static sprofz spr_u2550__u2594_/* $VF was: spr═▔ */(long i) {
      sprofz[] asprofz = values();

      int a;
      for (int k = a = 0; k < asprofz.length; k = ++a) {
         if (i == asprofz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprofz[a];
         }
      }

      throw new sprdmia(sprukaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006|h{)e-3<{!`h`1~*|$|/j\u001cj8v"));
   }

   private sprofz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
