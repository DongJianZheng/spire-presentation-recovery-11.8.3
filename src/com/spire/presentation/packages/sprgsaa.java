package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprgsaa extends ImageTransformOperationEx implements sprica {
   public float spr_u2031_;

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      float f = 255.0F * this.spr_u2031_ / 100.0F;

      int a;
      for (int k1 = a = 0; k1 < sprzsaa.spr_u201D_.length; k1 = ++a) {
         int ax;
         if ((ax = sprzsaa.spr_u201D_[a]) != -1 && ax != 0) {
            int k = ax >> 24 & 0xFF;
            int l = ax >> 16 & 0xFF;
            int i1 = ax >> 8 & 0xFF;
            int j1 = ax & 0xFF;
            sprzsaa.spr_u201D_[a] = (k << 24) + (l * 0.2126 + i1 * 0.7151 + j1 * 0.0722 > f ? 16777215 : 0);
         }
      }

      return sprzsaa;
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder().insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr)).append(this.spr_u2031_).toString();
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprqraa(this.spr_u2031_);
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u258D__u253A_/* $VF was: spr▍┺ */("thresh", "", this.spr_u2031_);
   }

   public sprgsaa(float f) {
      this.spr_u2031_ = f;
   }

   public sprgsaa(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("thresh", "", 100.0F);
   }
}
