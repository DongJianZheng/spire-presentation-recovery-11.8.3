package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprodn {
   public static final int spr_u2018_ = 8;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0015l\u001f");
         case 1:
            return sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("3($");
         case 2:
            return "Windows";
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014i\u0014m\rlZX\u0013r?l\u000ep\u0003V\u0013o\u001fq\u000ec\u0017rZt\u001bn\u000fgT");
         case 4:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u0002");
         case 8:
            return sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0019\u0001\u0018=\u001e\u0017F");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      aint[4] = 8;
      return aint;
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s = (String)iterator.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0018\t\u0012");
         case 1:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */(">M)");
         case 2:
            return "Windows";
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "2\u0019\f\u0019\b\u0000\tW=\u001e\u00172\t\u0003\u0015\u000e3\u001e\n\u0012\u0014\u0003\u0006\u001a\u0017W\u0011\u0016\u000b\u0002\u0002Y"
            );
         case 4:
            return sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0019\u000e\u000f");
         case 8:
            return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0014d\u0015X\u0013rK");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((0 & i) == 0) {
         hashset.add(sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0015l\u001f"));
      }

      if ((1 & i) == 1) {
         hashset.add(sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("3($"));
      }

      if ((2 & i) == 2) {
         hashset.add("Windows");
      }

      if ((4 & i) == 4) {
         hashset.add(sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u0002"));
      }

      if ((8 & i) == 8) {
         hashset.add(sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0019\u0001\u0018=\u001e\u0017F"));
      }

      return hashset;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0015l\u001f").equals(s)) {
         return 0;
      } else if (sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("3($").equals(s)) {
         return 1;
      } else if ("Windows".equals(s)) {
         return 2;
      } else if (sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0014k\u0002").equals(s)) {
         return 4;
      } else if (sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0019\u0001\u0018=\u001e\u0017F").equals(s)) {
         return 8;
      } else {
         throw new IllegalArgumentException(sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("/l\u0011l\u0015u\u0014\" k\nG\u0014v\b{.k\u0017g\tv\u001bo\n\"\u0014c\u0017gT"));
      }
   }
}
