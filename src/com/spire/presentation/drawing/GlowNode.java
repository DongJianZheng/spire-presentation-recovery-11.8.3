package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprmqja;
import java.awt.Color;

public class GlowNode extends EffectNode {
   public sprmqja spr_u201D_;
   public double spr_u2031_;

   public sprmqja spr_u2121__u2539_/* $VF was: spr℡┹ */() {
      return this.spr_u201D_;
   }

   public GlowNode(double d0, sprmqja sprmqja) {
      this.spr_u2031_ = d0;
      this.spr_u201D_ = sprmqja;
   }

   public Color getColor() {
      return sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(this.spr_u201D_);
   }

   public double getRadius() {
      return this.spr_u2031_;
   }
}
