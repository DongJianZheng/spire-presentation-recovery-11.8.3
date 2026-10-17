package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprmqja;
import java.awt.Color;

public class InnerShadowNode extends EffectNode {
   public double spr_u2026_;
   public sprmqja spr_u203C_;
   public double spr_u201D_;
   public float spr_u2031_;

   public double getDistance() {
      return this.spr_u201D_;
   }

   public sprmqja spr_u2545__u2539_/* $VF was: spr╅┹ */() {
      return this.spr_u203C_;
   }

   public float getDirection() {
      return this.spr_u2031_;
   }

   public double getBlurRadius() {
      return this.spr_u2026_;
   }

   public InnerShadowNode(double d0, float f, double d1, sprmqja sprmqja) {
      this.spr_u2026_ = d0;
      this.spr_u2031_ = f;
      this.spr_u201D_ = d1;
      this.spr_u203C_ = sprmqja;
   }

   public Color getShadowColor() {
      return sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(this.spr_u203C_);
   }
}
