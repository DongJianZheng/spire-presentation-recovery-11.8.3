package com.spire.presentation.packages;

import java.util.LinkedHashSet;
import java.util.Set;

public final class sprjxp {
   private final Set<sprrgq> spr_u2031_ = new LinkedHashSet<>();

   public synchronized boolean spr_u3004__u2535_/* $VF was: spr〄┵ */(sprrgq sprrgq) {
      return this.spr_u2031_.contains(sprrgq);
   }

   public synchronized int spr_u2155__u2535_/* $VF was: spr⅕┵ */() {
      return this.spr_u2031_.size();
   }

   public synchronized void spr_u252B__u2535_/* $VF was: spr┫┵ */(sprrgq sprrgq) {
      this.spr_u2031_.remove(sprrgq);
   }

   public synchronized void spr_u3027__u2535_/* $VF was: spr〧┵ */(sprrgq sprrgq) {
      this.spr_u2031_.add(sprrgq);
   }
}
