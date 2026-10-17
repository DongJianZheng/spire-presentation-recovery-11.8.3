package com.spire.presentation.collections;

import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public final class TabStopCollection extends TabStopList implements sprww {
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
      return this.getCount();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u201D_.spr_u2551__u00AC_/* $VF was: spr║¬ */().copyTo(sprvvja, i);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }
}
