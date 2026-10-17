package com.spire.presentation.packages;

public final class sprfsha implements sprww {
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u253C__u222E__uFEFF__u2014_/* $VF was: spr┼∮﻿— */(spryzha[] aspryzha, int i) {
      if (aspryzha == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && i < aspryzha.length) {
         this.spr_u2031_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aspryzha), i);
      } else {
         throw new sprawja("index");
      }
   }

   public sprrzha spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprrzha(this.spr_u2031_);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void spr_u252F__u222E__uFEFF__u2014_/* $VF was: spr┯∮﻿— */(spryzha spryzha) {
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spryzha);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && i < sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         this.spr_u2031_.copyTo(sprvvja, i);
      } else {
         throw new sprawja("index");
      }
   }

   public spryzha spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (spryzha)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.getSyncRoot();
   }
   @Override
   public sprtca iterator() {
      return this.spr_u222D__u00AC_();
   }
}
