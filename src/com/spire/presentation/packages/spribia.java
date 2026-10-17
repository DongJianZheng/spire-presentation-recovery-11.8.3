package com.spire.presentation.packages;

public final class spribia implements sprtca {
   private sprtca spr_u2031_;

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public spribia(sprwvn sprwvn) {
      this.spr_u2031_ = sprwvn.iterator();
   }

   public sprcyha spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (sprcyha)this.spr_u2031_.next();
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
   public sprcyha next() {
      return this.spr_u253A__u2536_();
   }
}
