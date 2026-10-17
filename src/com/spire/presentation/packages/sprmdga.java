package com.spire.presentation.packages;

import java.awt.geom.Dimension2D;
import java.io.Serializable;

public class sprmdga extends Dimension2D implements Serializable {
   public float spr_u201D_;
   public float spr_u2031_;

   public sprmdga() {
      this(0.0F, 0.0F);
   }

   @Override
   public void setSize(double d0, double d1) {
      this.spr_u2031_ = (float)d0;
      this.spr_u201D_ = (float)d1;
   }

   @Override
   public double getWidth() {
      return this.spr_u2031_;
   }

   public sprmdga(float f, float f1) {
      this.spr_u2031_ = f;
      this.spr_u201D_ = f1;
   }

   @Override
   public double getHeight() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      long i;
      return (int)(i = Double.doubleToLongBits(this.getWidth()) ^ Double.doubleToLongBits(this.getHeight()) * 31L) ^ (int)(i >> 32);
   }

   public sprmdga(sprmdga sprmdga) {
      this(sprmdga.spr_u2031_, sprmdga.spr_u201D_);
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, this.getClass().getName())
         .append(sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0004y\u0017d\u001b-"))
         .append(this.spr_u2031_)
         .append(sprmuda.spr_u2156__u201C_/* $VF was: spr⅖“ */("]O\u0014N\u0016O\u0005\u001a"))
         .append(this.spr_u201D_)
         .append("]")
         .toString();
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprmdga) {
         sprmdga sprmdga = (sprmdga)object;
         return this.spr_u2031_ == sprmdga.spr_u2031_ && this.spr_u201D_ == sprmdga.spr_u201D_;
      } else {
         return false;
      }
   }
}
