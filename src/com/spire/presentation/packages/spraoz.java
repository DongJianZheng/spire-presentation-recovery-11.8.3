package com.spire.presentation.packages;

public enum spraoz {
   spr_u203C_("Normal", (byte)0),
   spr_u2020_(sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\"\n#\u0007\u0010(.\u001b<"), (byte)1);

   private byte spr_u2026_;
   private String spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public static spraoz spr_u2326__u2594_/* $VF was: spr⌦▔ */(int i) {
      spraoz[] aspraoz = values();

      int a;
      for (int k = a = 0; k < aspraoz.length; k = ++a) {
         if (i == aspraoz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return aspraoz[a];
         }
      }

      throw new sprdmia(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013C}D<Z8\f)D4_}_)^4B:m1E:B0I3X"));
   }

   static {
      spraoz[] aspraoz = new spraoz[2];
      boolean flag = true;
      aspraoz[0] = spr_u203C_;
      aspraoz[1] = spr_u2020_;
   }

   private spraoz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
