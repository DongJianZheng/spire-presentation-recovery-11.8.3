package com.spire.presentation.collections;

import com.spire.presentation.packages.sprjkca;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public final class CommentCollection extends CommentList implements sprww {
   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u201D_.copyTo(sprvvja, i);
   }

   public CommentCollection(sprjkca sprjkca) {
      super(sprjkca);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.iterator();
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }
}
