package com.spire.presentation.packages;

public class sprogfa {
   public static int spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(int i, int j) {
      return spr_u201D__u00B6__uFEFF__u2014_/* $VF was: spr”¶﻿— */(i + (1 << j - 1), j);
   }

   public static int spr_u215D__u2517_/* $VF was: spr⅝┗ */(int i, int j) {
      int k;
      int l = k = i + (j - 1);
      return l - l % j;
   }

   public static int spr_u201D__u00B6__uFEFF__u2014_/* $VF was: spr”¶﻿— */(int i, int j) {
      return i >> j;
   }

   public static int spr_u251B__u00B6__uFEFF__u2014_/* $VF was: spr┛¶﻿— */(int i, int j) {
      return (i + j - 1) / j;
   }
}
