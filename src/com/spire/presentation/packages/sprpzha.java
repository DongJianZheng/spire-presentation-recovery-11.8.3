package com.spire.presentation.packages;

public final class sprpzha implements sprtca {
   private sprtca spr_u2031_;

   public sprpzha(sproq sproq) {
      this.spr_u2031_ = sproq.iterator();
   }

   public sprkvha spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (sprkvha)this.spr_u2031_.next();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public sprkvha next() {
      return this.spr_u253A__u2536_();
   }
}
