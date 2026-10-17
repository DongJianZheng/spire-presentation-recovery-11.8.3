package com.spire.presentation.collections;

import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;

public final class ImageCollection extends EmbedImageList implements sprww {
   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public ImageCollection(sprrbca sprrbca) {
      super(sprrbca);
   }

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2046_), aobject, i);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public int size() {
      return this.getCount();
   }
}
