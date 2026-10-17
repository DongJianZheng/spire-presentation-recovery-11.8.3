package com.spire.presentation.packages;

public enum sprmbr {
   spr_u2018_(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k9K3"), (byte)-1),
   spr_u201D_(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006J?K\""), (byte)0),
   spr_u2026_(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fH7B3"), (byte)1);

   private byte spr_u2020_;
   private String spr_u2031_;

   static {
      sprmbr[] asprmbr = new sprmbr[3];
      boolean flag = true;
      asprmbr[0] = spr_u2018_;
      asprmbr[1] = spr_u201D_;
      asprmbr[2] = spr_u2026_;
   }

   public static sprmbr spr_u322F__u20E0__u2539_/* $VF was: spr㈯⃠┹ */(long i) {
      sprmbr[] asprmbr = values();

      int a;
      for (int k = a = 0; k < asprmbr.length; k = ++a) {
         if (i == asprmbr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprmbr[a];
         }
      }

      throw new sprdmia(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("w'\u0019 X>\\hM P;\u0019;@%['U'^1m1I-"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprmbr(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
