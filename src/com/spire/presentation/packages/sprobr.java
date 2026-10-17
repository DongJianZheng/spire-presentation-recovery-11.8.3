package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.GraphicBuildType;
import com.spire.presentation.drawing.animation.ParagraphBuildType;

// $VF: synthetic class
public class sprobr {
   public static int[] spr_u2031_;
   public static int[] spr_u201D_;

   static {
      int[] aint = new int[GraphicBuildType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[GraphicBuildType.BUILD_AS_CATEGORY.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror10) {
      }

      try {
         spr_u2031_[GraphicBuildType.BUILD_AS_CATEGORY_ELEMENT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u2031_[GraphicBuildType.BUILD_AS_SERIES.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u2031_[GraphicBuildType.BUILD_AS_SERIES_ELEMENT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      aint = new int[ParagraphBuildType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[ParagraphBuildType.WHOLE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u201D_[ParagraphBuildType.ALL_AT_ONCE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u201D_[ParagraphBuildType.PARAGRAPHS_1.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u201D_[ParagraphBuildType.PARAGRAPHS_2.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[ParagraphBuildType.PARAGRAPHS_3.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[ParagraphBuildType.PARAGRAPHS_4.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u201D_[ParagraphBuildType.PARAGRAPHS_5.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
