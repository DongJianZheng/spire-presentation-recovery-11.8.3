package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprzyfa;

public enum Direction {
   HORIZONTAL("Horizontal", (byte)0),
   VERTICAL("Vertical", (byte)1);

   private byte spr_u203C_;
   private String spr_u2031_;

   public byte getValue() {
      return this.spr_u203C_;
   }

   static {
      Direction[] adirection = new Direction[2];
      boolean flag = true;
      adirection[0] = HORIZONTAL;
      adirection[1] = VERTICAL;
   }

   public static Direction getDirectionFromValue(long i) {
      Direction[] adirection = values();

      int a;
      for (int k = a = 0; k < adirection.length; k = ++a) {
         if (i == adirection[a].getValue()) {
            return adirection[a];
         }
      }

      throw new sprdmia(sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%0K7\n)\u000e\u007f\u001f7\u0002,K,\u00122\t0\u00070\f&?&\u001b:"));
   }

   public String getName() {
      return this.spr_u2031_;
   }

   private Direction(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
