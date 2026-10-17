package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.KnownColors;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprodr;
import java.lang.reflect.InvocationTargetException;

public class InnerShadowEffect implements sprica {
   public double spr_u2026_;
   public float spr_u203C_;
   public double spr_u201D_;
   public ColorFormat spr_u2031_ = new ColorFormat(null, KnownColors.BLACK);

   public InnerShadowEffect(sprhfr sprhfr) throws Exception {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void setDistance(double d0) {
      this.spr_u201D_ = d0;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2026_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("blurRad", "", 0.0);
      this.spr_u203C_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("dir", "", 0.0F);
      this.spr_u201D_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("dist", "", 0.0);
      if (sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         this.spr_u2031_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, true);
      }
   }

   public void setBlurRadius(double d0) {
      this.spr_u2026_ = d0;
   }

   public float getDirection() {
      return this.spr_u203C_;
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new InnerShadowNode(this.spr_u2026_, this.spr_u203C_, this.spr_u201D_, this.spr_u2031_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
   }

   public InnerShadowEffect() throws Exception {
   }

   public double getBlurRadius() {
      return this.spr_u2026_;
   }

   public ColorFormat getColorFormat() {
      return this.spr_u2031_;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("blurRad", "", this.spr_u2026_, 0.0);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("dir", "", this.spr_u203C_, 0.0F);
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("dist", "", this.spr_u201D_, 0.0);
      this.spr_u2031_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, null, false);
   }

   public double getDistance() {
      return this.spr_u201D_;
   }

   public void setDirection(float f) {
      this.spr_u203C_ = f;
   }
}
