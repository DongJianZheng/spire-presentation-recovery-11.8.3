package com.spire.presentation.packages;

import com.spire.presentation.AudioPlayMode;

// $VF: synthetic class
public class sprxkca {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[AudioPlayMode.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[AudioPlayMode.MIXED.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u2031_[AudioPlayMode.AUTO.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u2031_[AudioPlayMode.ON_CLICK.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u2031_[AudioPlayMode.PRESENTATION.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      aint = new int[sprjsca.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[sprjsca.AUDIO_FILE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[sprjsca.WAV_AUDIO_FILE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u201D_[sprjsca.AUDIO_CD.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
