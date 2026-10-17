package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionTwoDirection;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprmar {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionTwoDirection.values().length];
      boolean flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TransitionTwoDirection.LEFT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u201D_[TransitionTwoDirection.RIGHT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionType.CONVEYOR.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u2031_[TransitionType.FLIP.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[TransitionType.SWITCH.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[TransitionType.GALLERY.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[TransitionType.FERRIS.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
