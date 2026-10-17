package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkbka implements sprww {
   private boolean spr_u201D_;
   private sprqeka spr_u2031_;

   public sprkbka(sprqeka sprqeka, boolean i) {
      this.spr_u2031_ = sprqeka;
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprtca iterator() {
      return new spribka(this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */(), this.spr_u201D_);
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.getSyncRoot();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array", sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?\u001a,\u0011m\u000b,\u0006#\u00079H/\rm\u00068\u0004!F"));
      }

      if (i < 0) {
         throw new sprawja("index", sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("d{ipu5df-yhf~5y}l{-%"));
      }

      if (i > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         throw new sprdeja(sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0006)\r5H$\u001bm\u001c\"\u0007m\u0004,\u001a*\r"));
      }

      if (this.size() > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i) {
         throw new sprquha(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Czy5h{b`j}-gbz`5d{-aep-t\u007fgll"));
      }

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.iterator(); iterator1.hasNext(); i++) {
         iterator1 = iterator;
         Object object = iterator.next();
         sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(object, i);
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }
}
