package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprfbr {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionType.DOORS.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[TransitionType.WINDOW.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
