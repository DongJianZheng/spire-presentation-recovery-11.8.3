package com.spire.presentation.packages;

@sprrsa
public final class sprggka<T> extends sprifka<T> {
   @Override
   public boolean spr_u2533__u2019_(java.lang.Object bridgeArgument0, java.lang.Object bridgeArgument1) {
      T object = (T) bridgeArgument0;
      T object1 = (T) bridgeArgument1;

      return object == null ? object1 == null : object.equals(object1);
   }

   @Override
   public int spr_u252B__u2018_(java.lang.Object bridgeArgument0) {
      T object = (T) bridgeArgument0;

      return object == null ? 0 : object.hashCode();
   }
}
