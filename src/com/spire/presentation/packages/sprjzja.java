package com.spire.presentation.packages;

@Deprecated
public class sprjzja implements sprrla {
   public static Object spr_u2026_ = new Object();
   private sprddja spr_u203C_;
   public static sprjzja spr_u201D_ = new sprjzja(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   public static sprjzja spr_u2031_;

   public sprjzja() {
      if (!spr_u2042__u2447__uFEFF__u2014_/* $VF was: spr⁂⑇﻿— */(sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */(), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())) {
         this.spr_u203C_ = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u2555__u232C__uFEFF__u2014_/* $VF was: spr╕⌬﻿— */();
      }
   }

   @Override
   public int spr_u252B__u2018_/* $VF was: spr┫‘ */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      String s = object instanceof String ? (String)object : null;
      if (s == null) {
         return object.hashCode();
      }

      int i = 0;
      int j;
      if (this.spr_u203C_ != null && !spr_u252C__u2447__uFEFF__u2014_/* $VF was: spr┬⑇﻿— */(this.spr_u203C_, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())) {
         s = this.spr_u203C_.spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(s);

         for (int k = j = 0; k < s.length(); k = j) {
            char c1 = s.charAt(j);
            k = i * 31;
            j++;
            i = k + c1;
         }
      } else {
         for (int l = j = 0; l < s.length(); l = j) {
            char c0 = sprmbka.spr_u25A8__u2446__uFEFF__u2014_/* $VF was: spr▨⑆﻿— */(s.charAt(j), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
            l = i * 31;
            j++;
            i = l + c0;
         }
      }

      return i;
   }

   public static sprjzja spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */() {
      return spr_u201D_;
   }

   public sprjzja(sprvfja sprvfja) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      }

      if (!spr_u2042__u2447__uFEFF__u2014_/* $VF was: spr⁂⑇﻿— */(sprvfja, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())) {
         this.spr_u203C_ = sprvfja.spr_u2555__u232C__uFEFF__u2014_/* $VF was: spr╕⌬﻿— */();
      }
   }

   public static boolean spr_u252C__u2447__uFEFF__u2014_/* $VF was: spr┬⑇﻿— */(sprddja sprddja, sprvfja sprvfja) {
      return sprddja.spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */() == sprvfja.spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */();
   }

   public static sprjzja spr_u2592__u2534_/* $VF was: spr▒┴ */() {
      synchronized (spr_u2026_) {
         if (spr_u2031_ == null) {
            spr_u2031_ = new sprjzja();
         } else if (spr_u2031_.spr_u203C_ == null) {
            if (!spr_u2042__u2447__uFEFF__u2014_/* $VF was: spr⁂⑇﻿— */(sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */(), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())) {
               spr_u2031_ = new sprjzja();
            }
         } else if (!spr_u252C__u2447__uFEFF__u2014_/* $VF was: spr┬⑇﻿— */(spr_u2031_.spr_u203C_, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */())) {
            spr_u2031_ = new sprjzja();
         }

         return spr_u2031_;
      }
   }

      public static boolean spr_u2042__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprvfja arg0, com.spire.presentation.packages.sprvfja arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvfja)(arg0)).spr_u253E__u2326__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprvfja)(arg1)).spr_u253E__u2326__uFEFF__u2014_();
      if (!(recoveredValue0 != recoveredValue1)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }

}
