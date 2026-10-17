package com.spire.presentation.packages;

public enum spreoz {
   spr_u00B6_(sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("r_K"), (byte)0),
   spr_u2031_(sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_LV]YY"), (byte)1),
   spr_u201C_(sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("yW^_X"), (byte)2),
   spr_u203C_(sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("sNT_N"), (byte)3),
   spr_u2020_(sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("tSTY"), (byte)4);

   private String spr_u2026_;
   private byte spr_u201D_;

   static {
      spreoz[] aspreoz = new spreoz[5];
      boolean flag = true;
      aspreoz[0] = spr_u00B6_;
      aspreoz[1] = spr_u2031_;
      aspreoz[2] = spr_u201C_;
      aspreoz[3] = spr_u203C_;
      aspreoz[4] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public static spreoz spr_u2531__u2591_/* $VF was: spr┱░ */(int i) {
      spreoz[] aspreoz = values();

      int a;
      for (int k = a = 0; k < aspreoz.length; k = ++a) {
         if (i == aspreoz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return aspreoz[a];
         }
      }

      throw new sprdmia(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]83?r!vwg?z$3$g%z9t\u0016\u007f>t9~2}#"));
   }

   private spreoz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
