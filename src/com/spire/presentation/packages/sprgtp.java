package com.spire.presentation.packages;

import java.util.Iterator;

public class sprgtp implements Iterable {
   private sprrpp spr_u2031_;

   @sprtea
   public sprgtp(sprrpp sprrpp) {
      this.spr_u2031_ = sprrpp;
   }

   @Override
   public Iterator iterator() {
      return new sprysp(this.spr_u2031_);
   }
}
