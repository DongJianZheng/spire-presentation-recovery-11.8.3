package com.spire.presentation.packages;

import java.util.Iterator;

public class sprozfa implements sprww {
   public final sprvdga spr_u2031_;

   private Iterator spr_u201D_;

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      Iterator iterator;
      Iterator iterator1 = iterator = sprvdga.spr_u224B__u2042__uFEFF__u2014_/* $VF was: spr≋⁂﻿— */(this.spr_u2031_).keySet().iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(object, i);
         i++;
      }
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   public sprozfa(sprvdga sprvdga) {
      this.spr_u2031_ = sprvdga;
      this.spr_u201D_ = sprvdga.spr_u224B__u2042__uFEFF__u2014_/* $VF was: spr≋⁂﻿— */(this.spr_u2031_).keySet().iterator();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public sprtca iterator() {
      return new sprpega(this);
   }

   public static Iterator spr_u232C__u2042__uFEFF__u2014_(sprozfa arg0) {
      return arg0.spr_u201D_;
   }

   public static java.util.Iterator spr_u222E__u2042__uFEFF__u2014_(com.spire.presentation.packages.sprozfa arg0, java.util.Iterator arg1) {
      arg0.spr_u201D_ = arg1;
      return arg1;
   }
}
