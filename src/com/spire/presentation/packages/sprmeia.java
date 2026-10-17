package com.spire.presentation.packages;

public final class sprmeia implements sprtca {
   private int spr_u201D_;
   private sprfhia spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = -1;
   }

   @Override
   public boolean hasNext() {
      if (++this.spr_u201D_ < this.spr_u2031_.size()) {
         return true;
      }

      this.spr_u201D_ = this.spr_u2031_.size() - 1;
      return false;
   }

   public sprxaia spr_u253A__u2536_/* $VF was: spr┺┶ */() {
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

   public sprmeia(sprfhia sprfhia) {
      this.spr_u2031_ = sprfhia;
      this.spr_u201D_ = -1;
   }

   @Override
   public sprxaia next() {
      return this.spr_u253A__u2536_();
   }
}
