package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkip implements Iterable {
   private sprcip spr_u2031_;

   @sprtea
   public sprkip(sprcip sprcip) {
      this.spr_u2031_ = sprcip;
   }

   @Override
   public Iterator iterator() {
      return new sprgcp(this.spr_u2031_);
   }
}
