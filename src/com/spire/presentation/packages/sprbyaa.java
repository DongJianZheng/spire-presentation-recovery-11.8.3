package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprbyaa extends ImageTransformOperationEx implements sprica {
   private float spr_u201D_;
   private float spr_u2031_;

   public sprbyaa(float f, float f1) {
      this.spr_u2031_ = f;
      this.spr_u201D_ = f1;
   }

   public void spr_u2583__u25A4_/* $VF was: spr▃▤ */(float f) {
      this.spr_u2031_ = f;
   }

   public void spr_u2155__u257F_/* $VF was: spr⅕╿ */(float f) {
      this.spr_u201D_ = f;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("bright", "", this.spr_u2031_, 0.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("contrast", "", this.spr_u201D_, 0.0F);
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprsxaa(this.spr_u2031_, this.spr_u201D_);
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      float a;
      float ax = (a = (this.spr_u2031_ / 100.0F / 2.0F - 0.5F) * 255.0F) + 255.0F;
      float f2 = (float)Math.tan((this.spr_u201D_ / 100.0F + 1.0F) * Math.PI / 4.0);

      int axx;
      for (int k1 = axx = 0; k1 < sprzsaa.spr_u201D_.length; k1 = axx) {
         int axxx;
         int k = (axxx = sprzsaa.spr_u201D_[axx]) >> 24 & 0xFF;
         int l = axxx >> 16 & 0xFF;
         int i1 = axxx >> 8 & 0xFF;
         int j1 = axxx & 0xFF;
         l = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((l + a) * f2 + ax);
         i1 = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((i1 + a) * f2 + ax);
         j1 = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((j1 + a) * f2 + ax);
         int[] aint = sprzsaa.spr_u201D_;
         int l1 = axx;
         int i2 = (k << 24)
            + (spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */(l, 0, 255) << 16)
            + (spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */(i1, 0, 255) << 8)
            + spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */(j1, 0, 255);
         axx++;
         aint[l1] = i2;
      }

      return sprzsaa;
   }

   public float spr_u322D__u20DF__u2508_/* $VF was: spr㈭⃟┈ */() {
      return this.spr_u201D_;
   }

   public float spr_u25D1__u2508_/* $VF was: spr◑┈ */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder().insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr)).append(this.spr_u2031_).append(' ').append(this.spr_u201D_).toString();
   }

   public sprbyaa(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("bright", "", 0.0F);
      this.spr_u201D_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("contrast", "", 0.0F);
   }
}
