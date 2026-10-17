package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.GlitterTransitionDirection;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprwdr {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[GlitterTransitionDirection.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[GlitterTransitionDirection.HEXAGON_FROM_LEFT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u2031_[GlitterTransitionDirection.HEXAGON_FROM_UP.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u2031_[GlitterTransitionDirection.HEXAGON_FROM_RIGHT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u2031_[GlitterTransitionDirection.HEXAGON_FROM_DOWN.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u2031_[GlitterTransitionDirection.DIAMOND_FROM_LEFT.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u2031_[GlitterTransitionDirection.DIAMOND_FROM_UP.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[GlitterTransitionDirection.DIAMOND_FROM_RIGHT.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[GlitterTransitionDirection.DIAMOND_FROM_DOWN.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TransitionType.GLITTER.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
