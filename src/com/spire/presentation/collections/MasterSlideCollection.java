package com.spire.presentation.collections;

import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;

public class MasterSlideCollection extends MasterSlideList implements sprww {
   public MasterSlideCollection(sprrbca sprrbca) {
      super(sprrbca);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.iterator();
   }

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u201D_), aobject, i);
   }
}
