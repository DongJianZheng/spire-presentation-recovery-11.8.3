package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprfio {
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3;
      int k1 = 4 << 3;
      int l1 = 1 << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u000f^\u0006X\rK\u0017O");
         case 2:
            return sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */(",f\u0015k\u0012a\u001c");
         default:
            return sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6D\bD\f]\r\n$N\nl\nF\u000fg\fN\u0006\n\u0015K\u000f_\u0006\u0004");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */(":c\u000fj\ta\u001a{\u001e");
         case 2:
            return sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\nD\u0007C\rM");
         default:
            return sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0015d\u0015`\fa[H\u001ff=f\u0017c6`\u001fj[y\u001ac\u000ejU");
      }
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

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((1 & i) == 1) {
         hashset.add(sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u000f^\u0006X\rK\u0017O"));
      }

      if ((2 & i) == 2) {
         hashset.add(sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */(",f\u0015k\u0012a\u001c"));
      }

      return hashset;
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u000f^\u0006X\rK\u0017O").equals(s)) {
         return 1;
      } else if (sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */(",f\u0015k\u0012a\u001c").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\rA\rE\u0014DCm\u0007C%C\u000fF.E\u0007OCD\u0002G\u0006\u0004"));
      }
   }
}
