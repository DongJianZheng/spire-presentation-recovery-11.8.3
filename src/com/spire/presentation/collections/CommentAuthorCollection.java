package com.spire.presentation.collections;

import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public final class CommentAuthorCollection extends CommentAuthorList implements sprww {
   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public CommentAuthorCollection(sprrbca sprrbca) {
      super(sprrbca);
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u201D_.copyTo(sprvvja, i);
   }
}
