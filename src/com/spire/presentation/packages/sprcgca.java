package com.spire.presentation.packages;

import com.spire.presentation.drawing.BackgroundType;

// $VF: synthetic class
public class sprcgca {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[BackgroundType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[BackgroundType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[BackgroundType.CUSTOM.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[BackgroundType.THEMED.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
