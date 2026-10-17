package com.spire.presentation.packages;

public enum sprzlz {
   spr_u2018_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001151?"), (byte)0),
   spr_u00AE_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t066>"), (byte)1),
   spr_u00B6_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b5+.:>"), (byte)2),
   spr_u2026_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b;,2"), (byte)3),
   spr_u00A9_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016048\u0005\u001b;,2"), (byte)4),
   spr_u203C_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b5+\u0005\u001b;,2"), (byte)5),
   spr_u201D_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b5+\u0005\u001b5+\u0005\u001b;,2"), (byte)6),
   spr_u2020_(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b;)?"), (byte)7);

   private byte spr_u201C_;
   private String spr_u2031_;

   public static sprzlz spr_u2538__u2593_/* $VF was: spr┸▓ */(long i) {
      sprzlz[] asprzlz = values();

      int a;
      for (int k = a = 0; k < asprzlz.length; k = ++a) {
         if (i == asprzlz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprzlz[a];
         }
      }

      throw new sprdmia(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00115\u007f2>,:z+26)\u007f)+(648\u001b33842?1."));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   static {
      sprzlz[] asprzlz = new sprzlz[8];
      boolean flag = true;
      asprzlz[0] = spr_u2018_;
      asprzlz[1] = spr_u00AE_;
      asprzlz[2] = spr_u00B6_;
      asprzlz[3] = spr_u2026_;
      asprzlz[4] = spr_u00A9_;
      asprzlz[5] = spr_u203C_;
      asprzlz[6] = spr_u201D_;
      asprzlz[7] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   private sprzlz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
