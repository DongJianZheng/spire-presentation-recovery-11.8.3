package com.spire.presentation.packages;

public final class sprnsha implements sprtca {
   private sprtca spr_u2031_;

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   public sprnsha(sproq sproq) {
      this.spr_u2031_ = sproq.iterator();
   }

   public sprgxha spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (sprgxha)this.spr_u2031_.next();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public sprgxha next() {
      return this.spr_u253A__u2536_();
   }
}
