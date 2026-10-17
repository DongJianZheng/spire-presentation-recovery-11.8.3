package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprauaa extends ImageTransformOperationEx implements sprica {
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
   }

   public sprauaa(sprhfr sprhfr) {
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return sprkwaa.spr_u2031_;
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      int a;
      for (int l1 = a = 0; l1 < sprzsaa.spr_u201D_.length; l1 = a) {
         int ax;
         int k = (ax = sprzsaa.spr_u201D_[a]) >> 24 & 0xFF;
         int l = ax >> 16 & 0xFF;
         int i1 = ax >> 8 & 0xFF;
         int j1 = ax & 0xFF;
         int axx = (int)(l * 0.2126 + i1 * 0.7151 + j1 * 0.0722);
         int i2 = a;
         int j2 = (k << 24) + (axx << 16) + (axx << 8) + axx;
         a++;
         sprzsaa.spr_u201D_[i2] = j2;
      }

      return sprzsaa;
   }

   public sprauaa() {
   }
}
