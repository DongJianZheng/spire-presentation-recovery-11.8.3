package com.spire.presentation.packages;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public final class sprldq implements GenericArrayType, Serializable {
   private static final long spr_u201D_ = 0L;
   private final Type spr_u2031_;

   @Override
   public boolean equals(Object object) {
      return object instanceof GenericArrayType && spryiq.spr_u322C__u20DD__u2531_/* $VF was: spr㈬⃝┱ */(this, (GenericArrayType)object);
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u2031_)).append("[]").toString();
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprldq(Type type) {
      this.spr_u2031_ = spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(type);
   }

   @Override
   public Type getGenericComponentType() {
      return this.spr_u2031_;
   }
}
