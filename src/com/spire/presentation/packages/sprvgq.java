package com.spire.presentation.packages;

import java.lang.reflect.Type;
import java.util.Map;

public final class sprvgq implements sprvaa {
   public final boolean spr_u201D_;
   private final sprjjq spr_u2031_;

   public sprvgq(sprjjq sprjjq, boolean i) {
      this.spr_u2031_ = sprjjq;
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public <T> sprhfq<T> spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq sprxdq, sprwiq<T> sprwiq) {
      Type type = sprwiq.spr_u2583_/* $VF was: spr▃ */();
      Class oclass = sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */();
      if (!Map.class.isAssignableFrom(oclass)) {
         return null;
      }

      Type[] atype = spryiq.spr_u322D__u20DF__u2532_/* $VF was: spr㈭⃟┲ */(type, spryiq.spr_u2507__u2532_/* $VF was: spr┇┲ */(type));
      sprhfq sprhfqx = this.spr_u224B__u2532_/* $VF was: spr≋┲ */(sprxdq, atype[0]);
      sprhfq sprhfqx__local25_14 = sprxdq.spr_u2013__u2530_/* $VF was: spr–┰ */(sprwiq.spr_u2501__u2530_/* $VF was: spr━┰ */(atype[1]));
      sprbda sprbda = this.spr_u2031_.spr_u252E__u2532_/* $VF was: spr┮┲ */(sprwiq);
      return new sprogq(this, sprxdq, atype[0], sprhfqx__local25_14, atype[1], sprhfqx__local25_14, sprbda);
   }

   private com.spire.presentation.packages.sprhfq<?> spr_u224B__u2532_(com.spire.presentation.packages.sprxdq arg0, java.lang.reflect.Type arg1) {
      java.lang.Class recoveredValue0 = java.lang.Boolean.TYPE;
      if (((java.lang.Object)(arg1)) == ((java.lang.Object)(recoveredValue0))) {
         com.spire.presentation.packages.sprhfq recoveredValue1 = com.spire.presentation.packages.sprlfq.spr_u00AC_;
         return (com.spire.presentation.packages.sprhfq<?>)((com.spire.presentation.packages.sprhfq)(recoveredValue1));
      } else {
         java.lang.Class recoveredValue2 = java.lang.Boolean.class;
         if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue2)))) {
            com.spire.presentation.packages.sprhfq recoveredValue3 = com.spire.presentation.packages.sprlfq.spr_u00AC_;
            return (com.spire.presentation.packages.sprhfq<?>)((com.spire.presentation.packages.sprhfq)(recoveredValue3));
         }
         com.spire.presentation.packages.sprwiq recoveredValue4 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(arg1));
         com.spire.presentation.packages.sprhfq recoveredValue5 = ((com.spire.presentation.packages.sprxdq)(arg0)).spr_u2013__u2530_((com.spire.presentation.packages.sprwiq)(recoveredValue4));
         return (com.spire.presentation.packages.sprhfq<?>)((com.spire.presentation.packages.sprhfq)(recoveredValue5));
      }
   }
}
