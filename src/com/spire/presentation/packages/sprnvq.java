package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.TransitionRevealLRDirection;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sprnvq {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TransitionRevealLRDirection.values().length];
      boolean flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TransitionRevealLRDirection.TROUGH_BLACK_FROM_LEFT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u201D_[TransitionRevealLRDirection.TROUGH_BLACK_FROM_RIGHT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[TransitionRevealLRDirection.SMOOTHLY_FROM_LEFT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[TransitionRevealLRDirection.SMOOTHLY_FROM_RIGHT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      aint = new int[TransitionType.values().length];
      flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TransitionType.REVEAL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
