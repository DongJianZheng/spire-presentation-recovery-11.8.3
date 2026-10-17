package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public abstract class sprlyq<T extends sprjdn> {
   public final List<T> spr_u2031_ = new ArrayList<>();

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_.isEmpty();
   }

   public final void spr_u2122__u2538_/* $VF was: spr™┸ */(T sprjdn) {
      this.spr_u2031_.remove(sprjdn);
   }

   public final void spr_u2587__u2538_/* $VF was: spr▇┸ */(T sprjdn) {
      this.spr_u2031_.clear();
      this.spr_u2031_.add((T)sprjdn);
   }

   public final void spr_u3181__u252C_/* $VF was: sprㆁ┬ */(T sprjdn) {
      this.spr_u2031_.add((T)sprjdn);
   }
}
