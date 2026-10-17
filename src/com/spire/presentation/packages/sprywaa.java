package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprywaa extends ImageTransformOperationEx implements sprica {
   private float spr_u2031_;

   public sprywaa(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("thresh", "", 100.0F);
   }

   public sprywaa(float f) {
      this.spr_u2031_ = f;
   }

   public float spr_u25A6__u2527_/* $VF was: spr▦┧ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u258D__u253A_/* $VF was: spr▍┺ */("thresh", "", this.spr_u2031_);
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder().insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr)).append(this.spr_u2031_).toString();
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprkxaa(this.spr_u2031_);
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      int i = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(2.55 * this.spr_u2031_);

      int a;
      for (int l = a = 0; l < sprzsaa.spr_u201D_.length; l = a) {
         int ax = (sprzsaa.spr_u201D_[a] >> 24 & 0xFF) < i ? 0 : 255;
         int j1 = ax << 24;
         int i1 = a;
         j1 |= sprzsaa.spr_u201D_[a] & 16777215;
         a++;
         sprzsaa.spr_u201D_[i1] = j1;
      }

      return sprzsaa;
   }
}
