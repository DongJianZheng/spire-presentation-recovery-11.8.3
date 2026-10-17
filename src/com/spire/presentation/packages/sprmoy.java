package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorType;

// $VF: synthetic class
public class sprmoy {
   // $VF: synthetic field
   public static final int[] spr_u201D_;
   // $VF: synthetic field
   public static final int[] spr_u2031_;

   static {
      int[] var10000 = new int[ColorType.values().length];
      boolean var10002 = true;
      spr_u201D_ = var10000;

      try {
         spr_u201D_[ColorType.RGB.ordinal()] = 1;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[ColorType.KNOWN_COLOR.ordinal()] = 2;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[ColorType.HSL.ordinal()] = 3;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[ColorType.SCHEME.ordinal()] = 4;
      } catch (NoSuchFieldError a) {
      }

      var10000 = new int[sprydr.values().length];
      var10002 = true;
      spr_u2031_ = var10000;

      try {
         spr_u2031_[sprydr.spr_u2022_.ordinal()] = 1;
      } catch (NoSuchFieldError a) {
      }
   }
}
