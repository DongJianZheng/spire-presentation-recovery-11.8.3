package com.spire.presentation.packages;

import java.awt.image.ReplicateScaleFilter;

public class sprxgea extends ReplicateScaleFilter {
   private int spr_u201D_;
   private int spr_u2031_;

   public sprxgea(int i, int j) {
      super(1, 1);
      if (i >= 1 && j >= 1) {
         this.spr_u2031_ = i;
         this.spr_u201D_ = j;
      } else {
         throw new IllegalArgumentException(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000W1Q2O#N:L4\u00025C0V<P \u0002>W Vs@6\u0002#M K'K%G}"));
      }
   }

   @Override
   public void setDimensions(int i, int j) {
      this.destWidth = (i + this.spr_u2031_ - 1) / this.spr_u2031_;
      this.destHeight = (j + this.spr_u201D_ - 1) / this.spr_u201D_;
      super.setDimensions(i, j);
   }
}
