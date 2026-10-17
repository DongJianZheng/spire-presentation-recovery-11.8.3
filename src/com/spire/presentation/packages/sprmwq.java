package com.spire.presentation.packages;

public enum sprmwq {
   spr_u2020_(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("V#\\\tf+j#f)"), (byte)-1),
   spr_u203C_(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\"m("), (byte)0),
   spr_u201D_(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("B!t,z>"), (byte)1);

   private String spr_u2018_;
   private byte spr_u2026_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public static sprmwq spr_u2546__u2539_/* $VF was: spr╆┹ */(long i) {
      sprmwq[] asprmwq = values();

      int a;
      for (int k = a = 0; k < asprmwq.length; k = ++a) {
         if (i == asprmwq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprmwq[a];
         }
      }

      throw new sprdmia(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\"#%b;fmw%j>#>z a\"o\"d4W4s("));
   }

   static {
      sprmwq[] asprmwq = new sprmwq[3];
      boolean flag = true;
      asprmwq[0] = spr_u2020_;
      asprmwq[1] = spr_u203C_;
      asprmwq[2] = spr_u201D_;
   }

   private sprmwq(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
