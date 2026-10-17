package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprban implements sprvt {
   private sprlp spr_u2031_;

   public sprban(sprlp sprlp) {
      this.spr_u2031_ = sprlp;
   }

   @Override
   public Iterator iterator() {
      return new sprfen(this.spr_u2031_);
   }
}
