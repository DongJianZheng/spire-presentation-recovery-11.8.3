package com.spire.presentation.packages;

import java.util.Iterator;

public class sprusp implements Iterable {
   private sprenp spr_u2031_;

   @Override
   public Iterator iterator() {
      return new sprlvp(this.spr_u2031_);
   }

   @sprtea
   public sprusp(sprenp sprenp) {
      this.spr_u2031_ = sprenp;
   }
}
