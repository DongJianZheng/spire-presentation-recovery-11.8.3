package com.spire.presentation.drawing;

import com.spire.presentation.RectangleAlignment;

public class ReflectionNode extends EffectNode {
   private double spr_u2122_;
   private float spr_u2021_;
   private float spr_u2022_;
   private float spr_u00AE_;
   private float spr_u00A9_;
   private float spr_u2019_;
   private float spr_u00B6_;
   private double spr_u201C_;
   private float spr_u2018_;
   private float spr_u2020_;
   private RectangleAlignment spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private boolean spr_u2031_;

   public float getEndPosAlpha() {
      return this.spr_u00A9_;
   }

   public float getStartPosAlpha() {
      return this.spr_u2022_;
   }

   public float getStartReflectionOpacity() {
      return this.spr_u2021_;
   }

   public boolean getRotateShadowWithShape() {
      return this.spr_u2031_;
   }

   public float getScaleH() {
      return this.spr_u00B6_;
   }

   public float getScaleV() {
      return this.spr_u00AE_;
   }

   public float getFadeDirection() {
      return this.spr_u2020_;
   }

   public double getBlurRadius() {
      return this.spr_u201C_;
   }

   public float getDirection() {
      return this.spr_u203C_;
   }

   public double getDistance() {
      return this.spr_u2122_;
   }

   public RectangleAlignment getRectangleAlign() {
      return this.spr_u2026_;
   }

   public float getSkewH() {
      return this.spr_u2019_;
   }

   public float getEndReflectionOpacity() {
      return this.spr_u2018_;
   }

   public float getSkewV() {
      return this.spr_u201D_;
   }

   public ReflectionNode(
      RectangleAlignment rectanglealignment,
      double d0,
      float f,
      double d1,
      float f1,
      float f2,
      float f3,
      float f4,
      float f5,
      float f6,
      float f7,
      boolean i,
      float f8,
      float f9
   ) {
      this.spr_u2026_ = rectanglealignment;
      this.spr_u201C_ = d0;
      this.spr_u203C_ = f;
      this.spr_u2122_ = d1;
      this.spr_u2022_ = f1;
      this.spr_u00A9_ = f2;
      this.spr_u2020_ = f3;
      this.spr_u2021_ = f4;
      this.spr_u2018_ = f5;
      this.spr_u2019_ = f6;
      this.spr_u201D_ = f7;
      this.spr_u2031_ = (boolean)i;
      this.spr_u00B6_ = f8;
      this.spr_u00AE_ = f9;
   }
}
