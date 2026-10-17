package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprgxaa extends ImageTransformOperationEx implements sprica {
   private float spr_u2031_;

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u258D__u253A_/* $VF was: spr▍┺ */("a", "", this.spr_u2031_);
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprdqaa(this.spr_u2031_);
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      sprgxaa sprgxaa;
      if (this.spr_u2031_ < 100.0F) {
         sprgxaa = this;
         sprzsaa.spr_uFE3B__u25A2_/* $VF was: spr︻▢ */();
      } else {
         sprzsaa.spr_u253C__u25A2_/* $VF was: spr┼▢ */();
         sprgxaa = this;
      }

      int i = spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprgxaa.spr_u2031_ * 255.0F / 100.0F), 0, 255) << 24;

      int a;
      for (int k = a = 0; k < sprzsaa.spr_u201D_.length; k = a) {
         int l = a;
         int i1 = i | sprzsaa.spr_u201D_[a] & 16777215;
         a++;
         sprzsaa.spr_u201D_[l] = i1;
      }

      return sprzsaa;
   }

   public sprgxaa(float f) {
      this.spr_u2031_ = f;
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder().insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr)).append(this.spr_u2031_).toString();
   }

   public sprgxaa(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("a", "", 0.0F);
   }
}
