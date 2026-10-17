package com.spire.presentation.packages;

import com.spire.presentation.LineEndWidth;
import com.spire.presentation.ShapeAlignmentEnum.ShapeAlignment;
import com.spire.presentation.ShapeAlignmentEnum.ShapeArrange;
import com.spire.presentation.drawing.BackgroundType;
import com.spire.presentation.drawing.animation.AnimationEffectType;

// $VF: synthetic class
public class spradca {
   public static int[] spr_u2018_;
   public static int[] spr_u2020_;
   public static int[] spr_u2026_;
   public static int[] spr_u203C_;
   public static int[] spr_u2031_;
   public static int[] spr_u201D_;

   static {
      int[] aint = new int[BackgroundType.values().length];
      boolean flag = true;
      spr_u2018_ = aint;

      try {
         spr_u2018_[BackgroundType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror30) {
      }

      try {
         spr_u2018_[BackgroundType.CUSTOM.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror29) {
      }

      try {
         spr_u2018_[BackgroundType.THEMED.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror28) {
      }

      aint = new int[LineEndWidth.values().length];
      flag = true;
      spr_u2020_ = aint;

      try {
         spr_u2020_[LineEndWidth.NARROW.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror27) {
      }

      try {
         spr_u2020_[LineEndWidth.NONE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror26) {
      }

      try {
         spr_u2020_[LineEndWidth.MEDIUM.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror25) {
      }

      try {
         spr_u2020_[LineEndWidth.WIDE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror24) {
      }

      aint = new int[sprnjba.values().length];
      flag = true;
      spr_u2026_ = aint;

      try {
         spr_u2026_[sprnjba.spr_u2026_.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror23) {
      }

      try {
         spr_u2026_[sprnjba.spr_u2031_.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror22) {
      }

      try {
         spr_u2026_[sprnjba.spr_u2020_.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror21) {
      }

      try {
         spr_u2026_[sprnjba.spr_u201D_.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror20) {
      }

      aint = new int[ShapeArrange.values().length];
      flag = true;
      spr_u203C_ = aint;

      try {
         spr_u203C_[ShapeArrange.SendBackward.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror19) {
      }

      try {
         spr_u203C_[ShapeArrange.BringForward.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror18) {
      }

      try {
         spr_u203C_[ShapeArrange.BringToFront.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror17) {
      }

      try {
         spr_u203C_[ShapeArrange.SendToBack.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror16) {
      }

      aint = new int[ShapeAlignment.values().length];
      flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[ShapeAlignment.AlignLeft.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror15) {
      }

      try {
         spr_u2031_[ShapeAlignment.AlignCenter.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror14) {
      }

      try {
         spr_u2031_[ShapeAlignment.AlignRight.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror13) {
      }

      try {
         spr_u2031_[ShapeAlignment.AlignTop.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror12) {
      }

      try {
         spr_u2031_[ShapeAlignment.AlignMiddle.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror11) {
      }

      try {
         spr_u2031_[ShapeAlignment.AlignBottom.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror10) {
      }

      try {
         spr_u2031_[ShapeAlignment.DistributeHorizontally.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u2031_[ShapeAlignment.DistributeVertically.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      aint = new int[AnimationEffectType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[AnimationEffectType.FLY.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u201D_[AnimationEffectType.ASCEND.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u201D_[AnimationEffectType.DESCEND.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u201D_[AnimationEffectType.APPEAR.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u201D_[AnimationEffectType.FADE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[AnimationEffectType.SPLIT.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[AnimationEffectType.WIPE.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u201D_[AnimationEffectType.MEDIA_PLAY.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
