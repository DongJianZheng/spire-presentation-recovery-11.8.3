package com.spire.presentation.packages;

import com.spire.presentation.ShapeElementFillSource;
import com.spire.presentation.drawing.FillFormatType;

// $VF: synthetic class
public class sprmcaa {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[ShapeElementFillSource.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[ShapeElementFillSource.NO_FILL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror11) {
      }

      try {
         spr_u2031_[ShapeElementFillSource.LIGHTEN.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror10) {
      }

      try {
         spr_u2031_[ShapeElementFillSource.LIGHTEN_LESS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u2031_[ShapeElementFillSource.DARKEN.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u2031_[ShapeElementFillSource.DARKEN_LESS.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u2031_[ShapeElementFillSource.SHAPE.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      aint = new int[FillFormatType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[FillFormatType.UN_DEFINED.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u201D_[FillFormatType.NONE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u201D_[FillFormatType.SOLID.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[FillFormatType.GRADIENT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[FillFormatType.PATTERN.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u201D_[FillFormatType.PICTURE.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
