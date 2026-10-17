package com.spire.presentation.packages;

public enum sprzer {
   spr_u201D_(sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */("#!\u0003+"), (byte)-1),
   spr_u2018_(sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0014\u0011=/\u001f/\n<\f>\u0005="), (byte)0),
   spr_u2031_(sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0014\u0011.&\f<\f-\u0019+\u001f="), (byte)1);

   private byte spr_u2020_;
   private String spr_u2026_;

   static {
      sprzer[] asprzer = new sprzer[3];
      boolean flag = true;
      asprzer[0] = spr_u201D_;
      asprzer[1] = spr_u2018_;
      asprzer[2] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public static sprzer spr_u2509__u253A_/* $VF was: spr┉┺ */(long i) {
      sprzer[] asprzer = values();

      int a;
      for (int k = a = 0; k < asprzer.length; k = ++a) {
         if (i == asprzer[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprzer[a];
         }
      }

      throw new sprdmia(sprzoaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u007f\u007fx>f:0+x6c\u007fc&}=\u007f3\u007f8i\u000bi/u"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprzer(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
