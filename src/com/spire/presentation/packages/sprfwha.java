package com.spire.presentation.packages;

public final class sprfwha implements sprtca {
   private int spr_u201D_;
   private sprgbia spr_u2031_;

   @Override
   public boolean hasNext() {
      if (++this.spr_u201D_ < this.spr_u2031_.size()) {
         return true;
      }

      this.spr_u201D_ = this.spr_u2031_.size() - 1;
      return false;
   }

   public spravha spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      if (this.spr_u201D_ < 0) {
         throw new sprawja();
      } else {
         return this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u201D_);
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = -1;
   }

   public sprfwha(sprgbia sprgbia) {
      this.spr_u2031_ = sprgbia;
      this.spr_u201D_ = -1;
   }

   @Override
   public spravha next() {
      return this.spr_u253A__u2536_();
   }
}
