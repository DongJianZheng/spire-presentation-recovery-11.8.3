package com.spire.presentation.packages;

public enum sprjjz {
   spr_u201C_(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001b:\u0011"), (byte)0),
   spr_u2018_(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0015'\u001c"), (byte)1),
   spr_u201D_(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("';\u0018=\u0010"), (byte)2),
   spr_u2020_(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001b\u000b01\u0012=\u001a1\u0010"), (byte)3);

   private String spr_u2026_;
   private byte spr_u2031_;

   static {
      sprjjz[] asprjjz = new sprjjz[4];
      boolean flag = true;
      asprjjz[0] = spr_u201C_;
      asprjjz[1] = spr_u2018_;
      asprjjz[2] = spr_u201D_;
      asprjjz[3] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public static sprjjz spr_u257A__u2592_/* $VF was: spr╺▒ */(long i) {
      sprjjz[] asprjjz = values();

      int a;
      for (int k = a = 0; k < asprjjz.length; k = ++a) {
         if (i == asprjjz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprjjz[a];
         }
      }

      throw new sprdmia(
         sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "#\u0013M\u0014\f\n\b\\\u0019\u0014\u0004\u000fM\u000f\u0019\u000e\u0004\u0012\n=\u0001\u0015\n\u0012\u0000\u0019\u0003\b"
         )
      );
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   private sprjjz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
