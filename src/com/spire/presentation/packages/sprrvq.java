package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionSplitDirection;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprrvq {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionSplitDirection.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionSplitDirection.HORIZONTAL_IN.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[TransitionSplitDirection.HORIZONTAL_OUT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[TransitionSplitDirection.VERTICAL_IN.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[TransitionSplitDirection.VERTICAL_OUT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u201D_ = aint;
   }
}
