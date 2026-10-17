package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprgbia implements sprww, sproq {
   private sprwvn spr_u201D_ = new sprwvn();
   private boolean spr_u2031_;

   public boolean spr_u257A__u2513_/* $VF was: spr╺┓ */() {
      return this.spr_u2031_;
   }

   public spravha spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         spravha spravha;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((spravha = (spravha)iterator.next()).spr_u2540_/* $VF was: spr╀ */(), s)) {
            return spravha;
         }
      }

      return null;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u201D_.getSyncRoot();
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u201D_.isSynchronized();
   }

   public int spr_u222F__u222E__uFEFF__u2014_/* $VF was: spr∯∮﻿— */(spravha spravha) {
      return this.spr_u2031_ ? 0 : this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spravha);
   }

   public sprgbia spr_u2527__u222E__uFEFF__u2014_/* $VF was: spr┧∮﻿— */() {
      sprgbia sprgbia = new sprgbia();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         spravha spravha = (spravha)iterator.next();
         iterator1 = iterator;
         sprgbia.spr_u222F__u222E__uFEFF__u2014_/* $VF was: spr∯∮﻿— */(spravha);
      }

      sprgbia.spr_u2031_ = true;
      return sprgbia;
   }

   public sprfwha spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprfwha(this);
   }

   public void spr_u2102__u222D__uFEFF__u2014_/* $VF was: sprℂ∭﻿— */(spravha[] aspravha, int i) {
      this.spr_u201D_.copyTo(spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(aspravha, sprvvja.class), i);
   }

   public spravha spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (spravha)this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u201D_.copyTo(sprvvja, i);
   }

   public void spr_u2515__u222E__uFEFF__u2014_/* $VF was: spr┕∮﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public int size() {
      return this.spr_u201D_.size();
   }
   @Override
   public sprtca iterator() {
      return this.spr_u222D__u00AC_();
   }
}
