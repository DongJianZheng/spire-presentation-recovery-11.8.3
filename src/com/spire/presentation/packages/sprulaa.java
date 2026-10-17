package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprulaa {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("HH}XvLh").equals(s)) {
         return 0;
      } else if ("Bold".equals(s)) {
         return 1;
      } else if ("Italic".equals(s)) {
         return 2;
      } else if (sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Y\u001cR9B\u0011Z\u0019U").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("OCqCuZt\r_@xH~I\u007fI\\BtYIYcA\u007f\rtLwH4"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0015Q\u0005Z\u0011D");
         case 1:
            return "Bold";
         case 2:
            return "Italic";
         case 3:
            return sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("ouA~dnLvDy");
         default:
            return sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%X\u001bX\u001fA\u001e\u00165[\u0012S\u0014R\u0015R6Y\u001eB#B\tZ\u0015\u0016\u0006W\u001cC\u0015\u0018");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("HH}XvLh");
         case 1:
            return "Bold";
         case 2:
            return "Italic";
         case 3:
            return sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Y\u001cR9B\u0011Z\u0019U");
         default:
            return sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("xtFtBmC:hwO\u007fI~H~kuCn~nTvH:[{AoH4");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((0 & i) == 0) {
         set.add(sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0015Q\u0005Z\u0011D"));
      }

      if ((1 & i) == 1) {
         set.add("Bold");
      }

      if ((2 & i) == 2) {
         set.add("Italic");
      }

      if ((3 & i) == 3) {
         set.add(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("ouA~dnLvDy"));
      }

      return set;
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator a;
      for (Iterator iterator1 = a = set.iterator(); iterator1.hasNext(); iterator1 = a) {
         String s = (String)a.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }
}
