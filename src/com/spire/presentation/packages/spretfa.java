package com.spire.presentation.packages;

import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;

public final class spretfa implements PathIterator {
   private AffineTransform spr_u2026_;
   private int spr_u203C_;
   private sprqlfa spr_u201D_;
   private PathIterator spr_u2031_;

   @Override
   public boolean isDone() {
      if (this.spr_u203C_ >= this.spr_u201D_.spr_u203C_.length) {
         return true;
      } else {
         return !this.spr_u2031_.isDone() ? false : this.spr_u203C_ + 1 >= this.spr_u201D_.spr_u203C_.length;
      }
   }

   @Override
   public int getWindingRule() {
      return 1;
   }

   @Override
   public int currentSegment(double[] adouble) {
      return this.spr_u2031_.currentSegment(adouble);
   }

   @Override
   public void next() {
      if (this.spr_u203C_ < this.spr_u201D_.spr_u203C_.length) {
         this.spr_u2031_.next();
         if (this.spr_u2031_.isDone()) {
            this.spr_u203C_++;
            if (this.spr_u203C_ < this.spr_u201D_.spr_u203C_.length) {
               this.spr_u2031_ = this.spr_u201D_.spr_u203C_[this.spr_u203C_].getPathIterator(this.spr_u2026_);
            }
         }
      }
   }

   @Override
   public int currentSegment(float[] afloat) {
      return this.spr_u2031_.currentSegment(afloat);
   }

   public spretfa(sprqlfa sprqlfa, AffineTransform affinetransform) {
      this.spr_u201D_ = sprqlfa;
      this.spr_u2026_ = affinetransform;
      if (this.spr_u203C_ < this.spr_u201D_.spr_u203C_.length) {
         this.spr_u2031_ = this.spr_u201D_.spr_u203C_[this.spr_u203C_].getPathIterator(this.spr_u2026_);
      }
   }
}
