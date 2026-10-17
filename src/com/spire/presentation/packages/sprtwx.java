package com.spire.presentation.packages;

public enum sprtwx {
   spr_u2018_(sprvqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\n<\u0000"), (byte)-1),
   spr_u2020_("False", (byte)0),
   spr_u2026_("True", (byte)1);

   private String spr_u201D_;
   private byte spr_u2031_;

   static {
      sprtwx[] asprtwx = new sprtwx[3];
      boolean flag = true;
      asprtwx[0] = spr_u2018_;
      asprtwx[1] = spr_u2020_;
      asprtwx[2] = spr_u2026_;
   }

   public static sprtwx spr_u2517__u2585_/* $VF was: spr┗▅ */(long i) {
      sprtwx[] asprtwx = values();

      int a;
      for (int k = a = 0; k < asprtwx.length; k = ++a) {
         if (i == asprtwx[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprtwx[a];
         }
      }

      throw new sprdmia(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}5ztdp2az|a5al\u007fw}y}rkAkew"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprtwx(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
