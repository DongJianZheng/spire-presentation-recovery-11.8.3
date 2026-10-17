package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionSideDirectionType;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprhzq {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionSideDirectionType.values().length];
      boolean flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TransitionSideDirectionType.LEFT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u201D_[TransitionSideDirectionType.RIGHT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u201D_[TransitionSideDirectionType.UP.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u201D_[TransitionSideDirectionType.DOWN.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionType.PAN.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u2031_[TransitionType.BOX.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u2031_[TransitionType.CUBE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[TransitionType.ORBIT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[TransitionType.ROTATE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[TransitionType.VORTEX.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
