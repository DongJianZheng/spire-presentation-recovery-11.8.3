package com.spire.presentation.packages;

import java.util.Comparator;

public class sprayga implements Comparator {
   private int spr_u2031_;

   public sprayga(int i) {
      this.spr_u2031_ = i == 1 ? 1 : -1;
   }

   @Override
   public int compare(Object object, Object object1) {
      double d0 = (Double)object;
      double d1 = (Double)object1;
      if (d0 < d1) {
         return -this.spr_u2031_;
      } else if (d0 > d1) {
         return this.spr_u2031_;
      } else if (d0 == d1) {
         return 0;
      } else if (Double.isNaN(d0)) {
         return Double.isNaN(d1) ? 0 : -this.spr_u2031_;
      } else {
         return this.spr_u2031_;
      }
   }
}
