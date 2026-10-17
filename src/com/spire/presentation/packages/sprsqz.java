package com.spire.presentation.packages;

public enum sprsqz {
   spr_u2020_(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a<:6"), (byte)0),
   spr_u203C_(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000;?=7"), (byte)1),
   spr_u2019_(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016: >5#"), (byte)2),
   spr_u2031_(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013!57=6:'"), (byte)3),
   spr_u201C_(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b5'7;"), (byte)4),
   spr_u2026_(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a<\u000b\u001715==17"), (byte)5);

   private String spr_u00B6_;
   private byte spr_u201D_;

   static {
      sprsqz[] asprsqz = new sprsqz[6];
      boolean flag = true;
      asprsqz[0] = spr_u2020_;
      asprsqz[1] = spr_u203C_;
      asprsqz[2] = spr_u2019_;
      asprsqz[3] = spr_u2031_;
      asprsqz[4] = spr_u201C_;
      asprsqz[5] = spr_u2026_;
   }

   public static sprsqz spr_u222F__u2594_/* $VF was: spr∯▔ */(int i) {
      sprsqz[] asprsqz = values();

      int a;
      for (int k = a = 0; k < asprsqz.length; k = ++a) {
         if (i == asprsqz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprsqz[a];
         }
      }

      throw new sprdmia(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("Js$teja<ptmo$opnmrc]hucriyjh"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   private sprsqz(String name, byte value) {
      this.spr_u00B6_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
