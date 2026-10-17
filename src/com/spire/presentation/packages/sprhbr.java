package com.spire.presentation.packages;

public enum sprhbr {
   spr_u201D_(sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("P'p-"), (byte)-1),
   spr_u2031_(sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("L-r)j!h-"), (byte)0),
   spr_u2020_(sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ew0{,"), (byte)1);

   private byte spr_u2018_;
   private String spr_u2026_;

   public static sprhbr spr_u2502__u2539_/* $VF was: spr│┹ */(long i) {
      sprhbr[] asprhbr = values();

      int a;
      for (int k = a = 0; k < asprhbr.length; k = ++a) {
         if (i == asprhbr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprhbr[a];
         }
      }

      throw new sprdmia(sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("P'> \u007f>{hj w;>;g%|'r'y1J1n-"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   static {
      sprhbr[] asprhbr = new sprhbr[3];
      boolean flag = true;
      asprhbr[0] = spr_u201D_;
      asprhbr[1] = spr_u2031_;
      asprhbr[2] = spr_u2020_;
   }

   private sprhbr(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
