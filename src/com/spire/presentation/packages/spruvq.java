package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionInOutDirection;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class spruvq {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionInOutDirection.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionInOutDirection.IN.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[TransitionInOutDirection.OUT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TransitionType.WARP.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
