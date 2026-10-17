package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprfen implements Iterator {
   private sprhs spr_u203C_;
   private int spr_u201D_ = 0;
   private sprlp spr_u2031_;

   @Override
   public Object next() {
      return this.spr_u203C_;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u201D_ * this.spr_u2031_.spr_u2539__u2013_/* $VF was: spr┹– */() >= this.spr_u2031_.spr_u00A7__u00AC_/* $VF was: spr§¬ */().length) {
         return false;
      }

      this.spr_u201D_++;
      return true;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = 0;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public sprfen(sprlp sprlp) {
      this.spr_u2031_ = sprlp;
   }
}
