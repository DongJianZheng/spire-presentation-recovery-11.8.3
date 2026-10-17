package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationEffectType;
import com.spire.presentation.drawing.animation.TimeNodePresetClassType;

// $VF: synthetic class
public class sprgxr {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[AnimationEffectType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[AnimationEffectType.MEDIA_PLAY.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u2031_[AnimationEffectType.MEDIA_PAUSE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u2031_[AnimationEffectType.MEDIA_STOP.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      aint = new int[TimeNodePresetClassType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TimeNodePresetClassType.EXIT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u201D_[TimeNodePresetClassType.ENTRANCE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u201D_[TimeNodePresetClassType.EMPHASIS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[TimeNodePresetClassType.PATH.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[TimeNodePresetClassType.MEDIA_CALL.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u201D_[TimeNodePresetClassType.VERB.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
