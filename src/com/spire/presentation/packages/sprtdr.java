package com.spire.presentation.packages;

public enum sprtdr {
   spr_u2018_(sprrpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a_\u0010u*W&_*U"), (byte)-1),
   spr_u2026_(sprrpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001^!T"), (byte)0),
   spr_u2031_(sprrpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006_"), (byte)1),
   spr_u2020_(sprrpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("~:E"), (byte)2);

   private byte spr_u201C_;
   private String spr_u203C_;

   public static sprtdr spr_u2247__u253A_/* $VF was: spr≇┺ */(int i) {
      sprtdr[] asprtdr = values();

      int a;
      for (int k = a = 0; k < asprtdr.length; k = ++a) {
         if (i == asprtdr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprtdr[a];
         }
      }

      throw new sprdmia(sprrpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001^oY.G*\u0011;Y&BoB6\\-^#^(H\u001bH?T"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   static {
      sprtdr[] asprtdr = new sprtdr[4];
      boolean flag = true;
      asprtdr[0] = spr_u2018_;
      asprtdr[1] = spr_u2026_;
      asprtdr[2] = spr_u2031_;
      asprtdr[3] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   private sprtdr(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
