package com.spire.presentation.packages;

public class sprtdha implements sprtca {
   private sprtca spr_u2031_;

   public sprtdha(sprvz sprvz) {
      this.spr_u2031_ = sprvz.iterator();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   public sprwkga spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (sprwkga)this.spr_u2031_.next();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   public sprtdha(sprtca sprtca) {
      this.spr_u2031_ = sprtca;
   }

   @Override
   public sprwkga next() {
      return this.spr_u253A__u2536_();
   }
}
