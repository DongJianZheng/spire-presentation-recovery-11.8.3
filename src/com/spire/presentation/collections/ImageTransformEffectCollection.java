package com.spire.presentation.collections;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.PictureShape;
import com.spire.presentation.drawing.ImageTransformEx;
import com.spire.presentation.drawing.ImageTransformOperationEx;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;
import java.util.Iterator;

public final class ImageTransformEffectCollection extends ImageTransformEx implements sprww {
   public ImageTransformEffectCollection(PictureShape pictureshape) {
      super(pictureshape);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      StringBuilder stringbuilder = new StringBuilder();
      Iterator a;
      Iterator iterator1 = a = this.iterator();

      while (iterator1.hasNext()) {
         ImageTransformOperationEx ax = (ImageTransformOperationEx)a.next();
         iterator1 = a;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, ax.spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr));
         stringbuilder.append(';');
      }

      return stringbuilder.toString();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2020_.copyTo(sprvvja, i);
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
