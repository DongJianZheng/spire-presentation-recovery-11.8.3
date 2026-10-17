package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtgp implements Iterable {
   private sprmjp spr_u2031_;

   @sprtea
   public sprtgp(sprmjp sprmjp) {
      this.spr_u2031_ = sprmjp;
   }

   @Override
   public Iterator iterator() {
      return new sprwdp(this.spr_u2031_);
   }
}
