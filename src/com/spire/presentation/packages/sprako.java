package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprako {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 8;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s = (String)iterator.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00190;-\u0016256/-").equals(s)) {
         return 1;
      } else if ("Vertical".equals(s)) {
         return 2;
      } else if (sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011{\"r*d&z\u0002z5\u007f-}&").equals(s)) {
         return 4;
      } else if (sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011303)\t(8-3%?1").equals(s)) {
         return 8;
      } else {
         throw new IllegalArgumentException(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("K-u-q4pc[.x\u0013r6m\u0007l*h&l\u0010j1w-y\fn7w,p0>-\u007f.{m"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00190;-\u0016256/-");
         case 2:
            return "Vertical";
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016p(p,i->\u0006s%N/k0Z1w5{1M7l*p$Q3j*q-mch\"r6{m");
         case 4:
            return sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011{\"r*d&z\u0002z5\u007f-}&");
         case 8:
            return sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011303)\t(8-3%?1");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00190;-\u0016256/-");
         case 2:
            return "Vertical";
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016p(p,i->\u0006s%N/k0Z1w5{1M7l*p$Q3j*q-mch\"r6{m");
         case 4:
            return sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011{\"r*d&z\u0002z5\u007f-}&");
         case 8:
            return sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011303)\t(8-3%?1");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((1 & i) == 1) {
         hashset.add(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00190;-\u0016256/-"));
      }

      if ((2 & i) == 2) {
         hashset.add("Vertical");
      }

      if ((4 & i) == 4) {
         hashset.add(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011{\"r*d&z\u0002z5\u007f-}&"));
      }

      if ((8 & i) == 8) {
         hashset.add(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011303)\t(8-3%?1"));
      }

      return hashset;
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 8};
   }
}
