package com.spire.presentation.packages;

import java.util.Iterator;

public class sprcega implements sprww {
   public final sprvdga spr_u201D_;

   private Iterator spr_u2031_;

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      Iterator iterator;
      Iterator iterator1 = iterator = sprvdga.spr_u224B__u2042__uFEFF__u2014_/* $VF was: spr≋⁂﻿— */(this.spr_u201D_).values().iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(object, i);
         i++;
      }
   }

   @Override
   public sprtca iterator() {
      return new spruyfa(this);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public int size() {
      return this.spr_u201D_.size();
   }

   public sprcega(sprvdga sprvdga) {
      this.spr_u201D_ = sprvdga;
      this.spr_u2031_ = sprvdga.spr_u224B__u2042__uFEFF__u2014_/* $VF was: spr≋⁂﻿— */(this.spr_u201D_).values().iterator();
   }

   public static Iterator spr_u233E__u203B__uFEFF__u2014_(sprcega arg0) {
      return arg0.spr_u2031_;
   }


    public static  Iterator spr_u203B__u203B__uFEFF__u2014_(sprcega arg0, Iterator arg1) {
        arg0.spr_u2031_ = arg1;
        return arg0.spr_u2031_;
    }
}
