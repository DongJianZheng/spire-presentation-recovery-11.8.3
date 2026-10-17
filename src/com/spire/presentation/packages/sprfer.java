package com.spire.presentation.packages;

public enum sprfer {
   spr_u2031_(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<m\u001cg"), (byte)-1),
   spr_u2018_(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("!v\u0000k\u001ce"), (byte)0),
   spr_u2026_(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<w\u001f`\u0017p"), (byte)1),
   spr_u201D_("Color", (byte)2);

   private byte spr_u201C_;
   private String spr_u2020_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public static sprfer spr_u258E__u2539_/* $VF was: spr▎┹ */(int i) {
      sprfer[] asprfer = values();

      int a;
      for (int k = a = 0; k < asprfer.length; k = ++a) {
         if (i == asprfer[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprfer[a];
         }
      }

      throw new sprdmia(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<mRj\u0013t\u0017\"\u0006j\u001bqRq\u000bo\u0010m\u001em\u0015{&{\u0002g"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   static {
      sprfer[] asprfer = new sprfer[4];
      boolean flag = true;
      asprfer[0] = spr_u2031_;
      asprfer[1] = spr_u2018_;
      asprfer[2] = spr_u2026_;
      asprfer[3] = spr_u201D_;
   }

   private sprfer(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
