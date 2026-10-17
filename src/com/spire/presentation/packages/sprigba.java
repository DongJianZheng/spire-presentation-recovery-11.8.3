package com.spire.presentation.packages;

public enum sprigba {
   spr_u201C_(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\fs\u000fy\u0002r"), (byte)0),
   spr_u00A9_(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0011n\fn"), (byte)1),
   spr_u2018_(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\rp\nr\u0006C0h\u0011u\r{"), (byte)2),
   spr_u201D_(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("-i\u000e~\u0006n"), (byte)3),
   spr_u203C_(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u000b}\u0011y\u0007C0h\u0011u\r{"), (byte)4),
   spr_u2026_(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("0h\u0011u\r{"), (byte)5),
   spr_u2019_(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("-s<X\u0006z\nr\u0006x"), (byte)6);

   private String spr_u2020_;
   private byte spr_u2031_;

   public static sprigba spr_u2339__u322C__u20DD_/* $VF was: spr⌹㈬⃝ */(long i) {
      sprigba[] asprigba = values();

      int a;
      for (int k = a = 0; k < asprigba.length; k = ++a) {
         if (i == asprigba[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprigba[a];
         }
      }

      throw new sprdmia(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("-sCt\u0002j\u0006<\u0017t\noCo\u0017n\nr\u0004]\u000fu\u0004r\u000ey\rh"));
   }

   static {
      sprigba[] asprigba = new sprigba[7];
      boolean flag = true;
      asprigba[0] = spr_u201C_;
      asprigba[1] = spr_u00A9_;
      asprigba[2] = spr_u2018_;
      asprigba[3] = spr_u201D_;
      asprigba[4] = spr_u203C_;
      asprigba[5] = spr_u2026_;
      asprigba[6] = spr_u2019_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   private sprigba(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
