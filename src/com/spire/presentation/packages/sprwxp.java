package com.spire.presentation.packages;

import java.util.Iterator;

public class sprwxp implements Iterable {
   private sprlpp spr_u2031_;

   @sprtea
   public sprwxp(sprlpp sprlpp) {
      this.spr_u2031_ = sprlpp;
   }

   @Override
   public Iterator iterator() {
      return new sprrmp(this.spr_u2031_);
   }
}
