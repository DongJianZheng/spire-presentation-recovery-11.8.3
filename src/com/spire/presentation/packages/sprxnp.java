package com.spire.presentation.packages;

import java.util.Iterator;

public class sprxnp implements Iterable {
   private sprarp spr_u2031_;

   @sprtea
   public sprxnp(sprarp sprarp) {
      this.spr_u2031_ = sprarp;
   }

   @Override
   public Iterator iterator() {
      return new sprump(this.spr_u2031_);
   }
}
