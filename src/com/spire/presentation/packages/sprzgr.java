package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationEffectSubtype;

// $VF: synthetic class
public class sprzgr {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[AnimationEffectSubtype.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[AnimationEffectSubtype.HORIZONTAL_IN.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[AnimationEffectSubtype.HORIZONTAL_OUT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[AnimationEffectSubtype.VERTICAL_IN.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[AnimationEffectSubtype.VERTICAL_OUT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
