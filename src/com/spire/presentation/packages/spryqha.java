package com.spire.presentation.packages;

import java.util.Iterator;

public final class spryqha implements sprww, sproq {
   private sprwvn spr_u2031_ = new sprwvn();

   public spryqha() {
   }

   public spryqha(int i, sprvaia sprvaia) {
      this();
      Iterator iterator;
      Iterator iterator1 = iterator = sprvaia.iterator();

      while (iterator1.hasNext()) {
         spritha spritha = (spritha)iterator.next();
         sprkvha sprkvha = new sprkvha(i, spritha);
         iterator1 = iterator;
         this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkvha);
      }
   }

   public sprpzha spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprpzha(this.spr_u2031_);
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.getSyncRoot();
   }

   public sprkvha spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (sprkvha)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public int spr_u2541__u222D__uFEFF__u2014_/* $VF was: spr╁∭﻿— */(sprkvha sprkvha) {
      return this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkvha);
   }

   public spryqha(sprkvha sprkvha) {
      this();
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkvha);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2031_.copyTo(sprvvja, i);
   }

   public void spr_u215E__u222D__uFEFF__u2014_/* $VF was: spr⅞∭﻿— */(sprkvha[] asprkvha, int i) {
      this.spr_u2031_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprkvha), i);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   public void spr_u253C__u222D__uFEFF__u2014_/* $VF was: spr┼∭﻿— */(sprkvha sprkvha) {
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprkvha);
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u2031_.isSynchronized();
   }
   @Override
   public sprtca iterator() {
      return this.spr_u222D__u00AC_();
   }
}
