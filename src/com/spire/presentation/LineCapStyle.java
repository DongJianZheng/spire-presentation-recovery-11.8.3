package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprfwe;

public enum LineCapStyle {
   NONE(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("eaEk"), (byte)-1),
   ROUND(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\D{Ej"), (byte)0),
   SQUARE(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u007f^oYk"), (byte)1),
   FLAT(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("mbJz"), (byte)2);

   private String spr_u203C_;
   private byte spr_u2031_;

   private LineCapStyle(String displayName, byte value) {
      this.spr_u203C_ = displayName;
      this.spr_u2031_ = value;
   }

   public byte getValue() {
      return this.spr_u2031_;
   }

   public static LineCapStyle getLineCapStyleFromValue(long i) {
      LineCapStyle[] alinecapstyle = values();

      int a;
      for (int k = a = 0; k < alinecapstyle.length; k = ++a) {
         if (i == alinecapstyle[a].getValue()) {
            return alinecapstyle[a];
         }
      }

      throw new sprdmia(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("ea\u000bfJxN._fB}\u000b}_|B`LOGgL`FkEz"));
   }

   public String getName() {
      return this.spr_u203C_;
   }

   static {
      LineCapStyle[] alinecapstyle = new LineCapStyle[4];
      boolean flag = true;
      alinecapstyle[0] = NONE;
      alinecapstyle[1] = ROUND;
      alinecapstyle[2] = SQUARE;
      alinecapstyle[3] = FLAT;
   }
}
