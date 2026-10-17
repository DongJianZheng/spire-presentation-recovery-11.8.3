package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprnhaa implements Iterable {
   private sprwvn spr_u2031_ = new sprwvn();

   @sprtea
   public int spr_u2031__u25A8_/* $VF was: spr‱▨ */(sprhlaa sprhlaa) {
      if (sprhlaa == null) {
         throw new NullPointerException("value");
      } else {
         return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprhlaa);
      }
   }

   @sprtea
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.iterator();
   }

   @sprtea
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   @sprtea
   public sprhlaa spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprhlaa)this.spr_u2031_.get(i);
   }

   @sprtea
   public sprhlaa spr_u251A_/* $VF was: spr┚ */(String s) {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprhlaa a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprhlaa)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
            return a;
         }
      }

      return null;
   }

   @sprtea
   public void spr_u253B__u25A9_/* $VF was: spr┻▩ */(int i, sprhlaa sprhlaa) {
      if (sprhlaa == null) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_.set(i, sprhlaa);
   }

   @sprtea
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
