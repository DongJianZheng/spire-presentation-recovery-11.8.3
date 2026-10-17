package com.spire.presentation.collections;

import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public final class ColumnCollection extends ColumnList implements sprww {
   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2031_.copyTo(sprvvja, i);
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
