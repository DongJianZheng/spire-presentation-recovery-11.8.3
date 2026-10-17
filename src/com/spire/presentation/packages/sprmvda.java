package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprmvda implements Iterator<Integer> {
   public final int spr_u2019_;
   public final int spr_u00B6_;
   public final float[] spr_u201C_;
   public final float[] spr_u203C_;

   public int spr_u2018_;
   public final Integer spr_u2020_;
   public Integer spr_u2026_;
   public final Integer spr_u201D_;
   public float spr_u2031_;

   @Override
   public void remove() {
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2018_ < this.spr_u2019_ + 1;
   }

   public Integer spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      Integer integer;
      sprmvda sprmvda;
      if (this.spr_u2018_ < this.spr_u2019_) {
         sprmvda = this;
         float f;
         sprxqda.spr_u2158__u2121_/* $VF was: spr⅘℡ */(
            ((f = this.spr_u203C_[this.spr_u2018_]) - this.spr_u2031_) / (1.0F - this.spr_u2031_), this.spr_u201C_, this.spr_u2026_, this.spr_u201C_, 0, this.spr_u201C_, this.spr_u00B6_, this.spr_u00B6_
         );
         this.spr_u2031_ = f;
         integer = this.spr_u201D_;
         this.spr_u2026_ = this.spr_u2020_;
      } else {
         sprmvda = this;
         integer = this.spr_u2026_;
      }

      sprmvda.spr_u2018_++;
      return integer;
   }

   public sprmvda(int i, int j, float[] afloat, float[] afloat1) {
      this.spr_u00B6_ = i;
      this.spr_u2019_ = j;
      this.spr_u203C_ = afloat;
      this.spr_u201C_ = afloat1;
      this.spr_u201D_ = 0;
      this.spr_u2020_ = this.spr_u00B6_;
      this.spr_u2018_ = 0;
      this.spr_u2026_ = this.spr_u201D_;
      this.spr_u2031_ = 0.0F;
   }

   @Override
   public Integer next() {
      return this.spr_u253A__u2536_();
   }
}
