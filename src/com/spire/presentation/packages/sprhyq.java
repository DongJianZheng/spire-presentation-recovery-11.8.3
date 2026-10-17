package com.spire.presentation.packages;

public enum sprhyq {
   spr_u2020_(sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("L5l?"), (byte)-1),
   spr_u2018_(sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bE\u0018"), (byte)0),
   spr_u203C_(sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012Q\u0016"), (byte)1);

   private String spr_u201D_;
   private byte spr_u2031_;

   static {
      sprhyq[] asprhyq = new sprhyq[3];
      boolean flag = true;
      asprhyq[0] = spr_u2020_;
      asprhyq[1] = spr_u2018_;
      asprhyq[2] = spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public static sprhyq spr_u2046__u253A_/* $VF was: spr⁆┺ */(int i) {
      sprhyq[] asprhyq = values();

      int a;
      for (int k = a = 0; k < asprhyq.length; k = ++a) {
         if (i == asprhyq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprhyq[a];
         }
      }

      throw new sprdmia(
         sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "<\u0007R\u0000\u0013\u001e\u0017H\u0006\u0000\u001b\u001bR\u001b\u000b\u0005\u0010\u0007\u001e\u0007\u0015\u0011&\u0011\u0002\r"
         )
      );
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   private sprhyq(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
