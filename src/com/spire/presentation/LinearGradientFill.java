package com.spire.presentation;

public final class LinearGradientFill {
   public TriState spr_u201D_;
   public float spr_u2031_;

   public TriState isScaled() {
      return this.spr_u201D_;
   }

   public float getAngle() {
      return this.spr_u2031_;
   }

   public void setAngle(float f) {
      if ((f = f % 360.0F) < 0.0F) {
         f += 360.0F;
      }

      this.spr_u2031_ = f;
   }

   public void isScaled(TriState tristate) {
      this.spr_u201D_ = tristate;
   }
}
