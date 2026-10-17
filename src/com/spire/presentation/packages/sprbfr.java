package com.spire.presentation.packages;

public enum sprbfr {
   spr_u2026_(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ea>k"), (byte)-1),
   spr_u201D_(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]<g4k"), (byte)0),
   spr_u2031_(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]?{>j"), (byte)1),
   spr_u00B6_(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]8o k"), (byte)2),
   spr_u201C_(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("G>e"), (byte)3);

   private byte spr_u2018_;
   private String spr_u2020_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public static sprbfr spr_u2476__u253A_/* $VF was: spr⑶┺ */(long i) {
      sprbfr[] asprbfr = values();

      int a;
      for (int k = a = 0; k < asprbfr.length; k = ++a) {
         if (i == asprbfr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprbfr[a];
         }
      }

      throw new sprdmia(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eapf1x5.$f9}p})c2a<a7w\u0004w k"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   static {
      sprbfr[] asprbfr = new sprbfr[5];
      boolean flag = true;
      asprbfr[0] = spr_u2026_;
      asprbfr[1] = spr_u201D_;
      asprbfr[2] = spr_u2031_;
      asprbfr[3] = spr_u00B6_;
      asprbfr[4] = spr_u201C_;
   }

   private sprbfr(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
