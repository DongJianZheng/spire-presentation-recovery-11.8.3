package com.spire.presentation.packages;

public enum sprvbr {
   spr_u2031_(sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("39\u00167\u00051\u001a"), (byte)0),
   spr_u2020_(sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("48\u0016\"\u0003"), (byte)1);

   private String spr_u203C_;
   private byte spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public static sprvbr spr_u252F__u2539_/* $VF was: spr┯┹ */(long i) {
      sprvbr[] asprvbr = values();

      int a;
      for (int k = a = 0; k < asprvbr.length; k = ++a) {
         if (i == asprvbr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprvbr[a];
         }
      }

      throw new sprdmia(sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0018p\u001f1\u00015W$\u001f9\u0004p\u0004)\u001a2\u0018<\u00187\u000e\u0004\u000e \u0012"));
   }

   static {
      sprvbr[] asprvbr = new sprvbr[2];
      boolean flag = true;
      asprvbr[0] = spr_u2031_;
      asprvbr[1] = spr_u2020_;
   }

   private sprvbr(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
