package com.spire.presentation.packages;

import java.util.Iterator;

public class sprhvp implements Iterable {
   private sprjpp spr_u2031_;

   @sprtea
   public sprhvp(sprjpp sprjpp) {
      this.spr_u2031_ = sprjpp;
   }

   @Override
   public Iterator iterator() {
      return new spranp(this.spr_u2031_);
   }
}
