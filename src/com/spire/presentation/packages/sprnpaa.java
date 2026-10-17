package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;

public class sprnpaa extends ImageTransformOperationEx implements sprica {
   private float spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_;

   public sprnpaa(float f, float f1, float f2) {
      this.spr_u2031_ = f;
      this.spr_u203C_ = f1;
      this.spr_u201D_ = f2;
   }

   public sprnpaa(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("hue", "", 0.0F);
      this.spr_u203C_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("sat", "", 0.0F);
      this.spr_u201D_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("lum", "", 0.0F);
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder()
         .insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr))
         .append(this.spr_u2031_)
         .append(' ')
         .append(this.spr_u203C_)
         .append(' ')
         .append(this.spr_u201D_)
         .toString();
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      float a = this.spr_u203C_ / 100.0F;
      float f1 = this.spr_u201D_ / 100.0F;

      int ax;
      for (int k1 = ax = 0; k1 < sprzsaa.spr_u201D_.length; k1 = ax) {
         int axx;
         int k = (axx = sprzsaa.spr_u201D_[ax]) >> 24 & 0xFF;
         int l = axx >> 16 & 0xFF;
         int i1 = axx >> 8 & 0xFF;
         int j1 = axx & 0xFF;
         float f2 = 0.0F;
         float f3 = 0.0F;
         float f4 = 0.0F;
         float[] afloat3 = new float[1];
         afloat3[0] = f2;
         float[] afloat = afloat3;
         float[] afloat4 = new float[1];
         afloat4[0] = f3;
         float[] afloat1 = afloat4;
         float[] afloat5 = new float[1];
         afloat5[0] = f4;
         float[] afloat2 = afloat5;
         ColorFormat.spr_u252E__u2547_/* $VF was: spr┮╇ */(l / 255.0F, i1 / 255.0F, j1 / 255.0F, afloat, afloat1, afloat2);
         f2 = afloat[0];
         f3 = afloat1[0];
         f4 = afloat2[0];
         if ((f2 = f2 + this.spr_u2031_ % 360.0F) < 0.0F) {
            f2 += 360.0F;
         }

         sprodr sprodrx = ColorFormat.spr_u258F__u2547_/* $VF was: spr▏╇ */(
            f2, spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(f3 * a, 0.0F, 1.0F), spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(f4 * f1, 0.0F, 1.0F)
         );
         int l1 = ax;
         int i2 = (k << 24) + ((int)(sprodrx.spr_u203C_ * 255.0F) << 16) + ((int)(sprodrx.spr_u2026_ * 255.0F) << 8) + (int)(sprodrx.spr_u2031_ * 255.0F);
         ax++;
         sprzsaa.spr_u201D_[l1] = i2;
      }

      return sprzsaa;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("hue", "", this.spr_u2031_, 0.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("sat", "", this.spr_u203C_, 0.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("lum", "", this.spr_u201D_, 0.0F);
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprzvaa(this.spr_u2031_, this.spr_u203C_, this.spr_u201D_);
   }
}
