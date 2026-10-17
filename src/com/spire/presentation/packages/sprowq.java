package com.spire.presentation.packages;

public enum sprowq {
   spr_u203C_(sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("9]\u0019W"), (byte)-1),
   spr_u201C_(sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0001W\u0019F"), (byte)0),
   spr_u2018_(sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("4S\u001b^"), (byte)1),
   spr_u2031_(sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */("!W\u0005P"), (byte)2);

   private String spr_u2026_;
   private byte spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   static {
      sprowq[] asprowq = new sprowq[4];
      boolean flag = true;
      asprowq[0] = spr_u203C_;
      asprowq[1] = spr_u201C_;
      asprowq[2] = spr_u2018_;
      asprowq[3] = spr_u2031_;
   }

   public static sprowq spr_u215F__u2539_/* $VF was: spr⅟┹ */(long i) {
      sprowq[] asprowq = values();

      int a;
      for (int k = a = 0; k < asprowq.length; k = ++a) {
         if (i == asprowq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprowq[a];
         }
      }

      throw new sprdmia(sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */(":STT\u0015J\u0011\u001c\u0000T\u001dOTO\rQ\u0016S\u0018S\u0013E E\u0004Y"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   private sprowq(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
