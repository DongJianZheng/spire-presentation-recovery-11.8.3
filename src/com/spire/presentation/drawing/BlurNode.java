package com.spire.presentation.drawing;

public class BlurNode extends EffectNode {
   private double spr_u201D_;
   private boolean spr_u2031_;

   public double getRadius() {
      return this.spr_u201D_;
   }

   public boolean getGrow() {
      return this.spr_u2031_;
   }

   public BlurNode(double d0, boolean i) {
      this.spr_u201D_ = d0;
      this.spr_u2031_ = (boolean)i;
   }
}
