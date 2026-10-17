package com.spire.presentation.packages;

public enum sprgpz {
   spr_u201D_(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("R#o-m/"), (byte)0),
   spr_u2031_(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("E%t(m/"), (byte)1),
   spr_u2026_(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("U8h:m/"), (byte)2);

   private byte spr_u2018_;
   private String spr_u203C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public static sprgpz spr_u2536__u2594_/* $VF was: spr┶▔ */(long i) {
      sprgpz[] asprgpz = values();

      int a;
      for (int k = a = 0; k < asprgpz.length; k = ++a) {
         if (i == asprgpz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprgpz[a];
         }
      }

      throw new sprdmia(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("O%!\"`<dju\"h9!9x'c%m%f3U3q/"));
   }

   static {
      sprgpz[] asprgpz = new sprgpz[3];
      boolean flag = true;
      asprgpz[0] = spr_u201D_;
      asprgpz[1] = spr_u2031_;
      asprgpz[2] = spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   private sprgpz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
