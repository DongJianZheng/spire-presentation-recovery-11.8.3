package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprzsaa;

public class BlendEffect extends ImageTransformOperationEx implements sprica {
   private double spr_u201D_;
   private boolean spr_u2031_;

   public void setRadius(double d0) {
      this.spr_u201D_ = d0;
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      return sprzsaa;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("rad", "", this.spr_u201D_);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("grow", "", this.spr_u2031_, true);
   }

   @Override
   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return new StringBuilder().insert(0, super.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr)).append(this.spr_u201D_).append(this.spr_u2031_).toString();
   }

   public void isGrow(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public BlendEffect(sprhfr sprhfr) {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public boolean isGrow() {
      return this.spr_u2031_;
   }

   public BlendEffect(double d0, boolean i) {
      this.spr_u201D_ = d0;
      this.spr_u2031_ = (boolean)i;
   }

   public double getRadius() {
      return this.spr_u201D_;
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new BlurNode(this.spr_u201D_, this.spr_u2031_);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u201D_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("rad", "", 0.0);
      this.spr_u2031_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("grow", "", true);
   }
}
