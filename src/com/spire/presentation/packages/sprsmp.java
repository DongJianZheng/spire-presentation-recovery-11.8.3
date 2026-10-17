package com.spire.presentation.packages;

import java.util.Iterator;

public class sprsmp implements Iterable {
   private sprgwp spr_u2031_;

   @Override
   public Iterator iterator() {
      return new sprxqp(this.spr_u2031_);
   }

   @sprtea
   public sprsmp(sprgwp sprgwp) {
      this.spr_u2031_ = sprgwp;
   }
}
