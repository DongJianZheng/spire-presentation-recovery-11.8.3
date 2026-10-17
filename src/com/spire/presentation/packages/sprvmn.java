package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprvmn implements Iterable {
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2243__u2506_/* $VF was: spr≃┆ */(sprny sprny) {
      if (this.spr_u2031_.contains(sprny)) {
         this.spr_u2031_.remove(sprny);
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > i) {
         this.spr_u2031_.remove(i);
      }
   }

   public sprny spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 ? (sprny)this.spr_u2031_.get(i) : null;
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.iterator();
   }

   public sprny spr_u2444__u2506_/* $VF was: spr⑄┆ */() {
      return this.spr_u2534_/* $VF was: spr┴ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1);
   }

   public void spr_u2504__u2507_/* $VF was: spr┄┇ */(sprny sprny) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprny);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
