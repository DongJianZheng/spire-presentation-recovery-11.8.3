package com.spire.presentation.packages;

import com.spire.presentation.drawing.BackgroundType;
import com.spire.presentation.drawing.transition.TransitionType;

// $VF: synthetic class
public class sproaca {
   // $VF: synthetic field
   public static final int[] spr_u201D_;
   // $VF: synthetic field
   public static final int[] spr_u2031_;

   static {
      int[] var10000 = new int[TransitionType.values().length];
      boolean var10002 = true;
      spr_u201D_ = var10000;

      try {
         spr_u201D_[TransitionType.PUSH.ordinal()] = 1;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.PULL.ordinal()] = 2;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.COVER.ordinal()] = 3;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.FADE.ordinal()] = 4;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.WIPE.ordinal()] = 5;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.SPLIT.ordinal()] = 6;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.DISSOLVE.ordinal()] = 7;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.WHEEL.ordinal()] = 8;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u201D_[TransitionType.NONE.ordinal()] = 9;
      } catch (NoSuchFieldError a) {
      }

      var10000 = new int[BackgroundType.values().length];
      var10002 = true;
      spr_u2031_ = var10000;

      try {
         spr_u2031_[BackgroundType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u2031_[BackgroundType.CUSTOM.ordinal()] = 2;
      } catch (NoSuchFieldError a) {
      }

      try {
         spr_u2031_[BackgroundType.THEMED.ordinal()] = 3;
      } catch (NoSuchFieldError a) {
      }
   }
}
