package com.spire.presentation.packages;

import java.util.Iterator;

public class sprogp implements Iterable {
   private sprcip spr_u2031_;

   @Override
   public Iterator iterator() {
      return new sprejp(this.spr_u2031_);
   }

   @sprtea
   public sprogp(sprcip sprcip) {
      this.spr_u2031_ = sprcip;
   }
}
