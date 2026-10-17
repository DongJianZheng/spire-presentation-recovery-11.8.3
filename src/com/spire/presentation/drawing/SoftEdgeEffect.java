package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprodr;

public class SoftEdgeEffect implements sprica {
   public double spr_u2031_ = 1.0;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("rad", "", this.spr_u2031_);
   }

   public void setRadius(double d0) {
      this.spr_u2031_ = d0;
   }

   public double getRadius() {
      return this.spr_u2031_;
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new SoftEdgeNode(this.spr_u2031_);
   }

   public SoftEdgeEffect(sprhfr sprhfr) {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("rad", "", Double.NaN);
   }

   public SoftEdgeEffect() {
   }
}
