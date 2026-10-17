package com.spire.presentation.drawing;

import com.spire.presentation.PresetShadowValue;
import com.spire.presentation.packages.sprmqja;
import java.awt.Color;

public class PresetShadowNode extends EffectNode {
   public float spr_u2026_;
   public PresetShadowValue spr_u203C_;
   public double spr_u201D_;
   public sprmqja spr_u2031_;

   public float getDirection() {
      return this.spr_u2026_;
   }

   public Color getShadowColor() {
      return sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(this.spr_u2031_);
   }

   public PresetShadowNode(float f, double d0, PresetShadowValue presetshadowvalue, sprmqja sprmqja) {
      this.spr_u2026_ = f;
      this.spr_u201D_ = d0;
      this.spr_u203C_ = presetshadowvalue;
      this.spr_u2031_ = sprmqja;
   }

   public PresetShadowValue getPreset() {
      return this.spr_u203C_;
   }

   public double getDistance() {
      return this.spr_u201D_;
   }

   public sprmqja spr_u2545__u2539_/* $VF was: spr╅┹ */() {
      return this.spr_u2031_;
   }
}
