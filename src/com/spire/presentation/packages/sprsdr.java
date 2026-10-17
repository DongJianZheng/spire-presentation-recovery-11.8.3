package com.spire.presentation.packages;

import com.spire.presentation.TileFlipMode;
import com.spire.presentation.drawing.PictureFillType;

// $VF: synthetic class
public class sprsdr {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[PictureFillType.values().length];
      boolean flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[PictureFillType.STRETCH.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u201D_[PictureFillType.TILE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      aint = new int[TileFlipMode.values().length];
      flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TileFlipMode.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[TileFlipMode.HORIZONTAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[TileFlipMode.VERTICAL.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[TileFlipMode.HORIZONTAL_AND_VERTICAL.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
