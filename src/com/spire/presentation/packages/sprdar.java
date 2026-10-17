package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionFlythroughInOutDirection;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprdar {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionFlythroughInOutDirection.values().length];
      boolean flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TransitionFlythroughInOutDirection.BOUNCE_IN.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u201D_[TransitionFlythroughInOutDirection.BOUNCE_OUT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[TransitionFlythroughInOutDirection.IN.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[TransitionFlythroughInOutDirection.OUT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionType.FLYTHROUGH.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
