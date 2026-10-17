package com.spire.presentation.packages;

public enum sprepz {
   spr_u201D_("Simple", (byte)0),
   spr_u2026_(sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */("5$\u00049\u001e8\u00158"), (byte)1),
   spr_u2018_("Title", (byte)2),
   spr_u2031_(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("{gZm\\pJg"), (byte)3),
   spr_u00B6_(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("NFaHvFp"), (byte)4),
   spr_u2019_(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("C[a"), (byte)5);

   private String spr_u201C_;
   private byte spr_u2020_;

   static {
      sprepz[] asprepz = new sprepz[6];
      boolean flag = true;
      asprepz[0] = spr_u201D_;
      asprepz[1] = spr_u2026_;
      asprepz[2] = spr_u2018_;
      asprepz[3] = spr_u2031_;
      asprepz[4] = spr_u00B6_;
      asprepz[5] = spr_u2019_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public static sprepz spr_u253C__u2591_/* $VF was: spr┼░ */(int i) {
      sprepz[] asprepz = values();

      int a;
      for (int k = a = 0; k < asprepz.length; k = ++a) {
         if (i == asprepz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprepz[a];
         }
      }

      throw new sprdmia(sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */(">3P4\u0011*\u0015|\u00044\u0019/P/\u0004.\u00192\u0017\u001d\u001c5\u00172\u001d9\u001e("));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprepz(String name, byte value) {
      this.spr_u201C_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
