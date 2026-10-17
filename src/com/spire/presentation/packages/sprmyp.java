package com.spire.presentation.packages;

import java.lang.reflect.Type;
import java.util.Collection;

public final class sprmyp implements sprvaa {
   private final sprjjq spr_u2031_;

   public sprmyp(sprjjq sprjjq) {
      this.spr_u2031_ = sprjjq;
   }

   @Override
   public <T> sprhfq<T> spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq sprxdq, sprwiq<T> sprwiq) {
      Type type = sprwiq.spr_u2583_/* $VF was: spr▃ */();
      Class oclass = sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */();
      if (!Collection.class.isAssignableFrom(oclass)) {
         return null;
      }

      Type type1 = spryiq.spr_u203C__u2532_/* $VF was: spr‼┲ */(type, oclass);
      sprhfq sprhfq = sprxdq.spr_u2013__u2530_/* $VF was: spr–┰ */(sprwiq.spr_u2501__u2530_/* $VF was: spr━┰ */(type1));
      sprbda sprbda = this.spr_u2031_.spr_u252E__u2532_/* $VF was: spr┮┲ */(sprwiq);
      return new sprvcq(sprxdq, type1, sprhfq, sprbda);
   }
}
