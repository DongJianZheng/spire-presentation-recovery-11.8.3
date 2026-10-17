package com.spire.presentation.packages;

public enum sprhkz {
   spr_u203C_(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e`,l#{"), (byte)0),
   spr_u2020_(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("H:`#e"), (byte)1),
   spr_u201C_(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010h&`#e"), (byte)2),
   spr_u2031_(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("L.e+y1f+m"), (byte)3),
   spr_u201D_(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011x7h0l"), (byte)4),
   spr_u2026_(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("['j6h,n7e#{"), (byte)5);

   private byte spr_u2019_;
   private String spr_u2018_;

   public static sprhkz spr_u2153__u2593_/* $VF was: spr⅓▓ */(long i) {
      sprhkz[] asprhkz = values();

      int a;
      for (int k = a = 0; k < asprhkz.length; k = ++a) {
         if (i == asprhkz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprhkz[a];
         }
      }

      throw new sprdmia(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ffba#\u007f')6a+zbN0h&`'g6M0h5Z6p.l"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   static {
      sprhkz[] asprhkz = new sprhkz[6];
      boolean flag = true;
      asprhkz[0] = spr_u203C_;
      asprhkz[1] = spr_u2020_;
      asprhkz[2] = spr_u201C_;
      asprhkz[3] = spr_u2031_;
      asprhkz[4] = spr_u201D_;
      asprhkz[5] = spr_u2026_;
   }

   private sprhkz(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u2019_ = (byte)value;
   }
}
