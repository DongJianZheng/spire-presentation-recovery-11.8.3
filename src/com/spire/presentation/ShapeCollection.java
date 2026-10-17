package com.spire.presentation;

import com.spire.presentation.collections.ShapeList;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;

public final class ShapeCollection extends ShapeList implements sprww {
   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_uFE3B_), aobject, i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public sprtca iterator() {
      return this.spr_uFE3B_.iterator();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }
}
