package com.spire.presentation.packages;

import java.util.Iterator;

public class sprwjp implements Iterable {
   private sprmjp spr_u2031_;

   @Override
   public Iterator iterator() {
      return new sprvdp(this.spr_u2031_);
   }

   @sprtea
   public sprwjp(sprmjp sprmjp) {
      this.spr_u2031_ = sprmjp;
   }
}
