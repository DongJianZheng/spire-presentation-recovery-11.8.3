package com.spire.presentation.packages;

import com.spire.presentation.VideoPlayMode;

// $VF: synthetic class
public class sprqgca {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[VideoPlayMode.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[VideoPlayMode.MIXED.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[VideoPlayMode.AUTO.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[VideoPlayMode.PRESENTATION.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[VideoPlayMode.ON_CLICK.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
