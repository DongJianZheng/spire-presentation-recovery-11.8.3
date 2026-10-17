package com.spire.presentation.packages;

public enum sprqnz {
   spr_u2018_(sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u001eF\u0004C\u000bU\u000e"), (byte)0),
   spr_u201C_("Lines", (byte)1),
   spr_u203C_(sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t]+Q"), (byte)2),
   spr_u2031_(sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("w0F3Q"), (byte)3);

   private byte spr_u2026_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public static sprqnz spr_u2546__u2595_/* $VF was: spr╆▕ */(int i) {
      sprqnz[] asprqnz = values();

      int a;
      for (int k = a = 0; k < asprqnz.length; k = ++a) {
         if (i == asprqnz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprqnz[a];
         }
      }

      throw new sprdmia(sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0005\u0007\u0002F\u001cBJS\u0002N\u0019\u0007\u0019S\u0018N\u0004@+K\u0003@\u0004J\u000fI\u001e"));
   }

   static {
      sprqnz[] asprqnz = new sprqnz[4];
      boolean flag = true;
      asprqnz[0] = spr_u2018_;
      asprqnz[1] = spr_u201C_;
      asprqnz[2] = spr_u203C_;
      asprqnz[3] = spr_u2031_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   private sprqnz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
