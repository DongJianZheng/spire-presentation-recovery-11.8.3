package com.spire.presentation.packages;

public class spradga {
   public static double spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(double d0, double d1) {
      if (Math.abs(d0) > Math.abs(d1)) {
         double d4 = d1 / d0;
         return Math.abs(d0) * Math.sqrt(1.0 + d4 * d4);
      } else if (d1 != 0.0) {
         double d3 = d0 / d1;
         return Math.abs(d1) * Math.sqrt(1.0 + d3 * d3);
      } else {
         double d2 = 0.0;
         return 0.0;
      }
   }
}
