package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.MotionCommandPathType;
import com.spire.presentation.drawing.animation.MotionPathPointsType;

// $VF: synthetic class
public class sprjcr {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[MotionPathPointsType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[MotionPathPointsType.AUTO.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror13) {
      }

      try {
         spr_u2031_[MotionPathPointsType.CORNER.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror12) {
      }

      try {
         spr_u2031_[MotionPathPointsType.STRAIGHT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror11) {
      }

      try {
         spr_u2031_[MotionPathPointsType.SMOOTH.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror10) {
      }

      try {
         spr_u2031_[MotionPathPointsType.CURVE_AUTO.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u2031_[MotionPathPointsType.CURVE_CORNER.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u2031_[MotionPathPointsType.CURVE_STRAIGHT.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u2031_[MotionPathPointsType.CURVE_SMOOTH.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u2031_[MotionPathPointsType.NONE.ordinal()] = 9;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      aint = new int[MotionCommandPathType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[MotionCommandPathType.MOVE_TO.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u201D_[MotionCommandPathType.LINE_TO.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[MotionCommandPathType.CURVE_TO.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[MotionCommandPathType.CLOSE_LOOP.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u201D_[MotionCommandPathType.END.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
