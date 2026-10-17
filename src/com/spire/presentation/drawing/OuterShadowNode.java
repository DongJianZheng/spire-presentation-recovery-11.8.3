package com.spire.presentation.drawing;

import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.packages.sprmqja;
import java.awt.Color;

public class OuterShadowNode extends EffectNode {
   public float spr_u00A9_;
   public RectangleAlignment spr_u2019_ = RectangleAlignment.BOTTOM;
   public float spr_u00B6_;
   public boolean spr_u201C_ = true;
   public double spr_u2018_;
   public sprmqja spr_u2020_;
   public double spr_u2026_;
   public float spr_u203C_;
   public float spr_u201D_ = 100.0F;
   public float spr_u2031_;

   public sprmqja spr_u2545__u2539_/* $VF was: spr╅┹ */() {
      return this.spr_u2020_;
   }

   public Color getShadowColor() {
      return sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(this.spr_u2020_);
   }

   public float getScaleHorizontal() {
      return this.spr_u201D_;
   }

   public double getDistance() {
      return this.spr_u2018_;
   }

   public double getBlurRadius() {
      return this.spr_u2026_;
   }

   public boolean getRotateShadowWithShape() {
      return this.spr_u201C_;
   }

   public OuterShadowNode(
      RectangleAlignment rectanglealignment, double d0, float f, double d1, float f1, float f2, boolean i, float f3, float f4, sprmqja sprmqja
   ) {
      this.spr_u00A9_ = 100.0F;
      this.spr_u2019_ = rectanglealignment;
      this.spr_u2026_ = d0;
      this.spr_u2031_ = f;
      this.spr_u2018_ = d1;
      this.spr_u00B6_ = f1;
      this.spr_u203C_ = f2;
      this.spr_u201C_ = (boolean)i;
      this.spr_u201D_ = f3;
      this.spr_u00A9_ = f4;
      this.spr_u2020_ = sprmqja;
   }

   public RectangleAlignment getRectangleAlign() {
      return this.spr_u2019_;
   }

   public float getScaleVertical() {
      return this.spr_u00A9_;
   }

   public float getSkewVertical() {
      return this.spr_u203C_;
   }

   public float getDirection() {
      return this.spr_u2031_;
   }

   public float getSkewHorizontal() {
      return this.spr_u00B6_;
   }
}
