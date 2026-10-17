package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprbraa extends ImageTransformOperationEx implements sprica {
   private float spr_u201D_;
   private float spr_u2031_;

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprcvaa(this.spr_u201D_, this.spr_u2031_);
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("hue", "", this.spr_u201D_, 0.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("hue", "", this.spr_u2031_, 0.0F);
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      float f = this.spr_u2031_ / 100.0F;

      int a;
      for (int k1 = a = 0; k1 < sprzsaa.spr_u201D_.length; k1 = a) {
         int ax;
         int k = (ax = sprzsaa.spr_u201D_[a]) >> 24 & 0xFF;
         int l = ax >> 16 & 0xFF;
         int i1 = ax >> 8 & 0xFF;
         int j1 = ax & 0xFF;
         float f1 = 0.0F;
         float f2 = 0.0F;
         float f3 = 0.0F;
         float[] afloat3 = new float[1];
         afloat3[0] = f1;
         float[] afloat = afloat3;
         float[] afloat4 = new float[1];
         afloat4[0] = f2;
         float[] afloat1 = afloat4;
         float[] afloat5 = new float[1];
         afloat5[0] = f3;
         float[] afloat2 = afloat5;
         ColorFormat.spr_u252E__u2547_/* $VF was: spr┮╇ */(l / 255.0F, i1 / 255.0F, j1 / 255.0F, afloat, afloat1, afloat2);
         f1 = afloat[0];
         f2 = afloat1[0];
         f3 = afloat2[0];
         float axx;
         float f5;
         if ((axx = (axx = this.spr_u201D_ - f1) % 360.0F) < -180.0F) {
            axx += 360.0F;
            f5 = f1;
         } else {
            if (axx > 180.0F) {
               axx -= 360.0F;
            }

            f5 = f1;
         }

         sprodr sprodrx = ColorFormat.spr_u258F__u2547_/* $VF was: spr▏╇ */((f5 + axx * f) % 360.0F, f2, f3);
         int l1 = a;
         int i2 = (k << 24) + ((int)(sprodrx.spr_u203C_ * 255.0F) << 16) + ((int)(sprodrx.spr_u2026_ * 255.0F) << 8) + (int)(sprodrx.spr_u2031_ * 255.0F);
         a++;
         sprzsaa.spr_u201D_[l1] = i2;
      }

      return sprzsaa;
   }

   public sprbraa(sprhfr sprhfr) {
      this.spr_u201D_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("hue", "", 0.0F);
      this.spr_u2031_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("hue", "", 0.0F);
   }

   public sprbraa(float f, float f1) {
      this.spr_u201D_ = f;
      this.spr_u2031_ = f1;
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder().insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr)).append(this.spr_u201D_).append(' ').append(this.spr_u2031_).toString();
   }
}
