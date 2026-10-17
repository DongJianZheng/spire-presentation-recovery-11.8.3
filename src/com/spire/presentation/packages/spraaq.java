package com.spire.presentation.packages;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

public final class spraaq implements WildcardType, Serializable {
   private static final long spr_u203C_ = 0L;
   private final Type spr_u201D_;
   private final Type spr_u2031_;

   @Override
   public String toString() {
      if (this.spr_u201D_ != null) {
         return new StringBuilder()
            .insert(0, sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u001c\u0007I\u0004Y\u0006\u001c"))
            .append(spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u201D_))
            .toString();
      } else {
         return this.spr_u2031_ == Object.class
            ? sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/")
            : new StringBuilder()
               .insert(0, sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u001c\u0011D\u0000Y\u001aX\u0007\u001c"))
               .append(spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u2031_))
               .toString();
      }
   }

   @Override
   public Type[] getUpperBounds() {
      Type[] atype = new Type[1];
      boolean flag = true;
      atype[0] = this.spr_u2031_;
      return atype;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof WildcardType && spryiq.spr_u322C__u20DD__u2531_/* $VF was: spr㈬⃝┱ */(this, (WildcardType)object);
   }

   public spraaq(Type[] atype, Type[] atype1) {
      sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */(atype1.length <= 1);
      sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */(atype.length == 1);
      if (atype1.length == 1) {
         sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(atype1[0]);
         spryiq.spr_u257C__u2531_/* $VF was: spr╼┱ */(atype1[0]);
         sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */(atype[0] == Object.class);
         this.spr_u201D_ = spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(atype1[0]);
         this.spr_u2031_ = Object.class;
      } else {
         sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(atype[0]);
         spryiq.spr_u257C__u2531_/* $VF was: spr╼┱ */(atype[0]);
         this.spr_u201D_ = null;
         this.spr_u2031_ = spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(atype[0]);
      }
   }

   @Override
   public Type[] getLowerBounds() {
      if (this.spr_u201D_ != null) {
         Type[] atype = new Type[1];
         boolean flag = true;
         atype[0] = this.spr_u201D_;
         return atype;
      } else {
         return spryiq.spr_u2031_;
      }
   }

   @Override
   public int hashCode() {
      return (this.spr_u201D_ != null ? 31 + this.spr_u201D_.hashCode() : 1) ^ 31 + this.spr_u2031_.hashCode();
   }
}
