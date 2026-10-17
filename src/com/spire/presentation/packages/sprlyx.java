package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class sprlyx {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 3;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = 2 << 3 ^ 3;
      int i2 = 5 << 4 ^ 3 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000681\u001a+$\u000e\t8\u000b").equals(s)) {
         return 1;
      } else if (TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("%80\b\u0015\u000380\u0015\u0006\u0017").equals(s)) {
         return 2;
      } else if (sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a$\u0016\r<\t?\u00176\f").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\t\f\t\b\u0010\tG7!0\u0015\u0006\u0017!\u000b\u0006\u0000\u0014G\t\u0006\n\u0002I")
         );
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4};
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u001a\u00138\t\u000e\t8\u000b");
         case 2:
            return TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("%0\b\u0015\u00030\u0015\u0006\u0017");
         case 3:
         default:
            return TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "2\t\f\t\b\u0010\tG7!0\u0015\u0006\u0017!\u000b\u0006\u0000\u0014G\u0011\u0006\u000b\u0012\u0002I"
            );
         case 4:
            return sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0016\r<\t?\u00176\f");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((1 & i) == 1) {
         set.add(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000681\u001a+$\u000e\t8\u000b"));
      }

      if ((2 & i) == 2) {
         set.add(TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("%80\b\u0015\u000380\u0015\u0006\u0017"));
      }

      if ((4 & i) == 4) {
         set.add(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a$\u0016\r<\t?\u00176\f"));
      }

      return set;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("&8$\u000f\u0006\u001580\u0015\u0006\u0017");
         case 2:
            return sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0006,6\t=$\u000e\t8\u000b");
         case 3:
         default:
            return sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u00152\u00156\f7[\t=\u000e\t8\u000b\u001f\u00178\u001c*[/\u001a5\u000e<U");
         case 4:
            return TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("$8(\u0011\u0002\u0015\u0001\u000b\b\u0010");
      }
   }
}
