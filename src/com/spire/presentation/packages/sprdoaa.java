package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprdoaa extends ImageTransformOperationEx implements sprica {
   private float spr_u2031_;

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprexaa(this.spr_u2031_);
   }

   public void spr_u252F__u25A2_/* $VF was: spr┯▢ */(float f) {
      this.spr_u2031_ = f;
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      float a = this.spr_u2031_ / 100.0F;
      sprzsaa.spr_u2540__u25A4_/* $VF was: spr╀▤ */();

      int ax;
      for (int k = ax = 0; k < sprzsaa.spr_u201D_.length; k = ax) {
         int axx = spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */((int)((sprzsaa.spr_u201D_[ax] >> 24 & 0xFF) * a), 0, 255);
         int i1 = axx << 24;
         int l = ax;
         i1 |= sprzsaa.spr_u201D_[ax] & 16777215;
         ax++;
         sprzsaa.spr_u201D_[l] = i1;
      }

      return sprzsaa;
   }

   public float spr_u2159__u00B6_/* $VF was: spr⅙¶ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("amt", "", this.spr_u2031_, 100.0F);
   }

   public sprdoaa(float f) {
      this.spr_u2031_ = spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(f, 0.0F, Float.POSITIVE_INFINITY);
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder().insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr)).append(this.spr_u2031_).toString();
   }

   public sprdoaa(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("amt", "", 100.0F);
   }
}
