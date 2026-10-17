package com.spire.presentation.packages;

public class sprseka implements sprww, sproq {
   private sprwvn spr_u2031_ = new sprwvn();

   @sprtea
   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2031_.copyTo(sprvvja, i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   public sprseka(sprdaka[] asprdaka) {
      sprdaka[] asprdaka1 = asprdaka;
      int i = asprdaka.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprdaka sprdaka = asprdaka1[j];
         j++;
         this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprdaka);
      }
   }

   @sprtea
   @Override
   public boolean isSynchronized() {
      return false;
   }

   @sprvua(spr_u233B__u201C_ = 1)
   public int spr_u2122__u2449__uFEFF__u2014_/* $VF was: spr™⑉﻿— */(sprdaka sprdaka) {
      return this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprdaka);
   }

   public sprdaka spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      Object object;
      return (object = this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)) instanceof sprdaka ? (sprdaka)object : null;
   }

   @sprtea
   @Override
   public Object getSyncRoot() {
      return this;
   }

   public void spr_u222F__u244A__uFEFF__u2014_/* $VF was: spr∯⑊﻿— */(sprdaka[] asprdaka, int i) {
      throw new sprrdia();
   }
}
