package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionCornerDirection;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprnar {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionCornerDirection.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionCornerDirection.LEFT_UP.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u2031_[TransitionCornerDirection.LEFT_DOWN.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[TransitionCornerDirection.RIGHT_UP.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[TransitionCornerDirection.RIGHT_DOWN.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TransitionType.RIPPLE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
