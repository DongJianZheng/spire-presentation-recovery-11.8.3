package com.spire.presentation.packages;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

public final class sprliq implements ParameterizedType, Serializable {
   private static final long spr_u2026_ = 0L;
   private final Type[] spr_u203C_;
   private final Type spr_u201D_;
   private final Type spr_u2031_;

   @Override
   public Type[] getActualTypeArguments() {
      return (Type[])this.spr_u203C_.clone();
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.spr_u203C_) ^ this.spr_u201D_.hashCode() ^ spryiq.spr_u2158__u2532_/* $VF was: spr⅘┲ */(this.spr_u2031_);
   }

   public sprliq(Type type, Type type1, Type... atype) {
      if (type1 instanceof Class) {
         Class oclass;
         boolean flag = Modifier.isStatic((oclass = (Class)type1).getModifiers()) || oclass.getEnclosingClass() == null;
         sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */(type != null || flag);
      }

      this.spr_u2031_ = type == null ? null : spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(type);
      this.spr_u201D_ = spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(type1);
      this.spr_u203C_ = (Type[])atype.clone();
      int i = 0;
      int j = this.spr_u203C_.length;

      for (int k = i; k < j; k = i) {
         sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(this.spr_u203C_[i]);
         spryiq.spr_u257C__u2531_/* $VF was: spr╼┱ */(this.spr_u203C_[i]);
         Type[] atype1 = this.spr_u203C_;
         int l = i;
         Type type2 = spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(this.spr_u203C_[i]);
         i++;
         atype1[l] = type2;
      }
   }

   @Override
   public String toString() {
      int i;
      if ((i = this.spr_u203C_.length) == 0) {
         return spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u201D_);
      }

      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder(30 * (i + 1)))
         .append(spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u201D_))
         .append("<")
         .append(spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u203C_[0]));
      int j = 1;

      for (int k = j; k < i; k = j) {
         stringbuilder.append(sproho.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ky")).append(spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u203C_[j++]));
      }

      return stringbuilder.append(">").toString();
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof ParameterizedType && spryiq.spr_u322C__u20DD__u2531_/* $VF was: spr㈬⃝┱ */(this, (ParameterizedType)object);
   }

   @Override
   public Type getOwnerType() {
      return this.spr_u2031_;
   }

   @Override
   public Type getRawType() {
      return this.spr_u201D_;
   }
}
