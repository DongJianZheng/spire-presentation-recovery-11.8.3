package com.spire.presentation.packages;

@sprrsa
public class sprdbka implements sprtca {
   private sprglia spr_u201D_;
   private int spr_u2031_;

   @Override
   public boolean hasNext() {
      return ++this.spr_u2031_ < this.spr_u201D_.size();
   }

   public sprdbka(sprglia sprglia) {
      this.spr_u201D_ = sprglia;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public Object next() {
      if (this.spr_u2031_ >= this.spr_u201D_.size() && this.spr_u2031_ >= 0) {
         throw new spreica();
      } else {
         return this.spr_u201D_.spr_u2527__u2242__uFEFF__u2014_/* $VF was: spr┧≂﻿— */(this.spr_u2031_);
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = -1;
   }
}
