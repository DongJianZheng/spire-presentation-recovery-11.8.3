package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;

public final class sprevfa {
   public static AffineTransform spr_u00A7__u2020__uFEFF__u2014_/* $VF was: spr§†﻿— */(Rectangle rectangle, Rectangle rectangle1) {
      double d0 = rectangle1.width / rectangle.getWidth();
      double d1 = rectangle1.height / rectangle.getHeight();
      return new AffineTransform(d0, 0.0, 0.0, d1, rectangle1.x - d0 * rectangle.x, rectangle1.y - d1 * rectangle.y);
   }

   public static boolean spr_u2531__u2021__uFEFF__u2014_/* $VF was: spr┱‡﻿— */(float[] afloat, float[] afloat1) {
      if (afloat == afloat1) {
         return true;
      }

      if (afloat != null && afloat1 != null) {
         if (afloat.length != afloat1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j < afloat.length; j = ++i) {
            if (afloat[i] != afloat1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
