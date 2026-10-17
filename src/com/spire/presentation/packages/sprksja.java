package com.spire.presentation.packages;

import java.awt.image.RGBImageFilter;

public class sprksja extends RGBImageFilter {
   public final sprvkja spr_u2031_;

   private boolean spr_u203C_;
   private sprmqja spr_u201D_;

   public sprksja(sprvkja sprvkja, sprmqja sprmqja, boolean i) {
      this.spr_u2031_ = sprvkja;
      this.spr_u201D_ = sprmqja.spr_u2556__u233A__uFEFF__u2014_/* $VF was: spr╖⌺﻿— */(27);
      this.spr_u203C_ = true;
      this.spr_u201D_ = sprmqja;
      this.spr_u203C_ = (boolean)i;
      this.canFilterIndexColorModel = true;
   }

   @Override
   public final int filterRGB(int i, int j, int k) {
      return k != this.spr_u201D_.spr_u2447__u2528_/* $VF was: spr⑇┨ */() || this.spr_u201D_.spr_u2026__u00A9_/* $VF was: spr…© */() == 0 && !this.spr_u203C_ ? k : 0;
   }
}
