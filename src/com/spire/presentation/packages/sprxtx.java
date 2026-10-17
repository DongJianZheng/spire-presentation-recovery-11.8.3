package com.spire.presentation.packages;

public abstract class sprxtx {
   public abstract sprxtx spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

   public <T> Class<T> spr_u2583_/* $VF was: spr▃ */() {
      return ((sprxtx)((sprwvx)this).spr_u2529__u2583_/* $VF was: spr┩▃ */()).spr_u2583_/* $VF was: spr▃ */();
   }

   public abstract Object spr_u2514__u2022_/* $VF was: spr└• */();

   public <T> T spr_u2540_/* $VF was: spr╀ */() {
      return (T)((sprwvx)this).spr_u2529__u2583_/* $VF was: spr┩▃ */();
   }

   public <T> boolean spr_u215A__u2583_(T[] arg0) {
      boolean recoveredValue0 = (this instanceof com.spire.presentation.packages.sprwvx);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprwvx recoveredValue1 = (com.spire.presentation.packages.sprwvx)(this);
         java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprwvx)(recoveredValue1)).spr_u2529__u2583_();
         ((java.lang.Object[])(arg0))[0] = recoveredValue2;
         return ((1 & 1) != 0);
      }
   }

   public static <T> sprxtx spr_u2543__u2583_/* $VF was: spr╃▃ */(T object) {
      return new sprwvx<>(object);
   }

   public <T> void spr_u246B__u2507_/* $VF was: spr⑫┇ */(T object) {
      ((sprwvx)this).spr_u246B__u2585_/* $VF was: spr⑫▅ */(object);
   }

   public <T> boolean spr_u2242__u2584_/* $VF was: spr≂▄ */() {
      return this instanceof sprwvx;
   }

   public <T> boolean spr_u25CD__u2583_/* $VF was: spr◍▃ */(T object) {
      return object.getClass().getComponentType() != null
         ? this.spr_u2583_/* $VF was: spr▃ */() == object.getClass().getComponentType()
         : this.spr_u2583_/* $VF was: spr▃ */().toString().equals(object.toString());
   }
}
