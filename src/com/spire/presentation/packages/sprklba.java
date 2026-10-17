package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartType;

// $VF: synthetic class
public class sprklba {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[ChartType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[ChartType.BAR_CLUSTERED.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u2031_[ChartType.BAR_STACKED.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u2031_[ChartType.BAR_100_PERCENT_STACKED.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[ChartType.COLUMN_CLUSTERED.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[ChartType.COLUMN_STACKED.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[ChartType.COLUMN_100_PERCENT_STACKED.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
