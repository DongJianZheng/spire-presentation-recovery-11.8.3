package com.spire.presentation.packages;

import com.spire.presentation.ShapeAlignmentEnum;

public final class sprxxr extends spretr {
   private double spr_u2031_;

   public double spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public sprxxr(double d0) {
      this.spr_u258E__u250F_/* $VF was: spr▎┏ */(d0);
   }

   public void spr_u258E__u250F_/* $VF was: spr▎┏ */(double d0) {
      if (d0 <= 0.0) {
         throw new IllegalArgumentException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("[WyWfS\u007fSy\u0016eWfS1\u0016}WgCn"));
      }

      this.spr_u2031_ = d0;
   }

   @Override
   public spretr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprxxr(this.spr_u2031_);
   }
}
