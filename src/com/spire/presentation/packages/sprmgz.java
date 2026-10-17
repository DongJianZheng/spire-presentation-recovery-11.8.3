package com.spire.presentation.packages;

public enum sprmgz {
   spr_u203C_(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("j(X.M"), (byte)0),
   spr_u00A9_("End", (byte)1),
   spr_u2019_("Left", (byte)2),
   spr_u2031_("Right", (byte)3),
   spr_u00B6_(sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/:\u0002+\t-"), (byte)4),
   spr_u2018_(sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0019,\u00186\n&"), (byte)5),
   spr_u201D_(sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0001/\u0018&"), (byte)6);

   private String spr_u201C_;
   private byte spr_u2026_;

   public static sprmgz spr_u2121__u2544_/* $VF was: spr℡╄ */(long i) {
      sprmgz[] asprmgz = values();

      int a;
      for (int k = a = 0; k < asprmgz.length; k = ++a) {
         if (i == asprmgz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprmgz[a];
         }
      }

      throw new sprdmia(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012V|Q=O9\u0019(Q5J|J%T>V0V;@\b@,\\"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   static {
      sprmgz[] asprmgz = new sprmgz[7];
      boolean flag = true;
      asprmgz[0] = spr_u203C_;
      asprmgz[1] = spr_u00A9_;
      asprmgz[2] = spr_u2019_;
      asprmgz[3] = spr_u2031_;
      asprmgz[4] = spr_u00B6_;
      asprmgz[5] = spr_u2018_;
      asprmgz[6] = spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   private sprmgz(String name, byte value) {
      this.spr_u201C_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
