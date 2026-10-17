package com.spire.presentation.packages;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public final class spryeq implements sprvaa {
   @Override
   public <T> sprhfq<T> spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq sprxdq, sprwiq<T> sprwiq) {
      Type type;
      if ((type = sprwiq.spr_u2583_/* $VF was: spr▃ */()) instanceof GenericArrayType || type instanceof Class && ((Class)type).isArray()) {
         Type type1 = spryiq.spr_u322D__u20DF__u2533_/* $VF was: spr㈭⃟┳ */(type);
         sprhfq sprhfq = sprxdq.spr_u2013__u2530_/* $VF was: spr–┰ */(sprwiq.spr_u2501__u2530_/* $VF was: spr━┰ */(type1));
         return (sprhfq<T>)(new spruiq<>(sprxdq, sprhfq, spryiq.spr_u2507__u2532_/* $VF was: spr┇┲ */(type1)));
      } else {
         return null;
      }
   }
}
