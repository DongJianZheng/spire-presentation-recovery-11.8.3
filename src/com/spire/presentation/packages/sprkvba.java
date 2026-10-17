package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.CellRange;

public class sprkvba implements sprtca {
   private sprwvn spr_u201D_;
   private int spr_u2031_ = -1;

   public CellRange spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      try {
         return new CellRange((sprolba)this.spr_u201D_.get(this.spr_u2031_));
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new IllegalStateException(indexoutofboundsexception.getMessage(), indexoutofboundsexception);
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = -1;
   }

   public sprkvba(sprwvn sprwvn) {
      this.spr_u201D_ = sprwvn;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean hasNext() {
      this.spr_u2031_++;
      return this.spr_u2031_ < this.spr_u201D_.size();
   }

   @Override
   public CellRange next() {
      return this.spr_u253A__u2536_();
   }
}
