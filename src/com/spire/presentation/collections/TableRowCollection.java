package com.spire.presentation.collections;

import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public final class TableRowCollection extends RowList implements sprww {
   @Override
   public int size() {
      return this.getCount();
   }

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */(this.spr_u2031_, aobject, i);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }
}
