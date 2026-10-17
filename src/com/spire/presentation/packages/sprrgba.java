package com.spire.presentation.packages;

public enum sprrgba {
   spr_u201C_(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("ymL}GiY"), (byte)0),
   spr_u2018_("Symbol", (byte)1),
   spr_u203C_(sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5O\u001d]\u001ac;N+\u007f\u001bQ\u0004P\u0011D"), (byte)2),
   spr_u2020_(sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f>w"), (byte)18),
   spr_u2026_(sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001bQ\u0004P\u0011D+h\u0011D\u0000c8]\rS\u0001H"), (byte)34);

   private String spr_u00B6_;
   private byte spr_u2031_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public static sprrgba spr_u232E__u322C__u20DD_/* $VF was: spr⌮㈬⃝ */(long i) {
      sprrgba[] asprrgba = values();

      int a;
      for (int k = a = 0; k < asprrgba.length; k = ++a) {
         if (i == asprrgba[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprrgba[a];
         }
      }

      throw new sprdmia(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("FD(Ci]m\u000b|CaX(X|YaEojdBoEeNf_"));
   }

   static {
      sprrgba[] asprrgba = new sprrgba[5];
      boolean flag = true;
      asprrgba[0] = spr_u201C_;
      asprrgba[1] = spr_u2018_;
      asprrgba[2] = spr_u203C_;
      asprrgba[3] = spr_u2020_;
      asprrgba[4] = spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   private sprrgba(String name, byte value) {
      this.spr_u00B6_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
