package com.spire.presentation.packages;

public final class sprncia implements sprtca {
   private sprtca spr_u2031_;

   public sprncia(sproq sproq) {
      this.spr_u2031_ = sproq.iterator();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   public sprecia spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (sprecia)this.spr_u2031_.next();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public sprecia next() {
      return this.spr_u253A__u2536_();
   }
}
