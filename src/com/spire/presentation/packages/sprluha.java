package com.spire.presentation.packages;

public final class sprluha implements sprtca {
   private sprtca spr_u2031_;

   public sprluha(sprvaia sprvaia) {
      this.spr_u2031_ = sprvaia.spr_u2339__u222C__uFEFF__u2014_/* $VF was: spr⌹∬﻿— */().iterator();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public spritha spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (spritha)this.spr_u2031_.next();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   @Override
   public spritha next() {
      return this.spr_u253A__u2536_();
   }
}
