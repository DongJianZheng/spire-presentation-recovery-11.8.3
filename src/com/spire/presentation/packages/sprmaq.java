package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Field;

public class sprmaq extends spraiq {
   public final boolean spr_u201C_;
   public final java.lang.reflect.Field spr_u2018_;
   public final sprwiq spr_u2020_;
   public final boolean spr_u2026_;
   public final sprhfq spr_u203C_;
   public final sprnyp spr_u201D_;
   public final sprxdq spr_u2031_;

   @Override
   public void spr_u232D__u2532_/* $VF was: spr⌭┲ */(sprndq sprndq, Object object) throws IOException, IllegalAccessException {
      Object object1;
      if ((object1 = this.spr_u203C_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq)) != null || !this.spr_u2026_) {
         this.spr_u2018_.set(object, object1);
      }
   }

   @Override
   public void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, Object object) throws IOException, IllegalAccessException {
      Object object1 = this.spr_u2018_.get(object);
      sprhfq sprhfq = this.spr_u201C_ ? this.spr_u203C_ : new sprqzp(this.spr_u2031_, this.spr_u203C_, this.spr_u2020_.spr_u2583_/* $VF was: spr▃ */());
      sprhfq.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, object1);
   }

   @Override
   public boolean spr_u21A1__u2532_(java.lang.Object arg0) throws java.io.IOException, java.lang.IllegalAccessException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spraiq)(this)).spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         java.lang.reflect.Field recoveredValue1 = ((com.spire.presentation.packages.sprmaq)(this)).spr_u2018_;
         java.lang.Object recoveredValue2 = ((java.lang.reflect.Field)(recoveredValue1)).get((java.lang.Object)(arg0));
         if (((java.lang.Object)(recoveredValue2)) == ((java.lang.Object)(arg0))) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   public sprmaq(sprnyp sprnyp, String s, boolean i, boolean j, Field field, boolean k, sprhfq sprhfq, sprxdq sprxdq, sprwiq sprwiq, boolean l) {
      super(s, (boolean)i, (boolean)j);
      this.spr_u201D_ = sprnyp;
      this.spr_u2018_ = field;
      this.spr_u201C_ = (boolean)k;
      this.spr_u203C_ = sprhfq;
      this.spr_u2031_ = sprxdq;
      this.spr_u2020_ = sprwiq;
      this.spr_u2026_ = (boolean)l;
   }
}
