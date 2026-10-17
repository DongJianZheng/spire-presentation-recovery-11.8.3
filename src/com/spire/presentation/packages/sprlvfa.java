package com.spire.presentation.packages;

public class sprlvfa {
   private double[] spr_u2031_;

   public sprlvfa(double[] adouble) {
      this.spr_u2031_ = sprsmfa.spr_u233E__u201D__uFEFF__u2014_/* $VF was: spr⌾”﻿— */(adouble);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this) == sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(object)) {
         sprlvfa sprlvfa = (sprlvfa)object;
         return spr_u2449__u201C__uFEFF__u2014_/* $VF was: spr⑉“﻿— */(this.spr_u2031_, sprlvfa.spr_u2031_);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return spr_u2594__u2019__uFEFF__u2014_/* $VF was: spr▔’﻿— */(this.spr_u2031_);
   }

   public static boolean spr_u2449__u201C__uFEFF__u2014_/* $VF was: spr⑉“﻿— */(double[] adouble, double[] adouble1) {
      if (adouble == adouble1) {
         return true;
      }

      if (adouble != null && adouble1 != null && adouble.length == adouble1.length) {
         int i;
         for (int j = i = 0; j < adouble.length; j = ++i) {
            if (sprtzja.spr_u2539__u2446__uFEFF__u2014_/* $VF was: spr┹⑆﻿— */(adouble[i]) != sprtzja.spr_u2539__u2446__uFEFF__u2014_/* $VF was: spr┹⑆﻿— */(adouble1[i])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int spr_u2594__u2019__uFEFF__u2014_/* $VF was: spr▔’﻿— */(double[] adouble) {
      if (adouble == null) {
         return 0;
      }

      int i = 1;

      int j;
      for (int l = j = 0; l < adouble.length; l = j) {
         long k = sprtzja.spr_u2539__u2446__uFEFF__u2014_/* $VF was: spr┹⑆﻿— */(adouble[j]);
         l = 31 * i;
         long i1 = k ^ k >> 32;
         j++;
         i = l + (int)i1;
      }

      return i;
   }
}
