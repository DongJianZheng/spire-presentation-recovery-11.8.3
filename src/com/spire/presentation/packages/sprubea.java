package com.spire.presentation.packages;

public class sprubea implements sprtca {
   private sprtca spr_u2031_;

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public spraxda spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (spraxda)this.spr_u2031_.next();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   public sprubea(sprpyda sprpyda) {
      this.spr_u2031_ = sprpyda.iterator();
   }

   @Override
   public spraxda next() {
      return this.spr_u253A__u2536_();
   }
}
