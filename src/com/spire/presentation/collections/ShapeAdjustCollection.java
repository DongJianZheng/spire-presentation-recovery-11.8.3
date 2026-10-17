package com.spire.presentation.collections;

import com.spire.presentation.ShapeNode;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public final class ShapeAdjustCollection extends ShapeAdjustmentList implements sprww {
   @Override
   public sprtca iterator() {
      return this.spr_u2031_.getTagsList().iterator();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public ShapeAdjustCollection(ShapeNode shapenode) {
      super(shapenode);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public int size() {
      return this.getCount();
   }

   public Object[] spr_u215B__u2109_/* $VF was: spr⅛℉ */(Object[] aobject) {
      Object[] aobject1 = new Object[0];
      boolean flag = true;
      return aobject1;
   }

   public void copyTo(Object[] aobject, int i) {
      System.arraycopy(this.spr_u2031_.spr_u2031_.spr_u00A7_, 0, aobject, i, this.spr_u2031_.spr_u2031_.spr_u00A7_.length);
   }
}
