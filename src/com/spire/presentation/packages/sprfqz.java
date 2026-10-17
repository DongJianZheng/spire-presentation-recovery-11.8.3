package com.spire.presentation.packages;

public enum sprfqz {
   spr_u2018_("Top", (byte)0),
   spr_u203C_(sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0011f\u001cn\u001d"), (byte)1),
   spr_u00B6_("Bottom", (byte)2),
   spr_u201C_(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("wgNfTtD"), (byte)3),
   spr_u2031_(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\R|X"), (byte)4);

   private String spr_u2020_;
   private byte spr_u201D_;

   static {
      sprfqz[] asprfqz = new sprfqz[5];
      boolean flag = true;
      asprfqz[0] = spr_u2018_;
      asprfqz[1] = spr_u203C_;
      asprfqz[2] = spr_u00B6_;
      asprfqz[3] = spr_u201C_;
      asprfqz[4] = spr_u2031_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public static sprfqz spr_u2158__u2591_/* $VF was: spr⅘░ */(int i) {
      sprfqz[] asprfqz = values();

      int a;
      for (int k = a = 0; k < asprfqz.length; k = ++a) {
         if (i == asprfqz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprfqz[a];
         }
      }

      throw new sprdmia(sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0017\"\u0010c\u000egXv\u0010k\u000b\"\u000bv\nk\u0016e9n\u0011e\u0016o\u001dl\f"));
   }

   private sprfqz(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
