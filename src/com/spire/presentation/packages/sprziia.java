package com.spire.presentation.packages;

import java.util.Comparator;

public class sprziia implements Comparator, sprrla {
   @Override
   public int spr_u252B__u2018_/* $VF was: spr┫‘ */(Object object) {
      return object.hashCode();
   }

   @Override
   public int compare(Object object, Object object1) {
      if (object instanceof String) {
         return object.equals(object1) ? 0 : 1;
      } else {
         return object == object1 ? 0 : 1;
      }
   }

   public sprziia(com.spire.presentation.packages.sprpdia arg0) {
      this();
   }

   private sprziia() {
      super();
   }
}
