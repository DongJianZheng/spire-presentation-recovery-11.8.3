package com.spire.presentation.packages;

import java.util.Iterator;

public class sprzvp implements Iterable {
   private sprfpp spr_u2031_;

   @sprtea
   public sprzvp(sprfpp sprfpp) {
      this.spr_u2031_ = sprfpp;
   }

   @Override
   public Iterator iterator() {
      return new sprjhp(this.spr_u2031_);
   }
}
